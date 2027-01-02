package eu.kanade.presentation.more.settings.widget

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import tachiyomi.presentation.core.components.LocalExpressiveUi
import tachiyomi.presentation.core.theme.header

@Composable
fun PreferenceGroupHeader(title: String, highlighted: Boolean = false) {
    Box(
        contentAlignment = Alignment.CenterStart,
        modifier = Modifier
            .fillMaxWidth()
            .highlightBackground(highlighted)
            .padding(bottom = 8.dp, top = 14.dp),
    ) {
        Text(
            text = title,
            modifier = Modifier.padding(horizontal = PrefsHorizontalPadding),
            style = if (LocalExpressiveUi.current) {
                MaterialTheme.typography.header
            } else {
                MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.secondary)
            },
        )
    }
}
