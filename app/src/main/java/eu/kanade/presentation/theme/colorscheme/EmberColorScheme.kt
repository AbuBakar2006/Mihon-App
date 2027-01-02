package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal object EmberColorScheme : BaseColorScheme() {

    override val darkScheme = darkColorScheme(
        primary = Color(0xFFFD6940),
        onPrimary = Color(0xFF2E0A00),
        primaryContainer = Color(0xFFFD6940),
        onPrimaryContainer = Color(0xFF2E0A00),
        inversePrimary = Color(0xFFC0320A),
        secondary = Color(0xFFFD6940), // Unread badge
        onSecondary = Color(0xFF2E0A00), // Unread badge text
        secondaryContainer = Color(0xFFC0320A), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFFFFFFFF), // Navigation bar selector icon
        tertiary = Color(0xFFF2F2F5), // Downloaded badge
        onTertiary = Color(0xFF0A0A0C), // Downloaded badge text
        tertiaryContainer = Color(0xFF3A3A42),
        onTertiaryContainer = Color(0xFFF2F2F5),
        background = Color(0xFF0F0F12),
        onBackground = Color(0xFFF2F2F5),
        surface = Color(0xFF0F0F12),
        onSurface = Color(0xFFF2F2F5),
        surfaceVariant = Color(0xFF1B1B20), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFFB9B9C2),
        surfaceTint = Color(0xFFFD6940),
        inverseSurface = Color(0xFFF2F2F5),
        inverseOnSurface = Color(0xFF0F0F12),
        outline = Color(0xFF8A8A94),
        outlineVariant = Color(0xFF3F3F47),
        surfaceContainerLowest = Color(0xFF0A0A0D),
        surfaceContainerLow = Color(0xFF151519),
        surfaceContainer = Color(0xFF1B1B20), // Navigation bar background
        surfaceContainerHigh = Color(0xFF26262C),
        surfaceContainerHighest = Color(0xFF313138),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFFC0320A),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFFD6940),
        onPrimaryContainer = Color(0xFF2E0A00),
        inversePrimary = Color(0xFFFD6940),
        secondary = Color(0xFFC0320A), // Unread badge
        onSecondary = Color(0xFFFFFFFF), // Unread badge text
        secondaryContainer = Color(0xFFFD6940), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFF2E0A00), // Navigation bar selector icon
        tertiary = Color(0xFF0A0A0C), // Downloaded badge
        onTertiary = Color(0xFFFFFFFF), // Downloaded badge text
        tertiaryContainer = Color(0xFFDEDEE4),
        onTertiaryContainer = Color(0xFF0A0A0C),
        background = Color(0xFFF2F2F5),
        onBackground = Color(0xFF0A0A0C),
        surface = Color(0xFFF2F2F5),
        onSurface = Color(0xFF0A0A0C),
        surfaceVariant = Color(0xFFFFFFFF), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFF5C5C64),
        surfaceTint = Color(0xFFC0320A),
        inverseSurface = Color(0xFF0A0A0C),
        inverseOnSurface = Color(0xFFF2F2F5),
        outline = Color(0xFF7A7A84),
        outlineVariant = Color(0xFFC9C9D1),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFFAFAFB),
        surfaceContainer = Color(0xFFFFFFFF), // Navigation bar background
        surfaceContainerHigh = Color(0xFFE6E6EB),
        surfaceContainerHighest = Color(0xFFDEDEE4),
    )
}
