package eu.kanade.presentation.manga.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.isSpecified
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.min
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import eu.kanade.presentation.util.icon
import eu.kanade.presentation.util.labelRes
import eu.kanade.presentation.util.rememberResourceBitmapPainter
import eu.kanade.tachiyomi.R
import eu.kanade.tachiyomi.source.Source
import eu.kanade.tachiyomi.util.system.copyToClipboard
import mihon.icons.materialsymbols.MaterialSymbols
import mihon.icons.materialsymbols.rounded.Person
import mihon.icons.materialsymbols.roundedfilled.Brush
import mihon.icons.materialsymbols.roundedfilled.Extension
import mihon.icons.materialsymbols.roundedfilled.Warning
import tachiyomi.domain.manga.model.Manga
import tachiyomi.i18n.MR
import tachiyomi.presentation.core.i18n.stringResource
import tachiyomi.presentation.core.util.clickableNoIndication

/** Height divided by width. Most covers are this shape, so the page rarely moves once the cover has loaded. */
internal const val DEFAULT_COVER_RATIO = 1.5f

private val TopScrimHeight = 90.dp

/**
 * @property visibleHeight How much of the cover shows, from its top.
 * @property fadeStart Where the cover starts to fade into the page.
 * @property contentTop Where the title starts.
 */
internal data class CoverLayout(val visibleHeight: Dp, val fadeStart: Dp, val contentTop: Dp)

/**
 * The cover is as wide as the page and keeps its own shape. Only what doesn't fit above the title fades out.
 */
internal fun coverLayout(
    isTabletUi: Boolean,
    isTwoPane: Boolean,
    width: Dp,
    windowSize: DpSize,
    coverRatio: Float,
): CoverLayout {
    val coverHeight = width * coverRatio
    val windowHeight = windowSize.height
    if (isTwoPane) {
        val visibleHeight = min(coverHeight, windowHeight * 0.675f)
        return CoverLayout(
            visibleHeight = visibleHeight,
            fadeStart = min(windowHeight * 0.35f, visibleHeight * 0.6f),
            contentTop = min(windowHeight * 0.54f, visibleHeight * 0.84f),
        )
    }

    val maxWholeHeight = when {
        isTabletUi -> windowHeight * 0.656f
        windowSize.width > windowHeight -> windowHeight * 0.675f
        // Leaves room for covers that are only slightly taller than usual
        else -> width * 1.6f
    }
    return when {
        coverHeight <= maxWholeHeight -> CoverLayout(
            visibleHeight = coverHeight,
            fadeStart = coverHeight - if (isTabletUi) 36.dp else 22.dp,
            contentTop = coverHeight,
        )
        isTabletUi -> CoverLayout(
            visibleHeight = windowHeight * 0.625f,
            fadeStart = windowHeight * 0.367f,
            contentTop = windowHeight * 0.578f,
        )
        else -> {
            val contentTop = min(width * 1.5f, maxWholeHeight)
            CoverLayout(
                visibleHeight = contentTop * 1.035f,
                fadeStart = contentTop * 0.73f,
                contentTop = contentTop,
            )
        }
    }
}

/**
 * Top of the entry page with the Full cover layout.
 */
@Composable
fun MangaCoverHeader(
    isTabletUi: Boolean,
    isTwoPane: Boolean,
    manga: Manga,
    source: Source,
    sourceName: String,
    isStubSource: Boolean,
    coverRatio: Float,
    onCoverRatioChange: (Float) -> Unit,
    onCoverClick: () -> Unit,
    doSearch: (query: String, global: Boolean) -> Unit,
    modifier: Modifier = Modifier,
    onTitleHeightChange: (Int) -> Unit = {},
) {
    val background = MaterialTheme.colorScheme.background
    // Keeps the status bar readable. Next to the chapter list its icons have to suit the page as well.
    val topScrimColor = if (isTwoPane) background else Color.Black

    BoxWithConstraints(modifier = modifier.fillMaxWidth()) {
        val layout = coverLayout(
            isTabletUi = isTabletUi,
            isTwoPane = isTwoPane,
            width = maxWidth,
            windowSize = LocalWindowInfo.current.containerDpSize,
            coverRatio = coverRatio,
        )
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(manga)
                .crossfade(true)
                .build(),
            error = rememberResourceBitmapPainter(id = R.drawable.cover_error),
            onSuccess = {
                val size = it.painter.intrinsicSize
                if (size.isSpecified && size.width > 0f) onCoverRatioChange(size.height / size.width)
            },
            contentDescription = stringResource(MR.strings.manga_cover),
            contentScale = ContentScale.FillWidth,
            alignment = Alignment.TopCenter,
            modifier = Modifier
                .fillMaxWidth()
                .height(layout.visibleHeight)
                .drawWithContent {
                    drawContent()
                    drawRect(
                        brush = Brush.verticalGradient(
                            0f to topScrimColor.copy(alpha = 0.5f),
                            1f to topScrimColor.copy(alpha = 0f),
                            endY = TopScrimHeight.toPx(),
                        ),
                    )
                    drawRect(
                        brush = Brush.verticalGradient(
                            0f to background.copy(alpha = 0f),
                            0.3f to background.copy(alpha = 0.35f),
                            0.65f to background.copy(alpha = 0.82f),
                            0.94f to background,
                            startY = layout.fadeStart.toPx(),
                            endY = size.height,
                        ),
                    )
                }
                .clickable(role = Role.Button, onClick = onCoverClick),
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, top = layout.contentTop + 6.dp, end = 20.dp, bottom = 4.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            CoverHeaderTitle(
                title = manga.title,
                fontSize = when {
                    isTwoPane -> titleSize(manga.title, short = 54, medium = 46, long = 40)
                    isTabletUi -> titleSize(manga.title, short = 64, medium = 64, long = 56)
                    else -> titleSize(manga.title, short = 42, medium = 36, long = 30)
                },
                doSearch = doSearch,
                modifier = Modifier.onSizeChanged { onTitleHeightChange(it.height) },
            )
            CoverHeaderDetails(
                isTabletUi = isTabletUi,
                manga = manga,
                source = source,
                sourceName = sourceName,
                isStubSource = isStubSource,
                doSearch = doSearch,
            )
        }
    }
}

