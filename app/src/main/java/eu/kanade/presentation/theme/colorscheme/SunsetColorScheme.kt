package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal object SunsetColorScheme : BaseColorScheme() {

    override val darkScheme = darkColorScheme(
        primary = Color(0xFFEB596F),
        onPrimary = Color(0xFF1D0A12),
        primaryContainer = Color(0xFFF7B267),
        onPrimaryContainer = Color(0xFF2B0F1A),
        inversePrimary = Color(0xFFB0344A),
        secondary = Color(0xFFEB596F), // Unread badge
        onSecondary = Color(0xFF1D0A12), // Unread badge text
        secondaryContainer = Color(0xFFF7B267), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFF2B0F1A), // Navigation bar selector icon
        tertiary = Color(0xFFF4845F), // Downloaded badge
        onTertiary = Color(0xFF2B0F1A), // Downloaded badge text
        tertiaryContainer = Color(0xFF8A3A2A),
        onTertiaryContainer = Color(0xFFFFE3CC),
        background = Color(0xFF1D0A12),
        onBackground = Color(0xFFFFE3CC),
        surface = Color(0xFF1D0A12),
        onSurface = Color(0xFFFFE3CC),
        surfaceVariant = Color(0xFF2B0F1A), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFFDDB3A6),
        surfaceTint = Color(0xFFEB596F),
        inverseSurface = Color(0xFFFFE3CC),
        inverseOnSurface = Color(0xFF1D0A12),
        outline = Color(0xFFA67C76),
        outlineVariant = Color(0xFF55303A),
        surfaceContainerLowest = Color(0xFF14070D),
        surfaceContainerLow = Color(0xFF240D17),
        surfaceContainer = Color(0xFF2B0F1A), // Navigation bar background
        surfaceContainerHigh = Color(0xFF3B1826),
        surfaceContainerHighest = Color(0xFF4A2131),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFFB0344A),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFF7B267),
        onPrimaryContainer = Color(0xFF2B0F1A),
        inversePrimary = Color(0xFFEB596F),
        secondary = Color(0xFFB0344A), // Unread badge
        onSecondary = Color(0xFFFFFFFF), // Unread badge text
        secondaryContainer = Color(0xFFF7B267), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFF2B0F1A), // Navigation bar selector icon
        tertiary = Color(0xFFF4845F), // Downloaded badge
        onTertiary = Color(0xFF2B0F1A), // Downloaded badge text
        tertiaryContainer = Color(0xFFF4845F),
        onTertiaryContainer = Color(0xFF2B0F1A),
        background = Color(0xFFFFEEDF),
        onBackground = Color(0xFF2B0F1A),
        surface = Color(0xFFFFEEDF),
        onSurface = Color(0xFF2B0F1A),
        surfaceVariant = Color(0xFFFFE3CC), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFF6B3A42),
        surfaceTint = Color(0xFFB0344A),
        inverseSurface = Color(0xFF2B0F1A),
        inverseOnSurface = Color(0xFFFFEEDF),
        outline = Color(0xFF96666A),
        outlineVariant = Color(0xFFE9BFA3),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFFFE8D5),
        surfaceContainer = Color(0xFFFFE3CC), // Navigation bar background
        surfaceContainerHigh = Color(0xFFFFD6B3),
        surfaceContainerHighest = Color(0xFFFCC99D),
    )
}
