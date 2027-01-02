package eu.kanade.presentation.theme

import android.content.Context
import android.graphics.Bitmap
import android.util.LruCache
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.core.graphics.scale
import androidx.navigation3.ui.LocalNavAnimatedContentScope
import coil3.imageLoader
import coil3.request.ImageRequest
import coil3.toBitmap
import com.materialkolor.PaletteStyle
import com.materialkolor.ktx.themeColorOrNull
import eu.kanade.presentation.theme.colorscheme.MonetCompatColorScheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import mihon.app.di.appGraph
import tachiyomi.domain.manga.model.Manga
import tachiyomi.domain.manga.model.MangaCover
import tachiyomi.domain.manga.model.asMangaCover
import tachiyomi.presentation.core.components.LocalExpressiveUi
import tachiyomi.presentation.core.util.collectAsState
import kotlin.time.Duration.Companion.milliseconds

private class CoverColor(val cover: MangaCover, val color: Int)

private val coverColors = LruCache<Long, CoverColor>(100)

// The opening animation fades the page in, so that a wait this short isn't seen
private val MaxColorWait = 150.milliseconds

/**
 * Takes the colors of [content] from the cover of [manga] when the user turned that on. Holds [content] back for a
 * moment to open in those colors, and uses the app theme for covers that take longer or have no usable color.
 */
@Composable
fun MangaCoverTheme(
    manga: Manga,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val uiPreferences = remember { context.appGraph.uiPreferences }
    val useCoverColors by uiPreferences.mangaCoverColors.collectAsState()
    val openingTransition = LocalNavAnimatedContentScope.current.transition
    // Adding an entry to the library doesn't change its cover
    val cover = manga.asMangaCover().copy(isMangaFavorite = false)

    var coverColor by remember(useCoverColors, manga.id) {
        mutableStateOf(if (useCoverColors) coverColors[manga.id]?.color else null)
    }
    var isWaiting by remember(useCoverColors, manga.id) { mutableStateOf(useCoverColors && coverColor == null) }
    LaunchedEffect(useCoverColors, cover) {
        if (!useCoverColors || coverColors[manga.id]?.cover == cover) return@LaunchedEffect
        val newColor = async { getCoverColor(context, manga) }
        if (isWaiting) {
            coverColor = withTimeoutOrNull(MaxColorWait) { newColor.await() }
            isWaiting = false
        }
        val color = newColor.await() ?: return@LaunchedEffect
        coverColors.put(manga.id, CoverColor(cover, color))
        // New colors redraw the whole page, which would make the opening animation stutter
        snapshotFlow { openingTransition.isRunning }.first { !it }
        coverColor = color
    }

    val isDark = isSystemInDarkTheme()
    val isAmoled = uiPreferences.themeDarkAmoled.get()
    val isExpressive = LocalExpressiveUi.current
    val coverColorScheme = remember(coverColor, isDark, isAmoled, isExpressive) {
        coverColor?.let {
            val colorScheme = MonetCompatColorScheme(seed = Color(it), style = PaletteStyle.Content).getColorScheme(
                isDark = isDark,
                isAmoled = isAmoled,
                overrideDarkSurfaceContainers = false,
            )
            if (isExpressive) colorScheme.withVisibleContainers() else colorScheme
        }
    }
    MaterialTheme(colorScheme = coverColorScheme ?: MaterialTheme.colorScheme) {
        if (!isWaiting) content()
    }
}

private suspend fun getCoverColor(context: Context, manga: Manga): Int? {
    val request = ImageRequest.Builder(context)
        .data(manga)
        .size(CoverColorImageSize)
        .build()
    val cover = context.imageLoader.execute(request).image ?: return null
    return withContext(Dispatchers.Default) {
        // The pixels of hardware bitmaps can't be read
        val bitmap = cover.toBitmap().copy(Bitmap.Config.ARGB_8888, false)
        // The list may have left a bigger one in memory
        val height = (CoverColorImageSize * bitmap.height / bitmap.width).coerceAtLeast(1)
        bitmap.scale(CoverColorImageSize, height).asImageBitmap().themeColorOrNull()?.toArgb()
    }
}

@Suppress("ConstPropertyName")
private const val CoverColorImageSize = 96
