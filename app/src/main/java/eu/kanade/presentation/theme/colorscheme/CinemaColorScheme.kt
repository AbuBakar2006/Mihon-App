package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal object CinemaColorScheme : BaseColorScheme() {

    override val darkScheme = darkColorScheme(
        primary = Color(0xFFFFFFFF),
        onPrimary = Color(0xFF0B0B0F),
        primaryContainer = Color(0xFF4E4D5E),
        onPrimaryContainer = Color(0xFFFFFFFF),
        inversePrimary = Color(0xFF1A1A21),
        secondary = Color(0xFFFFFFFF), // Unread badge
        onSecondary = Color(0xFF0B0B0F), // Unread badge text
        secondaryContainer = Color(0xFF4E4D5E), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFFFFFFFF), // Navigation bar selector icon
        tertiary = Color(0xFFC9C6F0), // Downloaded badge
        onTertiary = Color(0xFF1B1A2E), // Downloaded badge text
        tertiaryContainer = Color(0xFF3B3960),
        onTertiaryContainer = Color(0xFFE3E1FF),
        background = Color(0xFF0B0B0F),
        onBackground = Color(0xFFFFFFFF),
        surface = Color(0xFF0B0B0F),
        onSurface = Color(0xFFFFFFFF),
        surfaceVariant = Color(0xFF1A1A21), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFFA5A4B2),
        surfaceTint = Color(0xFFFFFFFF),
        inverseSurface = Color(0xFFFFFFFF),
        inverseOnSurface = Color(0xFF0B0B0F),
        outline = Color(0xFF7B7A88),
        outlineVariant = Color(0xFF34333F),
        surfaceContainerLowest = Color(0xFF08080A),
        surfaceContainerLow = Color(0xFF121217),
        surfaceContainer = Color(0xFF1A1A21), // Navigation bar background
        surfaceContainerHigh = Color(0xFF26262F),
        surfaceContainerHighest = Color(0xFF34333F),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFF1A1A21),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFDCDBE7),
        onPrimaryContainer = Color(0xFF0B0B0F),
        inversePrimary = Color(0xFFFFFFFF),
        secondary = Color(0xFF1A1A21), // Unread badge
        onSecondary = Color(0xFFFFFFFF), // Unread badge text
        secondaryContainer = Color(0xFFDCDBE7), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFF0B0B0F), // Navigation bar selector icon
        tertiary = Color(0xFF5B56A8), // Downloaded badge
        onTertiary = Color(0xFFFFFFFF), // Downloaded badge text
        tertiaryContainer = Color(0xFFE3E1FF),
        onTertiaryContainer = Color(0xFF1B1A4A),
        background = Color(0xFFF8F7FC),
        onBackground = Color(0xFF0B0B0F),
        surface = Color(0xFFF8F7FC),
        onSurface = Color(0xFF0B0B0F),
        surfaceVariant = Color(0xFFECEBF5), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFF595866),
        surfaceTint = Color(0xFF1A1A21),
        inverseSurface = Color(0xFF0B0B0F),
        inverseOnSurface = Color(0xFFF8F7FC),
        outline = Color(0xFF7B7A8A),
        outlineVariant = Color(0xFFCDCBDA),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFF2F1F8),
        surfaceContainer = Color(0xFFECEBF5), // Navigation bar background
        surfaceContainerHigh = Color(0xFFE2E0EF),
        surfaceContainerHighest = Color(0xFFD9D7E9),
    )
}
