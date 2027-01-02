package eu.kanade.presentation.more.settings.widget

import android.graphics.drawable.AdaptiveIconDrawable
import androidx.annotation.DrawableRes
import androidx.appcompat.content.res.AppCompatResources
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.core.graphics.applyCanvas
import androidx.core.graphics.createBitmap
import eu.kanade.domain.ui.model.AppIcon
import tachiyomi.presentation.core.components.material.padding
import tachiyomi.presentation.core.i18n.stringResource

@Composable
internal fun AppIconPreferenceWidget(
    title: String,
    value: AppIcon,
    onItemClick: (AppIcon) -> Unit,
) {
    BasePreferenceWidget(
        title = title,
        subcomponent = {
            LazyRow(
                modifier = Modifier
                    .padding(top = MaterialTheme.padding.small)
                    .selectableGroup(),
                contentPadding = PaddingValues(horizontal = PrefsHorizontalPadding),
                horizontalArrangement = Arrangement.spacedBy(MaterialTheme.padding.small),
            ) {
                items(
                    items = AppIcon.entries,
                    key = { it.name },
                ) { appIcon ->
                    AppIconItem(
                        appIcon = appIcon,
                        selected = appIcon == value,
                        onClick = { onItemClick(appIcon) },
                    )
                }
            }
        },
    )
}

@Composable
private fun AppIconItem(
    appIcon: AppIcon,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val shape = RoundedCornerShape(14.dp)
    Image(
        painter = rememberAppIconPainter(appIcon.iconRes),
        contentDescription = stringResource(appIcon.titleRes),
        modifier = Modifier
            .size(AppIconSize)
            .clip(shape)
            .selectable(
                selected = selected,
                role = Role.RadioButton,
                onClick = onClick,
            )
            .border(
                width = if (selected) 3.dp else 1.dp,
                color = if (selected) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.outlineVariant
                },
                shape = shape,
            ),
    )
}

/**
 * Fills the whole square with the icon, instead of cutting it to the shape the launcher uses.
 */
@Composable
private fun rememberAppIconPainter(@DrawableRes iconRes: Int): Painter {
    val context = LocalContext.current
    val size = with(LocalDensity.current) { AppIconSize.roundToPx() }
    return remember(iconRes, size) {
        val icon = AppCompatResources.getDrawable(context, iconRes) as AdaptiveIconDrawable
        // A launcher cuts a quarter of the visible size off each side of the layers
        val cutOff = size / 4
        val bitmap = createBitmap(size, size).applyCanvas {
            listOf(icon.background, icon.foreground).forEach { layer ->
                layer.setBounds(-cutOff, -cutOff, size + cutOff, size + cutOff)
                layer.draw(this)
            }
        }
        BitmapPainter(bitmap.asImageBitmap())
    }
}

private val AppIconSize = 48.dp
