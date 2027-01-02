package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal object MatchaColorScheme : BaseColorScheme() {

    override val darkScheme = darkColorScheme(
        primary = Color(0xFFA8D383),
        onPrimary = Color(0xFF193800),
        primaryContainer = Color(0xFF2C4F0E),
        onPrimaryContainer = Color(0xFFD3EABC),
        inversePrimary = Color(0xFF436825),
        secondary = Color(0xFFA8D383), // Unread badge
        onSecondary = Color(0xFF193800), // Unread badge text
        secondaryContainer = Color(0xFF2C4F0E), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFFD3EABC), // Navigation bar selector icon
        tertiary = Color(0xFFFFBA3E), // Downloaded badge
        onTertiary = Color(0xFF12140D), // Downloaded badge text
        tertiaryContainer = Color(0xFF604100),
        onTertiaryContainer = Color(0xFFFFDEAE),
        background = Color(0xFF12140D),
        onBackground = Color(0xFFE3E3D7),
        surface = Color(0xFF12140D),
        onSurface = Color(0xFFE3E3D7),
        surfaceVariant = Color(0xFF1E2118), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFFC6C8B9),
        surfaceTint = Color(0xFFA8D383),
        inverseSurface = Color(0xFFE3E3D7),
        inverseOnSurface = Color(0xFF12140D),
        outline = Color(0xFF939587),
        outlineVariant = Color(0xFF46483C),
        surfaceContainerLowest = Color(0xFF0D0E09),
        surfaceContainerLow = Color(0xFF181A12),
        surfaceContainer = Color(0xFF1E2118), // Navigation bar background
        surfaceContainerHigh = Color(0xFF2A2D21),
        surfaceContainerHighest = Color(0xFF323527),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFF436825),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFD3EABC),
        onPrimaryContainer = Color(0xFF0C2000),
        inversePrimary = Color(0xFFA8D383),
        secondary = Color(0xFF436825), // Unread badge
        onSecondary = Color(0xFFFFFFFF), // Unread badge text
        secondaryContainer = Color(0xFFD3EABC), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFF0C2000), // Navigation bar selector icon
        tertiary = Color(0xFF7F5600), // Downloaded badge
        onTertiary = Color(0xFFFFFFFF), // Downloaded badge text
        tertiaryContainer = Color(0xFFFFDEAE),
        onTertiaryContainer = Color(0xFF281900),
        background = Color(0xFFFBFAF0),
        onBackground = Color(0xFF1B1C15),
        surface = Color(0xFFFBFAF0),
        onSurface = Color(0xFF1B1C15),
        surfaceVariant = Color(0xFFEEEFDF), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFF46483C),
        surfaceTint = Color(0xFF436825),
        inverseSurface = Color(0xFF1B1C15),
        inverseOnSurface = Color(0xFFFBFAF0),
        outline = Color(0xFF797B6E),
        outlineVariant = Color(0xFFC6C8B9),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFF4F4E8),
        surfaceContainer = Color(0xFFEEEFDF), // Navigation bar background
        surfaceContainerHigh = Color(0xFFE5E7D3),
        surfaceContainerHighest = Color(0xFFDFE1CB),
    )
}
