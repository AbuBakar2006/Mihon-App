package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal object SignalColorScheme : BaseColorScheme() {

    override val darkScheme = darkColorScheme(
        primary = Color(0xFFFF4C3F),
        onPrimary = Color(0xFF1F0000),
        primaryContainer = Color(0xFFFFFFFF),
        onPrimaryContainer = Color(0xFF0A0A0A),
        inversePrimary = Color(0xFFD0100A),
        secondary = Color(0xFFFF4C3F), // Unread badge
        onSecondary = Color(0xFF1F0000), // Unread badge text
        secondaryContainer = Color(0xFF4D4D4D), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFFFFFFFF), // Navigation bar selector icon
        tertiary = Color(0xFFFFFFFF), // Downloaded badge
        onTertiary = Color(0xFF0A0A0A), // Downloaded badge text
        tertiaryContainer = Color(0xFF3A3A3A),
        onTertiaryContainer = Color(0xFFFFFFFF),
        background = Color(0xFF0A0A0A),
        onBackground = Color(0xFFFFFFFF),
        surface = Color(0xFF0A0A0A),
        onSurface = Color(0xFFFFFFFF),
        surfaceVariant = Color(0xFF181818), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFFB8B8B8),
        surfaceTint = Color(0xFFFF4C3F),
        inverseSurface = Color(0xFFFFFFFF),
        inverseOnSurface = Color(0xFF0A0A0A),
        outline = Color(0xFF8A8A8A),
        outlineVariant = Color(0xFF3D3D3D),
        surfaceContainerLowest = Color(0xFF070707),
        surfaceContainerLow = Color(0xFF111111),
        surfaceContainer = Color(0xFF181818), // Navigation bar background
        surfaceContainerHigh = Color(0xFF232323),
        surfaceContainerHighest = Color(0xFF2F2F2F),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFFD0100A),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFF0A0A0A),
        onPrimaryContainer = Color(0xFFFFFFFF),
        inversePrimary = Color(0xFFFF4C3F),
        secondary = Color(0xFFD0100A), // Unread badge
        onSecondary = Color(0xFFFFFFFF), // Unread badge text
        secondaryContainer = Color(0xFFE4E4E4), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFF0A0A0A), // Navigation bar selector icon
        tertiary = Color(0xFF0A0A0A), // Downloaded badge
        onTertiary = Color(0xFFFFFFFF), // Downloaded badge text
        tertiaryContainer = Color(0xFFDEDEDE),
        onTertiaryContainer = Color(0xFF0A0A0A),
        background = Color(0xFFFFFFFF),
        onBackground = Color(0xFF0A0A0A),
        surface = Color(0xFFFFFFFF),
        onSurface = Color(0xFF0A0A0A),
        surfaceVariant = Color(0xFFF3F3F3), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFF555555),
        surfaceTint = Color(0xFFD0100A),
        inverseSurface = Color(0xFF0A0A0A),
        inverseOnSurface = Color(0xFFFFFFFF),
        outline = Color(0xFF767676),
        outlineVariant = Color(0xFFCFCFCF),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFF8F8F8),
        surfaceContainer = Color(0xFFF3F3F3), // Navigation bar background
        surfaceContainerHigh = Color(0xFFE9E9E9),
        surfaceContainerHighest = Color(0xFFDEDEDE),
    )
}
