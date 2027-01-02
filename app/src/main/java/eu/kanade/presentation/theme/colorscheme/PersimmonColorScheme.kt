package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal object PersimmonColorScheme : BaseColorScheme() {

    override val darkScheme = darkColorScheme(
        primary = Color(0xFFFF903D),
        onPrimary = Color(0xFF341100),
        primaryContainer = Color(0xFFFF903D),
        onPrimaryContainer = Color(0xFF341100),
        inversePrimary = Color(0xFFA64C00),
        secondary = Color(0xFFFF903D), // Unread badge
        onSecondary = Color(0xFF341100), // Unread badge text
        secondaryContainer = Color(0xFFA64C00), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFFFFFFFF), // Navigation bar selector icon
        tertiary = Color(0xFF72D6D4), // Downloaded badge
        onTertiary = Color(0xFF1A120D), // Downloaded badge text
        tertiaryContainer = Color(0xFF00504F),
        onTertiaryContainer = Color(0xFFADEEEC),
        background = Color(0xFF1A120D),
        onBackground = Color(0xFFF0DFD7),
        surface = Color(0xFF1A120D),
        onSurface = Color(0xFFF0DFD7),
        surfaceVariant = Color(0xFF281D18), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFFD7C3B8),
        surfaceTint = Color(0xFFFF903D),
        inverseSurface = Color(0xFFF0DFD7),
        inverseOnSurface = Color(0xFF1A120D),
        outline = Color(0xFFA29086),
        outlineVariant = Color(0xFF52443C),
        surfaceContainerLowest = Color(0xFF120D09),
        surfaceContainerLow = Color(0xFF211812),
        surfaceContainer = Color(0xFF281D18), // Navigation bar background
        surfaceContainerHigh = Color(0xFF372921),
        surfaceContainerHighest = Color(0xFF423127),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFFA64C00),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFFF903D),
        onPrimaryContainer = Color(0xFF341100),
        inversePrimary = Color(0xFFFF903D),
        secondary = Color(0xFFA64C00), // Unread badge
        onSecondary = Color(0xFFFFFFFF), // Unread badge text
        secondaryContainer = Color(0xFFFF903D), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFF341100), // Navigation bar selector icon
        tertiary = Color(0xFF006A68), // Downloaded badge
        onTertiary = Color(0xFFFFFFFF), // Downloaded badge text
        tertiaryContainer = Color(0xFF8FF3F0),
        onTertiaryContainer = Color(0xFF00201F),
        background = Color(0xFFFFF8F5),
        onBackground = Color(0xFF221A15),
        surface = Color(0xFFFFF8F5),
        onSurface = Color(0xFF221A15),
        surfaceVariant = Color(0xFFFFEADF), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFF52443C),
        surfaceTint = Color(0xFFA64C00),
        inverseSurface = Color(0xFF221A15),
        inverseOnSurface = Color(0xFFFFF8F5),
        outline = Color(0xFF87776E),
        outlineVariant = Color(0xFFD7C3B8),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFFFF1EA),
        surfaceContainer = Color(0xFFFFEADF), // Navigation bar background
        surfaceContainerHigh = Color(0xFFFAE0D3),
        surfaceContainerHighest = Color(0xFFF6D9CB),
    )
}
