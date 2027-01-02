package eu.kanade.presentation.more.settings.widget

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import eu.kanade.domain.ui.model.AppDesign
import tachiyomi.presentation.core.components.material.padding
import tachiyomi.presentation.core.i18n.stringResource

@Composable
internal fun AppDesignPreferenceWidget(
    title: String,
    value: AppDesign,
    onItemClick: (AppDesign) -> Unit,
) {
    BasePreferenceWidget(
        title = title,
        subcomponent = {
            Row(
                modifier = Modifier
                    .padding(horizontal = PrefsHorizontalPadding)
                    .padding(top = 12.dp)
                    .selectableGroup(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                AppDesign.entries.forEach { appDesign ->
                    AppDesignItem(
                        appDesign = appDesign,
                        selected = appDesign == value,
                        onClick = { onItemClick(appDesign) },
                        modifier = Modifier
                            .weight(1f, fill = false)
                            .widthIn(max = 190.dp),
                    )
                }
            }
        },
    )
}

@Composable
private fun AppDesignItem(
    appDesign: AppDesign,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(17.dp))
            .selectable(
                selected = selected,
                role = Role.RadioButton,
                onClick = onClick,
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        AppDesignPreview(
            isExpressive = appDesign == AppDesign.EXPRESSIVE,
            borderColor = if (selected) MaterialTheme.colorScheme.primary else DividerDefaults.color,
        )
        Text(
            text = stringResource(appDesign.titleRes),
            modifier = Modifier.padding(vertical = MaterialTheme.padding.small),
            fontWeight = if (selected) FontWeight.SemiBold else null,
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}

@Composable
private fun AppDesignPreview(
    isExpressive: Boolean,
    borderColor: Color,
) {
    val colorScheme = MaterialTheme.colorScheme
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(128.dp)
            .background(colorScheme.background, RoundedCornerShape(17.dp))
            .border(width = 4.dp, color = borderColor, shape = RoundedCornerShape(17.dp))
            .padding(horizontal = 14.dp, vertical = 15.dp),
    ) {
        // App bar
        Row(
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(if (isExpressive) 58.dp else 40.dp, if (isExpressive) 13.dp else 8.dp)
                    .background(colorScheme.onSurface, CircleShape),
            )
            Spacer(modifier = Modifier.weight(1f))
            repeat(2) {
                Box(
                    modifier = Modifier
                        .size(18.dp)
                        .background(
                            color = if (isExpressive) colorScheme.surfaceContainerHighest else Color.Transparent,
                            shape = CircleShape,
                        )
                        .padding(5.dp)
                        .background(colorScheme.onSurface.copy(alpha = 0.7f), CircleShape),
                )
            }
        }

        Spacer(modifier = Modifier.height(if (isExpressive) 8.dp else 6.dp))

        // List
        Column(verticalArrangement = Arrangement.spacedBy(if (isExpressive) 2.dp else 0.dp)) {
            PreviewTextWidths.forEachIndexed { index, textWidth ->
                val topCorner = if (index == 0) 8.dp else 3.dp
                val bottomCorner = if (index == PreviewTextWidths.lastIndex) 8.dp else 3.dp
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(if (isExpressive) 24.dp else 22.dp)
                        .background(
                            color = if (isExpressive) colorScheme.surfaceContainer else Color.Transparent,
                            shape = RoundedCornerShape(topCorner, topCorner, bottomCorner, bottomCorner),
                        )
                        .padding(horizontal = if (isExpressive) 8.dp else 2.dp),
                    horizontalArrangement = Arrangement.spacedBy(7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .background(
                                color = if (isExpressive) {
                                    colorScheme.primaryContainer
                                } else {
                                    colorScheme.onSurfaceVariant
                                },
                                shape = RoundedCornerShape(if (isExpressive) 4.dp else 2.dp),
                            ),
                    )
                    Box(
                        modifier = Modifier
                            .width(textWidth)
                            .height(5.dp)
                            .background(colorScheme.onSurface.copy(alpha = 0.6f), CircleShape),
                    )
                }
            }
        }
    }
}

private val PreviewTextWidths: List<Dp> = listOf(70.dp, 52.dp, 62.dp)
