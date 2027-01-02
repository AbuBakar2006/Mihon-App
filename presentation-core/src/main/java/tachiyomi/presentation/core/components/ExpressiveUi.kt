package tachiyomi.presentation.core.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Whether the Expressive design is turned on in the appearance settings.
 */
val LocalExpressiveUi = staticCompositionLocalOf { false }

private val GroupOuterCorner = 20.dp
private val GroupInnerCorner = 6.dp
private val GroupGap = 3.dp

/**
 * Draws a list row as part of a rounded card in the Expressive design, and leaves it as it is otherwise.
 */
@Composable
fun Modifier.groupedItem(isFirst: Boolean, isLast: Boolean, horizontalPadding: Dp = 16.dp): Modifier {
    if (!LocalExpressiveUi.current) return this
    val topCorner = if (isFirst) GroupOuterCorner else GroupInnerCorner
    val bottomCorner = if (isLast) GroupOuterCorner else GroupInnerCorner
    return this
        .padding(start = horizontalPadding, end = horizontalPadding, bottom = GroupGap)
        .clip(RoundedCornerShape(topCorner, topCorner, bottomCorner, bottomCorner))
        .background(MaterialTheme.colorScheme.surfaceContainer)
}

/**
 * Tabs of the Expressive design, drawn as connected buttons.
 *
 * @param scrollable Whether tabs take the width they need and scroll, instead of sharing the available width.
 */
@Composable
fun ConnectedTabRow(
    selectedTabIndex: Int,
    tabCount: Int,
    onTabClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
    scrollable: Boolean = false,
    label: @Composable (Int) -> Unit,
) {
    val contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 12.dp)
    val tab: @Composable (Int, Modifier) -> Unit = { index, tabModifier ->
        ConnectedTab(
            selected = index == selectedTabIndex,
            isFirst = index == 0,
            isLast = index == tabCount - 1,
            onClick = { onTabClick(index) },
            // Tabs that share the width need it for their names
            horizontalPadding = if (scrollable) 16.dp else 6.dp,
            modifier = tabModifier,
            label = { label(index) },
        )
    }

    if (scrollable) {
        val listState = rememberLazyListState()
        LaunchedEffect(selectedTabIndex) {
            listState.animateScrollToItem(selectedTabIndex)
        }
        LazyRow(
            modifier = modifier.selectableGroup(),
            state = listState,
            contentPadding = contentPadding,
            horizontalArrangement = Arrangement.spacedBy(GroupGap),
        ) {
            items(tabCount) { tab(it, Modifier) }
        }
    } else {
        Row(
            modifier = modifier
                .selectableGroup()
                .padding(contentPadding),
            horizontalArrangement = Arrangement.spacedBy(GroupGap),
        ) {
            repeat(tabCount) { tab(it, Modifier.weight(1f)) }
        }
    }
}

@Composable
private fun ConnectedTab(
    selected: Boolean,
    isFirst: Boolean,
    isLast: Boolean,
    onClick: () -> Unit,
    horizontalPadding: Dp,
    modifier: Modifier = Modifier,
    label: @Composable () -> Unit,
) {
    val startCorner = if (selected || isFirst) 22.dp else 8.dp
    val endCorner = if (selected || isLast) 22.dp else 8.dp
    Surface(
        selected = selected,
        onClick = onClick,
        modifier = modifier.semantics { role = Role.Tab },
        shape = RoundedCornerShape(
            topStart = startCorner,
            topEnd = endCorner,
            bottomEnd = endCorner,
            bottomStart = startCorner,
        ),
        color = if (selected) {
            MaterialTheme.colorScheme.primary
        } else {
            MaterialTheme.colorScheme.surfaceContainerHighest
        },
    ) {
        Box(
            modifier = Modifier
                .heightIn(min = 44.dp)
                .padding(horizontal = horizontalPadding),
            contentAlignment = Alignment.Center,
        ) {
            ProvideTextStyle(
                value = MaterialTheme.typography.titleSmall.merge(
                    fontWeight = if (selected) FontWeight.Bold else null,
                ),
                content = label,
            )
        }
    }
}
