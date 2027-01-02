package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal object JadeColorScheme : BaseColorScheme() {

    override val darkScheme = darkColorScheme(
        primary = Color(0xFF8FD6B8),
        onPrimary = Color(0xFF00382A),
        primaryContainer = Color(0xFF0A513B),
        onPrimaryContainer = Color(0xFFC8F0DD),
        inversePrimary = Color(0xFF0E6B4F),
        secondary = Color(0xFF8FD6B8), // Unread badge
        onSecondary = Color(0xFF00382A), // Unread badge text
        secondaryContainer = Color(0xFF0A513B), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFFC8F0DD), // Navigation bar selector icon
        tertiary = Color(0xFFA5CDE6), // Downloaded badge
        onTertiary = Color(0xFF0A2F40), // Downloaded badge text
        tertiaryContainer = Color(0xFF254B60),
        onTertiaryContainer = Color(0xFFCBE6F5),
        background = Color(0xFF0E1512),
        onBackground = Color(0xFFDFE8E2),
        surface = Color(0xFF0E1512),
        onSurface = Color(0xFFDFE8E2),
        surfaceVariant = Color(0xFF18221D), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFFB7C6BD),
        surfaceTint = Color(0xFF8FD6B8),
        inverseSurface = Color(0xFFDFE8E2),
        inverseOnSurface = Color(0xFF0E1512),
        outline = Color(0xFF82918A),
        outlineVariant = Color(0xFF3A4741),
        surfaceContainerLowest = Color(0xFF0A0F0D),
        surfaceContainerLow = Color(0xFF131B17),
        surfaceContainer = Color(0xFF18221D), // Navigation bar background
        surfaceContainerHigh = Color(0xFF222E28),
        surfaceContainerHighest = Color(0xFF2C3933),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFF0E6B4F),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFBFE3D3),
        onPrimaryContainer = Color(0xFF07382A),
        inversePrimary = Color(0xFF8FD6B8),
        secondary = Color(0xFF0E6B4F), // Unread badge
        onSecondary = Color(0xFFFFFFFF), // Unread badge text
        secondaryContainer = Color(0xFFBFE3D3), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFF07382A), // Navigation bar selector icon
        tertiary = Color(0xFF2A5C78), // Downloaded badge
        onTertiary = Color(0xFFFFFFFF), // Downloaded badge text
        tertiaryContainer = Color(0xFFCBE6F5),
        onTertiaryContainer = Color(0xFF0A2F40),
        background = Color(0xFFFFFFFF),
        onBackground = Color(0xFF141A17),
        surface = Color(0xFFFFFFFF),
        onSurface = Color(0xFF141A17),
        surfaceVariant = Color(0xFFEEF2EF), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFF46544D),
        surfaceTint = Color(0xFF0E6B4F),
        inverseSurface = Color(0xFF141A17),
        inverseOnSurface = Color(0xFFFFFFFF),
        outline = Color(0xFF6F7D75),
        outlineVariant = Color(0xFFC3CFC8),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFF6F8F6),
        surfaceContainer = Color(0xFFEEF2EF), // Navigation bar background
        surfaceContainerHigh = Color(0xFFE3EBE6),
        surfaceContainerHighest = Color(0xFFDCE5DF),
    )
}
