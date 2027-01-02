package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal object BentoColorScheme : BaseColorScheme() {

    override val darkScheme = darkColorScheme(
        primary = Color(0xFF7895E3),
        onPrimary = Color(0xFF0C1424),
        primaryContainer = Color(0xFFFFC83D),
        onPrimaryContainer = Color(0xFF14213D),
        inversePrimary = Color(0xFF14213D),
        secondary = Color(0xFF7895E3), // Unread badge
        onSecondary = Color(0xFF0C1424), // Unread badge text
        secondaryContainer = Color(0xFFFFC83D), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFF14213D), // Navigation bar selector icon
        tertiary = Color(0xFFFF8A65), // Downloaded badge
        onTertiary = Color(0xFF14213D), // Downloaded badge text
        tertiaryContainer = Color(0xFF26483A),
        onTertiaryContainer = Color(0xFFCDE7D8),
        background = Color(0xFF0C1424),
        onBackground = Color(0xFFE6E9EF),
        surface = Color(0xFF0C1424),
        onSurface = Color(0xFFE6E9EF),
        surfaceVariant = Color(0xFF16213A), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFFAEB6C8),
        surfaceTint = Color(0xFF7895E3),
        inverseSurface = Color(0xFFE6E9EF),
        inverseOnSurface = Color(0xFF0C1424),
        outline = Color(0xFF7D869B),
        outlineVariant = Color(0xFF35405A),
        surfaceContainerLowest = Color(0xFF080E19),
        surfaceContainerLow = Color(0xFF111B30),
        surfaceContainer = Color(0xFF16213A), // Navigation bar background
        surfaceContainerHigh = Color(0xFF202D4B),
        surfaceContainerHighest = Color(0xFF2A385A),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFF14213D),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFFFC83D),
        onPrimaryContainer = Color(0xFF14213D),
        inversePrimary = Color(0xFF7895E3),
        secondary = Color(0xFF14213D), // Unread badge
        onSecondary = Color(0xFFFFFFFF), // Unread badge text
        secondaryContainer = Color(0xFFFFC83D), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFF14213D), // Navigation bar selector icon
        tertiary = Color(0xFFFF8A65), // Downloaded badge
        onTertiary = Color(0xFF14213D), // Downloaded badge text
        tertiaryContainer = Color(0xFFCDE7D8),
        onTertiaryContainer = Color(0xFF14213D),
        background = Color(0xFFEDEFF3),
        onBackground = Color(0xFF14213D),
        surface = Color(0xFFEDEFF3),
        onSurface = Color(0xFF14213D),
        surfaceVariant = Color(0xFFFFFFFF), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFF56607A),
        surfaceTint = Color(0xFF14213D),
        inverseSurface = Color(0xFF14213D),
        inverseOnSurface = Color(0xFFEDEFF3),
        outline = Color(0xFF77809A),
        outlineVariant = Color(0xFFC6CCD8),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFF6F7F9),
        surfaceContainer = Color(0xFFFFFFFF), // Navigation bar background
        surfaceContainerHigh = Color(0xFFE0E4EC),
        surfaceContainerHighest = Color(0xFFDBDFE8),
    )
}
