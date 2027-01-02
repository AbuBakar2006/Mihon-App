package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal object InkColorScheme : BaseColorScheme() {

    override val darkScheme = darkColorScheme(
        primary = Color(0xFFF4E9E2),
        onPrimary = Color(0xFF241F1B),
        primaryContainer = Color(0xFF544942),
        onPrimaryContainer = Color(0xFFF7ECE5),
        inversePrimary = Color(0xFF26211D),
        secondary = Color(0xFFF4E9E2), // Unread badge
        onSecondary = Color(0xFF241F1B), // Unread badge text
        secondaryContainer = Color(0xFF544942), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFFF7ECE5), // Navigation bar selector icon
        tertiary = Color(0xFFFFA08E), // Downloaded badge
        onTertiary = Color(0xFF16130F), // Downloaded badge text
        tertiaryContainer = Color(0xFFD5341D),
        onTertiaryContainer = Color(0xFFFFFFFF),
        background = Color(0xFF16130F),
        onBackground = Color(0xFFE9E1DB),
        surface = Color(0xFF16130F),
        onSurface = Color(0xFFE9E1DB),
        surfaceVariant = Color(0xFF231F1B), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFFCEC5BD),
        surfaceTint = Color(0xFFF4E9E2),
        inverseSurface = Color(0xFFE9E1DB),
        inverseOnSurface = Color(0xFF16130F),
        outline = Color(0xFF9A928B),
        outlineVariant = Color(0xFF4B4640),
        surfaceContainerLowest = Color(0xFF0F0D0A),
        surfaceContainerLow = Color(0xFF1C1915),
        surfaceContainer = Color(0xFF231F1B), // Navigation bar background
        surfaceContainerHigh = Color(0xFF302B25),
        surfaceContainerHighest = Color(0xFF39332C),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFF26211D),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFE4D4CA),
        onPrimaryContainer = Color(0xFF201B17),
        inversePrimary = Color(0xFFF4E9E2),
        secondary = Color(0xFF26211D), // Unread badge
        onSecondary = Color(0xFFFFFFFF), // Unread badge text
        secondaryContainer = Color(0xFFE4D4CA), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFF201B17), // Navigation bar selector icon
        tertiary = Color(0xFFCB2C16), // Downloaded badge
        onTertiary = Color(0xFFFFFFFF), // Downloaded badge text
        tertiaryContainer = Color(0xFFD5341D),
        onTertiaryContainer = Color(0xFFFFFFFF),
        background = Color(0xFFFFF8F4),
        onBackground = Color(0xFF1E1B17),
        surface = Color(0xFFFFF8F4),
        onSurface = Color(0xFF1E1B17),
        surfaceVariant = Color(0xFFF6ECE4), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFF4B4640),
        surfaceTint = Color(0xFF26211D),
        inverseSurface = Color(0xFF1E1B17),
        inverseOnSurface = Color(0xFFFFF8F4),
        outline = Color(0xFF7F7972),
        outlineVariant = Color(0xFFCEC5BD),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFFAF2EC),
        surfaceContainer = Color(0xFFF6ECE4), // Navigation bar background
        surfaceContainerHigh = Color(0xFFEEE4DA),
        surfaceContainerHighest = Color(0xFFE8DED3),
    )
}
