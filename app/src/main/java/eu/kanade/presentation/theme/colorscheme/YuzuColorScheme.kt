package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal object YuzuColorScheme : BaseColorScheme() {

    override val darkScheme = darkColorScheme(
        primary = Color(0xFFFFD659),
        onPrimary = Color(0xFF281E01),
        primaryContainer = Color(0xFF5D4900),
        onPrimaryContainer = Color(0xFFFFE6A6),
        inversePrimary = Color(0xFF241F11),
        secondary = Color(0xFFFFD659), // Unread badge
        onSecondary = Color(0xFF281E01), // Unread badge text
        secondaryContainer = Color(0xFF5D4900), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFFFFE6A6), // Navigation bar selector icon
        tertiary = Color(0xFFA9C7FF), // Downloaded badge
        onTertiary = Color(0xFF16130D), // Downloaded badge text
        tertiaryContainer = Color(0xFF00468B),
        onTertiaryContainer = Color(0xFFD6E3FF),
        background = Color(0xFF16130D),
        onBackground = Color(0xFFE9E1D6),
        surface = Color(0xFF16130D),
        onSurface = Color(0xFFE9E1D6),
        surfaceVariant = Color(0xFF231F17), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFFCEC5B7),
        surfaceTint = Color(0xFFFFD659),
        inverseSurface = Color(0xFFE9E1D6),
        inverseOnSurface = Color(0xFF16130D),
        outline = Color(0xFF9A9285),
        outlineVariant = Color(0xFF4B463B),
        surfaceContainerLowest = Color(0xFF0F0D09),
        surfaceContainerLow = Color(0xFF1C1912),
        surfaceContainer = Color(0xFF231F17), // Navigation bar background
        surfaceContainerHigh = Color(0xFF312C20),
        surfaceContainerHighest = Color(0xFF3B3526),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFF241F11),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFFFD659),
        onPrimaryContainer = Color(0xFF241A00),
        inversePrimary = Color(0xFFFFD659),
        secondary = Color(0xFF241F11), // Unread badge
        onSecondary = Color(0xFFFFFFFF), // Unread badge text
        secondaryContainer = Color(0xFFFFD659), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFF241A00), // Navigation bar selector icon
        tertiary = Color(0xFF205EAB), // Downloaded badge
        onTertiary = Color(0xFFFFFFFF), // Downloaded badge text
        tertiaryContainer = Color(0xFFD6E3FF),
        onTertiaryContainer = Color(0xFF001B3D),
        background = Color(0xFFFFF8F1),
        onBackground = Color(0xFF1E1B14),
        surface = Color(0xFFFFF8F1),
        onSurface = Color(0xFF1E1B14),
        surfaceVariant = Color(0xFFF6EDDE), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFF4B463B),
        surfaceTint = Color(0xFF241F11),
        inverseSurface = Color(0xFF1E1B14),
        inverseOnSurface = Color(0xFFFFF8F1),
        outline = Color(0xFF7F796D),
        outlineVariant = Color(0xFFCEC5B7),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFFAF2E8),
        surfaceContainer = Color(0xFFF6EDDE), // Navigation bar background
        surfaceContainerHigh = Color(0xFFEFE4D2),
        surfaceContainerHighest = Color(0xFFEADECA),
    )
}
