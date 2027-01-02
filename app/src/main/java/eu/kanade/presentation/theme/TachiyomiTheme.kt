package eu.kanade.presentation.theme

import android.content.Context
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import eu.kanade.domain.ui.model.AppDesign
import eu.kanade.domain.ui.model.AppTheme
import eu.kanade.presentation.theme.colorscheme.AmberColorScheme
import eu.kanade.presentation.theme.colorscheme.AmoledSurfaceContainer
import eu.kanade.presentation.theme.colorscheme.BaseColorScheme
import eu.kanade.presentation.theme.colorscheme.BentoColorScheme
import eu.kanade.presentation.theme.colorscheme.CatppuccinColorScheme
import eu.kanade.presentation.theme.colorscheme.CinemaColorScheme
import eu.kanade.presentation.theme.colorscheme.EmberColorScheme
import eu.kanade.presentation.theme.colorscheme.GreenAppleColorScheme
import eu.kanade.presentation.theme.colorscheme.InkColorScheme
import eu.kanade.presentation.theme.colorscheme.JadeColorScheme
import eu.kanade.presentation.theme.colorscheme.LavenderColorScheme
import eu.kanade.presentation.theme.colorscheme.MatchaColorScheme
import eu.kanade.presentation.theme.colorscheme.MidnightDuskColorScheme
import eu.kanade.presentation.theme.colorscheme.MonetColorScheme
import eu.kanade.presentation.theme.colorscheme.MonochromeColorScheme
import eu.kanade.presentation.theme.colorscheme.NordColorScheme
import eu.kanade.presentation.theme.colorscheme.PersimmonColorScheme
import eu.kanade.presentation.theme.colorscheme.PlumColorScheme
import eu.kanade.presentation.theme.colorscheme.SignalColorScheme
import eu.kanade.presentation.theme.colorscheme.SkyColorScheme
import eu.kanade.presentation.theme.colorscheme.StrawberryColorScheme
import eu.kanade.presentation.theme.colorscheme.SunsetColorScheme
import eu.kanade.presentation.theme.colorscheme.TachiyomiColorScheme
import eu.kanade.presentation.theme.colorscheme.TakoColorScheme
import eu.kanade.presentation.theme.colorscheme.TealTurqoiseColorScheme
import eu.kanade.presentation.theme.colorscheme.TidalWaveColorScheme
import eu.kanade.presentation.theme.colorscheme.TokyoNightColorScheme
import eu.kanade.presentation.theme.colorscheme.YinYangColorScheme
import eu.kanade.presentation.theme.colorscheme.YotsubaColorScheme
import eu.kanade.presentation.theme.colorscheme.YuzuColorScheme
import mihon.app.di.appGraph
import tachiyomi.presentation.core.components.LocalExpressiveUi
import tachiyomi.presentation.core.util.collectAsState

@Composable
fun TachiyomiTheme(
    appTheme: AppTheme? = null,
    amoled: Boolean? = null,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val uiPreferences = remember { context.appGraph.uiPreferences }
    val appDesign by remember { uiPreferences.appDesign }.collectAsState()
    BaseTachiyomiTheme(
        appTheme = appTheme ?: uiPreferences.appTheme.get(),
        isAmoled = amoled ?: uiPreferences.themeDarkAmoled.get(),
        isExpressive = appDesign == AppDesign.EXPRESSIVE,
        content = content,
    )
}

@Composable
fun TachiyomiPreviewTheme(
    appTheme: AppTheme = AppTheme.DEFAULT,
    isAmoled: Boolean = false,
    content: @Composable () -> Unit,
) = BaseTachiyomiTheme(appTheme, isAmoled, isExpressive = false, content)

@Composable
private fun BaseTachiyomiTheme(
    appTheme: AppTheme,
    isAmoled: Boolean,
    isExpressive: Boolean,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val isDark = isSystemInDarkTheme()
    MaterialExpressiveTheme(
        colorScheme = remember(appTheme, isDark, isAmoled, isExpressive) {
            val colorScheme = getThemeColorScheme(
                context = context,
                appTheme = appTheme,
                isDark = isDark,
                isAmoled = isAmoled,
            )
            if (isExpressive) colorScheme.withVisibleContainers() else colorScheme
        },
        shapes = if (isExpressive) ExpressiveShapes else null,
        typography = if (isExpressive) ExpressiveTypography else null,
    ) {
        CompositionLocalProvider(LocalExpressiveUi provides isExpressive, content = content)
    }
}

/**
 * Gives the Full cover entry page the buttons and cards it is made of in the Classic design too.
 */
@Composable
fun FullCoverTheme(
    enabled: Boolean,
    content: @Composable () -> Unit,
) {
    if (!enabled) {
        content()
        return
    }
    val colorScheme = MaterialTheme.colorScheme
    val isExpressive = LocalExpressiveUi.current
    MaterialTheme(
        colorScheme = remember(colorScheme, isExpressive) {
            if (isExpressive) colorScheme else colorScheme.withVisibleContainers()
        },
    ) {
        CompositionLocalProvider(LocalExpressiveUi provides true, content = content)
    }
}

