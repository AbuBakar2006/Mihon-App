package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal object SkyColorScheme : BaseColorScheme() {

    override val darkScheme = darkColorScheme(
        primary = Color(0xFF8CCBF5),
        onPrimary = Color(0xFF00344F),
        primaryContainer = Color(0xFF0B4C72),
        onPrimaryContainer = Color(0xFFCFE8FA),
        inversePrimary = Color(0xFF006BA6),
        secondary = Color(0xFF8CCBF5), // Unread badge
        onSecondary = Color(0xFF00344F), // Unread badge text
        secondaryContainer = Color(0xFF0B4C72), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFFCFE8FA), // Navigation bar selector icon
        tertiary = Color(0xFFDCE9F3), // Downloaded badge
        onTertiary = Color(0xFF0C2A3E), // Downloaded badge text
        tertiaryContainer = Color(0xFF2A4356),
        onTertiaryContainer = Color(0xFFDCE9F3),
        background = Color(0xFF0A1620),
        onBackground = Color(0xFFDCE9F3),
        surface = Color(0xFF0A1620),
        onSurface = Color(0xFFDCE9F3),
        surfaceVariant = Color(0xFF132431), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFFA9C0D2),
        surfaceTint = Color(0xFF8CCBF5),
        inverseSurface = Color(0xFFDCE9F3),
        inverseOnSurface = Color(0xFF0A1620),
        outline = Color(0xFF78909F),
        outlineVariant = Color(0xFF2F4556),
        surfaceContainerLowest = Color(0xFF070F16),
        surfaceContainerLow = Color(0xFF0F1D29),
        surfaceContainer = Color(0xFF132431), // Navigation bar background
        surfaceContainerHigh = Color(0xFF1B303F),
        surfaceContainerHighest = Color(0xFF253C4D),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFF006BA6),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFBFE0F5),
        onPrimaryContainer = Color(0xFF0C2A3E),
        inversePrimary = Color(0xFF8CCBF5),
        secondary = Color(0xFF006BA6), // Unread badge
        onSecondary = Color(0xFFFFFFFF), // Unread badge text
        secondaryContainer = Color(0xFFBFE0F5), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFF0C2A3E), // Navigation bar selector icon
        tertiary = Color(0xFF0C2A3E), // Downloaded badge
        onTertiary = Color(0xFFFFFFFF), // Downloaded badge text
        tertiaryContainer = Color(0xFFD3E3EF),
        onTertiaryContainer = Color(0xFF0C2A3E),
        background = Color(0xFFF3F8FC),
        onBackground = Color(0xFF0C2A3E),
        surface = Color(0xFFF3F8FC),
        onSurface = Color(0xFF0C2A3E),
        surfaceVariant = Color(0xFFE3EEF6), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFF466277),
        surfaceTint = Color(0xFF006BA6),
        inverseSurface = Color(0xFF0C2A3E),
        inverseOnSurface = Color(0xFFF3F8FC),
        outline = Color(0xFF6C8497),
        outlineVariant = Color(0xFFBFD2E0),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFEEF5FA),
        surfaceContainer = Color(0xFFE3EEF6), // Navigation bar background
        surfaceContainerHigh = Color(0xFFDCE9F3),
        surfaceContainerHighest = Color(0xFFD3E3EF),
    )
}
