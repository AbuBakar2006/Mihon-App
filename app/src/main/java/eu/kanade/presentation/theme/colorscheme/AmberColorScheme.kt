package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal object AmberColorScheme : BaseColorScheme() {

    override val darkScheme = darkColorScheme(
        primary = Color(0xFFFFB800),
        onPrimary = Color(0xFF241700),
        primaryContainer = Color(0xFFFFB800),
        onPrimaryContainer = Color(0xFF241700),
        inversePrimary = Color(0xFF8C5C00),
        secondary = Color(0xFFFFB800), // Unread badge
        onSecondary = Color(0xFF241700), // Unread badge text
        secondaryContainer = Color(0xFF8C5C00), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFFFFFFFF), // Navigation bar selector icon
        tertiary = Color(0xFF7CE38B), // Downloaded badge
        onTertiary = Color(0xFF12120F), // Downloaded badge text
        tertiaryContainer = Color(0xFF1E4426),
        onTertiaryContainer = Color(0xFFB9F0C0),
        background = Color(0xFF12120F),
        onBackground = Color(0xFFFFF3CF),
        surface = Color(0xFF12120F),
        onSurface = Color(0xFFFFF3CF),
        surfaceVariant = Color(0xFF1C1C17), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFFA79F86),
        surfaceTint = Color(0xFFFFB800),
        inverseSurface = Color(0xFFFFF3CF),
        inverseOnSurface = Color(0xFF12120F),
        outline = Color(0xFF7F7862),
        outlineVariant = Color(0xFF34342B),
        surfaceContainerLowest = Color(0xFF0D0D0A),
        surfaceContainerLow = Color(0xFF171713),
        surfaceContainer = Color(0xFF1C1C17), // Navigation bar background
        surfaceContainerHigh = Color(0xFF2A2A24),
        surfaceContainerHighest = Color(0xFF34342B),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFF8C5C00),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFFFB800),
        onPrimaryContainer = Color(0xFF241700),
        inversePrimary = Color(0xFFFFB800),
        secondary = Color(0xFF8C5C00), // Unread badge
        onSecondary = Color(0xFFFFFFFF), // Unread badge text
        secondaryContainer = Color(0xFFFFB800), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFF241700), // Navigation bar selector icon
        tertiary = Color(0xFF1E6B2E), // Downloaded badge
        onTertiary = Color(0xFFFFFFFF), // Downloaded badge text
        tertiaryContainer = Color(0xFFB9F0C0),
        onTertiaryContainer = Color(0xFF06260D),
        background = Color(0xFFFFFBF0),
        onBackground = Color(0xFF1C1C17),
        surface = Color(0xFFFFFBF0),
        onSurface = Color(0xFF1C1C17),
        surfaceVariant = Color(0xFFF5EFDD), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFF5F5945),
        surfaceTint = Color(0xFF8C5C00),
        inverseSurface = Color(0xFF1C1C17),
        inverseOnSurface = Color(0xFFFFFBF0),
        outline = Color(0xFF837C66),
        outlineVariant = Color(0xFFD8CFB4),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFFAF5E6),
        surfaceContainer = Color(0xFFF5EFDD), // Navigation bar background
        surfaceContainerHigh = Color(0xFFEDE5CE),
        surfaceContainerHighest = Color(0xFFE5DBC0),
    )
}