/**
 * Sets the cards, buttons and tabs of the Expressive design apart from the page, as they have no outlines and some
 * themes give them almost the same color.
 */
internal fun ColorScheme.withVisibleContainers(): ColorScheme {
    // Monochrome has one color for the page and everything on it, and pure black dark mode almost does
    if (surfaceContainerHigh == background || surfaceContainer == AmoledSurfaceContainer) {
        val isDark = background.luminance() < 0.5f
        return copy(
            surfaceContainer = if (isDark) Color(0xFF1C1C1C) else Color(0xFFEFEFEF),
            surfaceContainerHigh = if (isDark) Color(0xFF282828) else Color(0xFFE4E4E4),
            surfaceContainerHighest = if (isDark) Color(0xFF343434) else Color(0xFFD9D9D9),
        )
    }

    val cardColor = if (contrast(surfaceContainer, background) < MinCardContrast) {
        surfaceContainer.mixedWith(onSurface, 0.03f)
    } else {
        surfaceContainer
    }
    val buttonColor = cardColor.mixedWith(onSurface, 0.025f)
    val tabColor = cardColor.mixedWith(onSurface, 0.05f)
    return copy(
        surfaceContainer = cardColor,
        surfaceContainerHigh = maxOf(surfaceContainerHigh, buttonColor, compareBy { contrast(it, background) }),
        surfaceContainerHighest = maxOf(surfaceContainerHighest, tabColor, compareBy { contrast(it, background) }),
    )
}

// An alpha has too few steps for amounts this small
private fun Color.mixedWith(other: Color, amount: Float) = Color(
    red = lerp(red, other.red, amount),
    green = lerp(green, other.green, amount),
    blue = lerp(blue, other.blue, amount),
)

private fun contrast(first: Color, second: Color): Float {
    val luminances = listOf(first.luminance(), second.luminance())
    return (luminances.max() + 0.05f) / (luminances.min() + 0.05f)
}

@Suppress("ConstPropertyName")
private const val MinCardContrast = 1.075f

private val ExpressiveTypography = Typography().run {
    copy(
        headlineMedium = headlineMedium.copy(fontWeight = FontWeight.Bold),
        headlineSmall = headlineSmall.copy(fontWeight = FontWeight.Bold),
    )
}

private val ExpressiveShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(32.dp),
)

private fun getThemeColorScheme(
    context: Context,
    appTheme: AppTheme,
    isDark: Boolean,
    isAmoled: Boolean,
): ColorScheme {
    val colorScheme = if (appTheme == AppTheme.MONET) {
        MonetColorScheme(context)
    } else {
        colorSchemes.getOrDefault(appTheme, TachiyomiColorScheme)
    }
    return colorScheme.getColorScheme(
        isDark = isDark,
        isAmoled = isAmoled,
        overrideDarkSurfaceContainers = appTheme != AppTheme.MONET,
    )
}

private val colorSchemes: Map<AppTheme, BaseColorScheme> = mapOf(
    AppTheme.DEFAULT to TachiyomiColorScheme,
    AppTheme.CATPPUCCIN to CatppuccinColorScheme,
    AppTheme.TOKYONIGHT to TokyoNightColorScheme,
    AppTheme.GREEN_APPLE to GreenAppleColorScheme,
    AppTheme.LAVENDER to LavenderColorScheme,
    AppTheme.MIDNIGHT_DUSK to MidnightDuskColorScheme,
    AppTheme.MONOCHROME to MonochromeColorScheme,
    AppTheme.NORD to NordColorScheme,
    AppTheme.STRAWBERRY_DAIQUIRI to StrawberryColorScheme,
    AppTheme.TAKO to TakoColorScheme,
    AppTheme.TEALTURQUOISE to TealTurqoiseColorScheme,
    AppTheme.TIDAL_WAVE to TidalWaveColorScheme,
    AppTheme.SKY to SkyColorScheme,
    AppTheme.YINYANG to YinYangColorScheme,
    AppTheme.YOTSUBA to YotsubaColorScheme,
    AppTheme.INK to InkColorScheme,
    AppTheme.CINEMA to CinemaColorScheme,
    AppTheme.PERSIMMON to PersimmonColorScheme,
    AppTheme.EMBER to EmberColorScheme,
    AppTheme.YUZU to YuzuColorScheme,
    AppTheme.AMBER to AmberColorScheme,
    AppTheme.MATCHA to MatchaColorScheme,
    AppTheme.JADE to JadeColorScheme,
    AppTheme.PLUM to PlumColorScheme,
    AppTheme.BENTO to BentoColorScheme,
    AppTheme.SUNSET to SunsetColorScheme,
    AppTheme.SIGNAL to SignalColorScheme,
)
