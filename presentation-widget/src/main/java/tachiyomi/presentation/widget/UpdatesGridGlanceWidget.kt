package tachiyomi.presentation.widget

import android.annotation.SuppressLint
import androidx.compose.ui.unit.dp
import androidx.glance.ImageProvider
import androidx.glance.unit.ColorProvider

class UpdatesGridGlanceWidget : BaseUpdatesGridGlanceWidget() {
    override val foreground
        @SuppressLint("RestrictedApi")
        get() = ColorProvider(
            if (isExpressive) R.color.appwidget_on_background else R.color.appwidget_on_secondary_container,
        )
    override val background
        get() = ImageProvider(
            if (isExpressive) R.drawable.appwidget_background_expressive else R.drawable.appwidget_background,
        )
    override val backgroundRadius
        get() = if (isExpressive) {
            R.dimen.appwidget_background_radius_expressive
        } else {
            super.backgroundRadius
        }
    override val topPadding = 0.dp
    override val bottomPadding = 0.dp
}
