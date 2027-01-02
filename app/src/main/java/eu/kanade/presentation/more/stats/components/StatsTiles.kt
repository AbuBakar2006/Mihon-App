package eu.kanade.presentation.more.stats.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import eu.kanade.presentation.more.stats.StatsScreenState
import eu.kanade.presentation.more.stats.meanScoreString
import eu.kanade.presentation.more.stats.readDurationString
import mihon.icons.materialsymbols.MaterialSymbols
import mihon.icons.materialsymbols.rounded.CollectionsBookmark
import mihon.icons.materialsymbols.rounded.LocalLibrary
import mihon.icons.materialsymbols.rounded.Schedule
import mihon.presentation.core.util.isTabletUi
import tachiyomi.i18n.MR
import tachiyomi.presentation.core.i18n.stringResource

/**
 * The statistics in the Expressive design. Tablets held sideways show the cards beside the tiles.
 */
@Composable
internal fun StatsTiles(
    state: StatsScreenState.Success,
    modifier: Modifier = Modifier,
) {
    val isTabletUi = isTabletUi()
    val isTwoPane = isTabletUi && LocalWindowInfo.current.containerDpSize.run { width > height }
    val spacing = if (isTabletUi) 12.dp else 8.dp

    val tiles: @Composable (Modifier) -> Unit = { tilesModifier ->
        Column(modifier = tilesModifier, verticalArrangement = Arrangement.spacedBy(spacing)) {
            StatsTile(
                value = readDurationString(state.overview),
                label = stringResource(MR.strings.label_read_duration),
                icon = MaterialSymbols.Rounded.Schedule,
                color = MaterialTheme.colorScheme.primary,
                valueSize = when {
                    isTwoPane -> 104
                    isTabletUi -> 120
                    else -> 76
                },
                minHeight = when {
                    isTwoPane -> 380.dp
                    isTabletUi -> 330.dp
                    else -> 180.dp
                },
                modifier = Modifier.fillMaxWidth(),
            )
            Row(horizontalArrangement = Arrangement.spacedBy(spacing)) {
                val valueSize = if (isTabletUi) 64 else 48
                val minHeight = when {
                    isTwoPane -> 290.dp
                    isTabletUi -> 220.dp
                    else -> 142.dp
                }
                StatsTile(
                    value = state.overview.libraryMangaCount.toString(),
                    label = stringResource(MR.strings.in_library),
                    icon = MaterialSymbols.Rounded.CollectionsBookmark,
                    color = MaterialTheme.colorScheme.primaryContainer,
                    valueSize = valueSize,
                    minHeight = minHeight,
                    modifier = Modifier.weight(1f),
                )
                StatsTile(
                    value = state.overview.completedMangaCount.toString(),
                    label = stringResource(MR.strings.label_completed_titles),
                    icon = MaterialSymbols.Rounded.LocalLibrary,
                    color = MaterialTheme.colorScheme.tertiaryContainer,
                    valueSize = valueSize,
                    minHeight = minHeight,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
    val cards: @Composable (Modifier) -> Unit = { cardsModifier ->
        val minHeight = when {
            isTwoPane -> 219.dp
            isTabletUi -> 182.dp
            else -> 130.dp
        }
        Column(modifier = cardsModifier, verticalArrangement = Arrangement.spacedBy(spacing)) {
            StatsCard(
                title = stringResource(MR.strings.label_titles_section),
                minHeight = minHeight,
                stats = listOf(
                    state.titles.globalUpdateItemCount.toString() to
                        stringResource(MR.strings.label_titles_in_global_update),
                    state.titles.startedMangaCount.toString() to stringResource(MR.strings.label_started),
                    state.titles.localMangaCount.toString() to stringResource(MR.strings.label_local),
                ),
            )
            StatsCard(
                title = stringResource(MR.strings.chapters),
                minHeight = minHeight,
                stats = listOf(
                    state.chapters.totalChapterCount.toString() to stringResource(MR.strings.label_total_chapters),
                    state.chapters.readChapterCount.toString() to stringResource(MR.strings.label_read_chapters),
                    state.chapters.downloadCount.toString() to stringResource(MR.strings.label_downloaded),
                ),
            )
            StatsCard(
                title = stringResource(MR.strings.label_tracker_section),
                minHeight = minHeight,
                stats = listOf(
                    state.trackers.trackedTitleCount.toString() to stringResource(MR.strings.label_tracked_titles),
                    meanScoreString(state.trackers) to stringResource(MR.strings.label_mean_score),
                    state.trackers.trackerCount.toString() to stringResource(MR.strings.label_used),
                ),
            )
        }
    }

    if (isTwoPane) {
        Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(spacing)) {
            tiles(Modifier.weight(1f))
            cards(Modifier.weight(1f))
        }
    } else {
        Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(spacing)) {
            tiles(Modifier)
            cards(Modifier)
        }
    }
}

@Composable
private fun StatsTile(
    value: String,
    label: String,
    icon: ImageVector,
    color: Color,
    valueSize: Int,
    minHeight: Dp,
    modifier: Modifier = Modifier,
) {
    val isTabletUi = isTabletUi()
    val contentColor = contentColorFor(color)
    Column(
        modifier = modifier
            .heightIn(min = minHeight)
            .background(color, RoundedCornerShape(if (isTabletUi) 40.dp else 32.dp))
            .padding(if (isTabletUi) 26.dp else 20.dp),
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(if (isTabletUi) 34.dp else 28.dp),
            tint = contentColor,
        )
        StatsValue(
            value = value,
            label = label,
            valueSize = valueSize,
            valueColor = contentColor,
            labelColor = contentColor,
        )
    }
}

@Composable
private fun StatsCard(
    title: String,
    stats: List<Pair<String, String>>,
    minHeight: Dp,
) {
    val isTabletUi = isTabletUi()
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = minHeight)
            .background(
                color = MaterialTheme.colorScheme.surfaceContainer,
                shape = RoundedCornerShape(if (isTabletUi) 36.dp else 30.dp),
            )
            .padding(if (isTabletUi) 24.dp else 18.dp),
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = title,
            modifier = Modifier.padding(bottom = 10.dp),
            color = MaterialTheme.colorScheme.primary,
            style = if (isTabletUi) MaterialTheme.typography.titleLarge else MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.Top,
        ) {
            stats.forEach { (value, label) ->
                StatsValue(
                    value = value,
                    label = label,
                    valueSize = if (isTabletUi) 44 else 30,
                    valueColor = MaterialTheme.colorScheme.onSurface,
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
private fun StatsValue(
    value: String,
    label: String,
    valueSize: Int,
    valueColor: Color,
    labelColor: Color,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = value,
            color = valueColor,
            // Long reading times and big numbers have to fit on one line
            autoSize = TextAutoSize.StepBased(minFontSize = 14.sp, maxFontSize = valueSize.sp, stepSize = 2.sp),
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = (-0.02).em,
            lineHeight = 1.1.em,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Text(
            text = label,
            color = labelColor,
            style = if (isTabletUi()) MaterialTheme.typography.titleMedium else MaterialTheme.typography.labelLarge,
        )
    }
}
