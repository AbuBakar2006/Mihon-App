package tachiyomi.presentation.core.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import tachiyomi.presentation.core.components.LocalExpressiveUi

val ColorScheme.active: Color
    @Composable
    get() {
        return when {
            LocalExpressiveUi.current -> primary
            isSystemInDarkTheme() -> Color(255, 235, 59)
            else -> Color(255, 193, 7)
        }
    }
