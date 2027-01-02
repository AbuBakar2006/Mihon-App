package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal object PlumColorScheme : BaseColorScheme() {

    override val darkScheme = darkColorScheme(
        primary = Color(0xFFEA84D2),
        onPrimary = Color(0xFF5E0053),
        primaryContainer = Color(0xFF7E186F),
        onPrimaryContainer = Color(0xFFFFD7F0),
        inversePrimary = Color(0xFF9B3489),
        secondary = Color(0xFFEA84D2), // Unread badge
        onSecondary = Color(0xFF5E0053), // Unread badge text
        secondaryContainer = Color(0xFF7E186F), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFFFFD7F0), // Navigation bar selector icon
        tertiary = Color(0xFF99CBFF), // Downloaded badge
        onTertiary = Color(0xFF181215), // Downloaded badge text
        tertiaryContainer = Color(0xFF004A78),
        onTertiaryContainer = Color(0xFFCFE5FF),
        background = Color(0xFF181215),
        onBackground = Color(0xFFECDFE5),
        surface = Color(0xFF181215),
        onSurface = Color(0xFFECDFE5),
        surfaceVariant = Color(0xFF251D22), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFFD2C2CA),
        surfaceTint = Color(0xFFEA84D2),
        inverseSurface = Color(0xFFECDFE5),
        inverseOnSurface = Color(0xFF181215),
        outline = Color(0xFF9D9097),
        outlineVariant = Color(0xFF4E444A),
        surfaceContainerLowest = Color(0xFF110D0F),
        surfaceContainerLow = Color(0xFF1E181C),
        surfaceContainer = Color(0xFF251D22), // Navigation bar background
        surfaceContainerHigh = Color(0xFF342930),
        surfaceContainerHighest = Color(0xFF3E313A),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFF9B3489),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFFFD7F0),
        onPrimaryContainer = Color(0xFF310D2A),
        inversePrimary = Color(0xFFEA84D2),
        secondary = Color(0xFF9B3489), // Unread badge
        onSecondary = Color(0xFFFFFFFF), // Unread badge text
        secondaryContainer = Color(0xFFFFD7F0), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFF310D2A), // Navigation bar selector icon
        tertiary = Color(0xFF00629D), // Downloaded badge
        onTertiary = Color(0xFFFFFFFF), // Downloaded badge text
        tertiaryContainer = Color(0xFFCFE5FF),
        onTertiaryContainer = Color(0xFF001D34),
        background = Color(0xFFFFF7F9),
        onBackground = Color(0xFF201A1E),
        surface = Color(0xFFFFF7F9),
        onSurface = Color(0xFF201A1E),
        surfaceVariant = Color(0xFFFAE9F1), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFF4E444A),
        surfaceTint = Color(0xFF9B3489),
        inverseSurface = Color(0xFF201A1E),
        inverseOnSurface = Color(0xFFFFF7F9),
        outline = Color(0xFF83767D),
        outlineVariant = Color(0xFFD2C2CA),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFFCF0F5),
        surfaceContainer = Color(0xFFFAE9F1), // Navigation bar background
        surfaceContainerHigh = Color(0xFFF4E0EA),
        surfaceContainerHighest = Color(0xFFF0DAE5),
    )
}