private fun titleSize(title: String, short: Int, medium: Int, long: Int): Int = when {
    title.length <= 12 -> short
    title.length <= 18 -> medium
    else -> long
}

@Composable
private fun CoverHeaderTitle(
    title: String,
    fontSize: Int,
    doSearch: (query: String, global: Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    Text(
        text = title.ifBlank { stringResource(MR.strings.unknown_title) },
        color = MaterialTheme.colorScheme.onBackground,
        fontSize = fontSize.sp,
        fontWeight = FontWeight.ExtraBold,
        letterSpacing = (-0.02).em,
        lineHeight = 1.1.em,
        modifier = modifier.clickableNoIndication(
            onLongClick = { if (title.isNotBlank()) context.copyToClipboard(title, title) },
            onClick = { if (title.isNotBlank()) doSearch(title, true) },
        ),
    )
}

@Composable
private fun CoverHeaderDetails(
    isTabletUi: Boolean,
    manga: Manga,
    source: Source,
    sourceName: String,
    isStubSource: Boolean,
    doSearch: (query: String, global: Boolean) -> Unit,
) {
    val context = LocalContext.current
    val author = manga.author?.takeIf { it.isNotBlank() }
    val artist = manga.artist?.takeIf { it.isNotBlank() && it != manga.author }
    val nameModifier: (String) -> Modifier = { name ->
        Modifier.clickableNoIndication(
            onLongClick = { context.copyToClipboard(name, name) },
            onClick = { doSearch(name, true) },
        )
    }
    val people: @Composable () -> Unit = {
        CoverHeaderDetail(
            icon = MaterialSymbols.Rounded.Person,
            text = author ?: stringResource(MR.strings.unknown_author),
            modifier = author?.let(nameModifier) ?: Modifier,
        )
        if (artist != null) {
            CoverHeaderDetail(
                icon = MaterialSymbols.RoundedFilled.Brush,
                text = artist,
                modifier = nameModifier(artist),
            )
        }
    }
    val statusAndSource: @Composable () -> Unit = {
        CoverHeaderDetail(
            icon = manga.status.icon,
            text = stringResource(manga.status.labelRes),
        )
        CoverHeaderDetail(
            icon = if (isStubSource) MaterialSymbols.RoundedFilled.Warning else MaterialSymbols.RoundedFilled.Extension,
            text = sourceName,
            modifier = Modifier.clickableNoIndication { doSearch(source.query(), false) },
            iconTint = if (isStubSource) MaterialTheme.colorScheme.error else LocalContentColor.current,
        )
    }

    CompositionLocalProvider(LocalContentColor provides MaterialTheme.colorScheme.onSurfaceVariant) {
        if (isTabletUi) {
            CoverHeaderDetailRow {
                people()
                statusAndSource()
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                CoverHeaderDetailRow(people)
                CoverHeaderDetailRow(statusAndSource)
            }
        }
    }
}

@Composable
private fun CoverHeaderDetailRow(content: @Composable () -> Unit) {
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(18.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        content()
    }
}

@Composable
private fun CoverHeaderDetail(
    icon: ImageVector,
    text: String,
    modifier: Modifier = Modifier,
    iconTint: Color = LocalContentColor.current,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
            tint = iconTint,
        )
        Text(text = text, style = MaterialTheme.typography.titleSmall)
    }
}
