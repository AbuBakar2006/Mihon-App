package eu.kanade.presentation.manga.components

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.surfaceColorAtElevation
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import eu.kanade.presentation.components.AppBar
import eu.kanade.presentation.components.AppBarActions
import eu.kanade.presentation.components.AppBarTitle
import eu.kanade.presentation.components.DownloadDropdownMenu
import eu.kanade.presentation.manga.DownloadAction
import mihon.icons.materialsymbols.MaterialSymbols
import mihon.icons.materialsymbols.rounded.Download
import mihon.icons.materialsymbols.rounded.FilterList
import mihon.icons.materialsymbols.rounded.FlipToBack
import mihon.icons.materialsymbols.rounded.SelectAll
import tachiyomi.domain.manga.model.Manga
import tachiyomi.i18n.MR
import tachiyomi.presentation.core.i18n.stringResource
import tachiyomi.presentation.core.theme.active

@Composable
fun MangaToolbar(
    manga: Manga,
    isFullCover: Boolean,
    navigateUp: () -> Unit,
    actions: @Composable () -> Unit,

    // For action mode
    actionModeCounter: Int,
    onCancelActionMode: () -> Unit,
    onSelectAll: () -> Unit,
    onInvertSelection: () -> Unit,

    titleAlphaProvider: () -> Float,
    backgroundAlphaProvider: () -> Float,
    modifier: Modifier = Modifier,
    isOverCover: Boolean = false,
) {
    val isActionMode = actionModeCounter > 0
    OverCoverButtonTheme(isOverCover = isOverCover && !isActionMode) {
        AppBar(
            titleContent = {
                when {
                    isActionMode -> AppBarTitle(actionModeCounter.toString())
                    isFullCover -> ProvideTextStyle(
                        MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    ) {
                        AppBarTitle(manga.title, modifier = Modifier.alpha(titleAlphaProvider()))
                    }
                    else -> AppBarTitle(manga.title, modifier = Modifier.alpha(titleAlphaProvider()))
                }
            },
            modifier = modifier,
            backgroundColor = if (isFullCover && !isActionMode) {
                MaterialTheme.colorScheme.background.copy(alpha = backgroundAlphaProvider())
            } else {
                MaterialTheme.colorScheme
                    .surfaceColorAtElevation(3.dp)
                    .copy(alpha = if (isActionMode) 1f else backgroundAlphaProvider())
            },
            navigateUp = navigateUp,
            actions = {
                if (isActionMode) {
                    AppBarActions(
                        actions = listOf(
                            AppBar.Action(
                                title = stringResource(MR.strings.action_select_all),
                                icon = MaterialSymbols.Rounded.SelectAll,
                                onClick = onSelectAll,
                            ),
                            AppBar.Action(
                                title = stringResource(MR.strings.action_select_inverse),
                                icon = MaterialSymbols.Rounded.FlipToBack,
                                onClick = onInvertSelection,
                            ),
                        ),
                    )
                } else {
                    actions()
                }
            },
            isActionMode = isActionMode,
            onCancelActionMode = onCancelActionMode,
        )
    }
}

/**
 * Gives app bar buttons the color of the page while they are on top of the cover, to stand out from it.
 */
@Composable
internal fun OverCoverButtonTheme(
    isOverCover: Boolean,
    content: @Composable () -> Unit,
) {
    val colorScheme = MaterialTheme.colorScheme
    MaterialTheme(
        colorScheme = if (isOverCover) {
            colorScheme.copy(surfaceContainerHigh = colorScheme.background)
        } else {
            colorScheme
        },
        content = content,
    )
}

@Composable
fun MangaFilterAction(
    hasFilters: Boolean,
    onClickFilter: () -> Unit,
) {
    AppBarActions(actions = listOf(filterAction(hasFilters, onClickFilter)))
}

@Composable
private fun filterAction(hasFilters: Boolean, onClickFilter: () -> Unit) = AppBar.Action(
    title = stringResource(MR.strings.action_filter),
    icon = MaterialSymbols.Rounded.FilterList,
    iconTint = if (hasFilters) MaterialTheme.colorScheme.active else LocalContentColor.current,
    onClick = onClickFilter,
)

/**
 * @param isInChapterHeader Whether the actions are beside the chapter count, as on tablets with the Full cover layout.
 */
@Composable
fun MangaActions(
    hasFilters: Boolean,
    onClickFilter: (() -> Unit)?,
    onClickShare: (() -> Unit)?,
    onClickDownload: ((DownloadAction) -> Unit)?,
    onClickEditCategory: (() -> Unit)?,
    onClickRefresh: () -> Unit,
    onClickMigrate: (() -> Unit)?,
    onClickEditNotes: () -> Unit,
    isInChapterHeader: Boolean = false,
) {
    var downloadExpanded by remember { mutableStateOf(false) }
    if (onClickDownload != null) {
        val onDismissRequest = { downloadExpanded = false }
        DownloadDropdownMenu(
            expanded = downloadExpanded,
            onDismissRequest = onDismissRequest,
            onDownloadClicked = onClickDownload,
        )
    }

    AppBarActions(
        expressiveShape = if (isInChapterHeader) RoundedCornerShape(14.dp) else CircleShape,
        actions = buildList {
            if (onClickFilter != null && isInChapterHeader) {
                add(filterAction(hasFilters, onClickFilter))
            }
            if (onClickDownload != null) {
                add(
                    AppBar.Action(
                        title = stringResource(MR.strings.manga_download),
                        icon = MaterialSymbols.Rounded.Download,
                        onClick = { downloadExpanded = !downloadExpanded },
                    ),
                )
            }
            if (onClickFilter != null && !isInChapterHeader) {
                add(filterAction(hasFilters, onClickFilter))
            }
            add(
                AppBar.OverflowAction(
                    title = stringResource(MR.strings.action_webview_refresh),
                    onClick = onClickRefresh,
                ),
            )
            if (onClickEditCategory != null) {
                add(
                    AppBar.OverflowAction(
                        title = stringResource(MR.strings.action_edit_categories),
                        onClick = onClickEditCategory,
                    ),
                )
            }
            if (onClickMigrate != null) {
                add(
                    AppBar.OverflowAction(
                        title = stringResource(MR.strings.action_migrate),
                        onClick = onClickMigrate,
                    ),
                )
            }
            if (onClickShare != null) {
                add(
                    AppBar.OverflowAction(
                        title = stringResource(MR.strings.action_share),
                        onClick = onClickShare,
                    ),
                )
            }
            add(
                AppBar.OverflowAction(
                    title = stringResource(MR.strings.action_notes),
                    onClick = onClickEditNotes,
                ),
            )
        },
    )
}
