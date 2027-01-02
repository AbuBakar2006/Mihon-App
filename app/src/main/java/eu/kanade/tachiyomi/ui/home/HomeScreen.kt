package eu.kanade.tachiyomi.ui.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.graphics.res.animatedVectorResource
import androidx.compose.animation.graphics.res.rememberAnimatedVectorPainter
import androidx.compose.animation.graphics.vector.AnimatedImageVector
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.WideNavigationRailDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteItem
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteType
import androidx.compose.material3.adaptive.navigationsuite.rememberNavigationSuiteScaffoldState
import androidx.compose.material3.surfaceColorAtElevation
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.center
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastForEach
import androidx.navigation3.runtime.NavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.result.LocalResultEventBus
import androidx.navigation3.runtime.result.ResultEffect
import eu.kanade.presentation.components.FloatingBarReservedHeight
import eu.kanade.presentation.components.FloatingBarSurface
import eu.kanade.presentation.components.FloatingBottomBar
import eu.kanade.presentation.util.rememberAnimatedVectorPainter
import eu.kanade.tachiyomi.R
import eu.kanade.tachiyomi.ui.browse.BrowseShowExtensionsEvent
import eu.kanade.tachiyomi.ui.browse.BrowseTab
import eu.kanade.tachiyomi.ui.history.HistoryTab
import eu.kanade.tachiyomi.ui.library.LibrarySearchEvent
import eu.kanade.tachiyomi.ui.library.LibraryTab
import eu.kanade.tachiyomi.ui.more.MoreTab
import eu.kanade.tachiyomi.ui.updates.UpdatesTab
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.serialization.Serializable
import mihon.app.di.appGraph
import mihon.core.navigation.DownloadQueueRoute
import mihon.core.navigation.LocalNavigator
import mihon.core.navigation.MangaRoute
import mihon.core.navigation.Navigator
import mihon.core.navigation.NavigatorDisplay
import mihon.core.navigation.predictiveBackPop
import mihon.core.navigation.rememberNavigator
import mihon.core.navigation.rememberPredictiveBackNavEntryDecorator
import mihon.presentation.core.util.isTabletUi
import soup.compose.material.motion.animation.materialFadeThroughIn
import soup.compose.material.motion.animation.materialFadeThroughOut
import tachiyomi.i18n.MR
import tachiyomi.presentation.core.components.LocalExpressiveUi
import tachiyomi.presentation.core.components.material.LocalFloatingNavigationBarHeight
import tachiyomi.presentation.core.i18n.pluralStringResource
import tachiyomi.presentation.core.i18n.stringResource
import tachiyomi.presentation.core.util.collectAsState

@Serializable
sealed interface TopLevelRoute : NavKey {

    val reselectEventKey: String
        get() = "TabReselectEvent:$this"

    @Composable
    fun options(isSelected: Boolean): TabOptions

    @Serializable
    data object Library : TopLevelRoute {
        @Composable
        override fun options(isSelected: Boolean): TabOptions {
            val image = AnimatedImageVector.animatedVectorResource(R.drawable.animated_library)
            return TabOptions(
                title = stringResource(MR.strings.label_library),
                icon = rememberAnimatedVectorPainter(image, isSelected),
            )
        }
    }

    @Serializable
    data object Updates : TopLevelRoute {
        @Composable
        override fun options(isSelected: Boolean): TabOptions {
            val image = AnimatedImageVector.animatedVectorResource(R.drawable.animated_updates)
            return TabOptions(
                title = stringResource(MR.strings.label_recent_updates),
                icon = rememberAnimatedVectorPainter(image, isSelected),
            )
        }
    }

    @Serializable
    data object History : TopLevelRoute {
        @Composable
        override fun options(isSelected: Boolean): TabOptions {
            val image = AnimatedImageVector.animatedVectorResource(R.drawable.animated_history)
            return TabOptions(
                title = stringResource(MR.strings.label_recent_manga),
                icon = rememberAnimatedVectorPainter(image, isSelected),
            )
        }
    }

    @Serializable
    data object Browse : TopLevelRoute {
        @Composable
        override fun options(isSelected: Boolean): TabOptions {
            val enter = AnimatedImageVector.animatedVectorResource(R.drawable.animated_browse_enter)
            val exit = AnimatedImageVector.animatedVectorResource(R.drawable.animated_browse_exit)
            return TabOptions(
                title = stringResource(MR.strings.browse),
                icon = rememberAnimatedVectorPainter(enter, exit, isSelected),
            )
        }
    }

    @Serializable
    data object More : TopLevelRoute {
        @Composable
        override fun options(isSelected: Boolean): TabOptions {
            val enter = AnimatedImageVector.animatedVectorResource(R.drawable.animated_more_enter)
            val exit = AnimatedImageVector.animatedVectorResource(R.drawable.animated_more_exit)
            return TabOptions(
                title = stringResource(MR.strings.label_more),
                icon = rememberAnimatedVectorPainter(enter, exit, isSelected),
            )
        }
    }
}

@Composable
fun HomeScreen() {
    val tabNavigator = rememberNavigator(TopLevelRoute.Library)
    val navigator = LocalNavigator.current
    val resultEventBus = LocalResultEventBus.current
    val tabletUi = isTabletUi()
    // Tablet UI can be turned on for phones too, where the wide rail would take most of the screen
    val wideRail = tabletUi && LocalExpressiveUi.current && LocalWindowInfo.current.containerDpSize.width >= 840.dp
    val navigationSuiteType = when {
        wideRail -> NavigationSuiteType.WideNavigationRailExpanded
        tabletUi -> NavigationSuiteType.NavigationRail
        else -> NavigationSuiteType.NavigationBar
    }
    val context = LocalContext.current
    val floatingNavigationBar by remember { context.appGraph.uiPreferences.floatingNavigationBar }.collectAsState()
    var navigationVisible by remember { mutableStateOf(true) }
    val navigationSuiteState = rememberNavigationSuiteScaffoldState()
    LaunchedEffect(navigationSuiteState, tabletUi) {
        if (tabletUi) navigationSuiteState.show()
    }

    ResultEffect<ShowBottomNavEvent> {
        navigationVisible = tabletUi || it.visible
        if (navigationVisible) {
            navigationSuiteState.show()
        } else {
            navigationSuiteState.hide()
        }
    }

    if (floatingNavigationBar) {
        FloatingNavigationScaffold(
            tabletUi = tabletUi,
            visible = navigationVisible,
            tabNavigator = tabNavigator,
        ) {
            HomeContent(tabNavigator)
        }
    } else {
        NavigationSuiteScaffold(
            navigationSuiteType = navigationSuiteType,
            state = navigationSuiteState,
            navigationSuiteColors = NavigationSuiteDefaults.colors(
                navigationRailContainerColor = MaterialTheme.colorScheme
                    .surfaceColorAtElevation(3.dp),
                wideNavigationRailColors = WideNavigationRailDefaults.colors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer,
                ),
            ),
            navigationItemVerticalArrangement = if (wideRail) Arrangement.Top else Arrangement.Center,
            navigationItems = {
                TABS.fastForEach { NavigationSuiteItem(it, tabNavigator, navigationSuiteType) }
            },
            primaryActionContent = {
                if (wideRail) {
                    Text(
                        text = stringResource(MR.strings.app_name),
                        modifier = Modifier.padding(start = 36.dp, bottom = 16.dp),
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                    )
                }
            },
        ) {
            HomeContent(tabNavigator)
        }
    }

    ResultEffect<TabEvent> {
        val route = when (it) {
            is TabEvent.Library -> {
                if (it.query != null) resultEventBus.sendResult(LibrarySearchEvent(it.query))
                TopLevelRoute.Library
            }
            TabEvent.Updates -> TopLevelRoute.Updates
            TabEvent.History -> TopLevelRoute.History
            is TabEvent.Browse -> {
                if (it.toExtensions) resultEventBus.sendResult(BrowseShowExtensionsEvent)
                TopLevelRoute.Browse
            }
            is TabEvent.More -> TopLevelRoute.More
        }
        tabNavigator.replaceAll(route)

        if (it is TabEvent.Library && it.mangaIdToOpen != null) {
            navigator.push(MangaRoute(it.mangaIdToOpen))
        }
        if (it is TabEvent.More && it.toDownloads) {
            navigator.push(DownloadQueueRoute)
        }
    }
}

@Composable
private fun HomeContent(tabNavigator: Navigator) {
    val tabStateHolder = rememberSaveableStateHolder()
    NavigatorDisplay(
        navigator = tabNavigator,
        entryDecorators = listOf(
            remember(tabStateHolder) {
                NavEntryDecorator { entry ->
                    tabStateHolder.SaveableStateProvider(entry.contentKey) { entry.Content() }
                }
            },
            rememberPredictiveBackNavEntryDecorator(tabNavigator),
        ),
        transitionSpec = { spec },
        popTransitionSpec = { spec },
        predictivePopTransitionSpec = { predictiveBackPop() },
        entryProvider = entryProvider {
            entry<TopLevelRoute.Library> {
                LibraryTab()
            }

            entry<TopLevelRoute.Updates> {
                UpdatesTab()
            }

            entry<TopLevelRoute.History> {
                HistoryTab()
            }

            entry<TopLevelRoute.Browse> {
                BrowseTab()
            }

            entry<TopLevelRoute.More> {
                MoreTab()
            }
        },
    )
}

@Composable
private fun FloatingNavigationScaffold(
    tabletUi: Boolean,
    visible: Boolean,
    tabNavigator: Navigator,
    content: @Composable () -> Unit,
) {
    if (tabletUi) {
        val railInsets = WindowInsets.systemBars.union(WindowInsets.displayCutout)
            .only(WindowInsetsSides.Start + WindowInsetsSides.Vertical)
        Row(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            FloatingBarSurface(
                modifier = Modifier
                    .windowInsetsPadding(railInsets)
                    .padding(start = 12.dp)
                    .width(72.dp),
            ) {
                val (tabsModifier, highlightedTab) = Modifier.draggableTabIndicator(tabNavigator, Orientation.Vertical)
                Column(modifier = Modifier.padding(vertical = 8.dp).then(tabsModifier)) {
                    TABS.fastForEach {
                        FloatingNavigationItem(
                            tab = it,
                            highlighted = it == highlightedTab,
                            tabNavigator = tabNavigator,
                            // Shrinks when a phone held sideways has no room for all tabs
                            modifier = Modifier
                                .weight(1f, fill = false)
                                .fillMaxWidth()
                                .height(60.dp),
                        )
                    }
                }
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .consumeWindowInsets(railInsets.only(WindowInsetsSides.Start)),
            ) {
                content()
            }
        }
    } else {
        Box(modifier = Modifier.fillMaxSize()) {
            CompositionLocalProvider(
                LocalFloatingNavigationBarHeight provides if (visible) FloatingBarReservedHeight else 0.dp,
                content = content,
            )
            AnimatedVisibility(
                visible = visible,
                modifier = Modifier.align(Alignment.BottomCenter),
                // The action buttons of a selection fade in at the same place
                enter = fadeIn(),
                exit = fadeOut(),
            ) {
                val (tabsModifier, highlightedTab) = Modifier.draggableTabIndicator(
                    tabNavigator,
                    Orientation.Horizontal,
                )
                FloatingBottomBar {
                    Row(modifier = tabsModifier) {
                        TABS.fastForEach {
                            FloatingNavigationItem(
                                tab = it,
                                highlighted = it == highlightedTab,
                                tabNavigator = tabNavigator,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(60.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Draws the indicator of the selected tab behind a row or column of evenly sized tabs. Dragging anywhere on it moves the
 * indicator with the finger, and releasing it opens the tab below.
 *
 * @return The modifier for the row or column, and the tab to show as selected.
 */
@Composable
private fun Modifier.draggableTabIndicator(
    tabNavigator: Navigator,
    orientation: Orientation,
): Pair<Modifier, TopLevelRoute> {
    val isHorizontal = orientation == Orientation.Horizontal
    val isReversed = isHorizontal && LocalLayoutDirection.current == LayoutDirection.Rtl
    var length by remember { mutableIntStateOf(0) }
    var dragPosition by remember { mutableStateOf<Float?>(null) }

    val highlightedIndex = dragPosition?.let { tabIndexAt(it, length) } ?: TABS.indexOf(tabNavigator.current)
    val indicatorPosition = animateFloatAsState(
        targetValue = dragPosition
            ?.let { (it / length * TABS.size - 0.5f).coerceIn(0f, TABS.lastIndex.toFloat()) }
            ?: highlightedIndex.toFloat(),
        animationSpec = spring(stiffness = Spring.StiffnessMedium),
        label = "tabIndicator",
    )
    val indicatorColor = MaterialTheme.colorScheme.primaryContainer

    val modifier = this
        .selectableGroup()
        .onSizeChanged { length = if (isHorizontal) it.width else it.height }
        .draggable(
            state = rememberDraggableState { delta -> dragPosition = dragPosition?.plus(delta) },
            orientation = orientation,
            reverseDirection = isReversed,
            onDragStarted = { start ->
                dragPosition = when {
                    isReversed -> length - start.x
                    isHorizontal -> start.x
                    else -> start.y
                }
            },
            onDragStopped = {
                val tab = dragPosition?.let { TABS[tabIndexAt(it, length)] }
                if (tab != null && tab != tabNavigator.current) tabNavigator.replaceAll(tab)
                dragPosition = null
            },
        )
        .drawBehind {
            val indicatorSize = Size(width = 56.dp.toPx(), height = FloatingTabIconHeight.toPx())
            val visualPosition = if (isReversed) TABS.lastIndex - indicatorPosition.value else indicatorPosition.value
            val tabLength = length.toFloat() / TABS.size
            val iconCenter = (FloatingTabTopPadding + FloatingTabIconHeight / 2).toPx()
            val indicatorCenter = if (isHorizontal) {
                Offset((visualPosition + 0.5f) * tabLength, iconCenter)
            } else {
                Offset(center.x, visualPosition * tabLength + iconCenter)
            }
            drawRoundRect(
                color = indicatorColor,
                topLeft = indicatorCenter - indicatorSize.center,
                size = indicatorSize,
                cornerRadius = CornerRadius(indicatorSize.height / 2),
            )
        }
    return modifier to TABS[highlightedIndex]
}

private fun tabIndexAt(position: Float, length: Int): Int {
    return (position / length * TABS.size).toInt().coerceIn(TABS.indices)
}

@Composable
private fun FloatingNavigationItem(
    tab: TopLevelRoute,
    highlighted: Boolean,
    tabNavigator: Navigator,
    modifier: Modifier = Modifier,
) {
    val options = tab.options(highlighted)
    Column(
        modifier = modifier
            .selectable(
                selected = tabNavigator.current == tab,
                interactionSource = null,
                indication = null,
                role = Role.Tab,
                onClick = tabClickAction(tab, tabNavigator),
            )
            .padding(top = FloatingTabTopPadding),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Box(
            modifier = Modifier.height(FloatingTabIconHeight),
            contentAlignment = Alignment.Center,
        ) {
            BadgedBox(badge = { tabBadge(tab)?.invoke() }) {
                Icon(
                    painter = options.icon,
                    contentDescription = null,
                    tint = if (highlighted) {
                        MaterialTheme.colorScheme.onPrimaryContainer
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                )
            }
        }
        Text(
            text = options.title,
            color = if (highlighted) {
                MaterialTheme.colorScheme.onSurface
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            },
            style = MaterialTheme.typography.labelMedium,
            fontWeight = if (highlighted) FontWeight.Bold else FontWeight.Medium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun tabClickAction(tab: TopLevelRoute, tabNavigator: Navigator): () -> Unit {
    val resultEventBus = LocalResultEventBus.current
    return {
        if (tabNavigator.current != tab) {
            tabNavigator.replaceAll(tab)
        } else {
            resultEventBus.sendResult(
                resultKey = tab.reselectEventKey,
                result = Unit,
            )
        }
    }
}

@Composable
private fun NavigationSuiteItem(
    tab: TopLevelRoute,
    tabNavigator: Navigator,
    navigationSuiteType: NavigationSuiteType,
) {
    val selected = tabNavigator.current == tab
    val options = tab.options(selected)
    val highlightLabel = selected &&
        LocalExpressiveUi.current &&
        navigationSuiteType != NavigationSuiteType.WideNavigationRailExpanded

    NavigationSuiteItem(
        navigationSuiteType = navigationSuiteType,
        selected = selected,
        onClick = tabClickAction(tab, tabNavigator),
        icon = {
            Icon(
                painter = options.icon,
                contentDescription = options.title,
            )
        },
        label = {
            Text(
                text = options.title,
                color = if (highlightLabel) MaterialTheme.colorScheme.onSurface else Color.Unspecified,
                fontWeight = if (highlightLabel) FontWeight.Bold else null,
                style = MaterialTheme.typography.labelLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        },
        badge = tabBadge(tab),
    )
}

@Composable
private fun tabBadge(tab: TopLevelRoute): (@Composable () -> Unit)? {
    val context = LocalContext.current
    val count by produceState(initialValue = 0, tab) {
        val graph = context.appGraph
        when (tab) {
            is TopLevelRoute.Updates -> {
                combine(
                    graph.libraryPreferences.newShowUpdatesCount.changes(),
                    graph.libraryPreferences.newUpdatesCount.changes(),
                ) { show, count ->
                    if (show) count else 0
                }
                    .collectLatest { value = it }
            }

            is TopLevelRoute.Browse -> {
                graph.sourcePreferences.extensionUpdatesCount.changes()
                    .collectLatest { value = it }
            }

            else -> value = 0
        }
    }
    if (count <= 0) return null
    return {
        Badge {
            val desc = when (tab) {
                is TopLevelRoute.Updates -> pluralStringResource(
                    MR.plurals.notification_chapters_generic,
                    count = count,
                    count,
                )

                is TopLevelRoute.Browse -> pluralStringResource(
                    MR.plurals.update_check_notification_ext_updates,
                    count = count,
                    count,
                )

                else -> null
            }
            Text(
                text = count.toString(),
                modifier = Modifier.semantics {
                    if (desc != null) contentDescription = desc
                },
            )
        }
    }
}

sealed interface TabEvent {
    data class Library(val mangaIdToOpen: Long? = null, val query: String? = null) : TabEvent
    data object Updates : TabEvent
    data object History : TabEvent
    data class Browse(val toExtensions: Boolean = false) : TabEvent
    data class More(val toDownloads: Boolean) : TabEvent
}

@Suppress("ConstPropertyName")
private const val TabFadeDuration = 200

private val FloatingTabTopPadding = 4.dp
private val FloatingTabIconHeight = 32.dp

data class ShowBottomNavEvent(val visible: Boolean)

data class TabOptions(
    val title: String,
    val icon: Painter,
)

private val spec = materialFadeThroughIn(
    initialScale = 1f,
    durationMillis = TabFadeDuration,
) togetherWith materialFadeThroughOut(durationMillis = TabFadeDuration)

private val TABS: List<TopLevelRoute> = listOf(
    TopLevelRoute.Library,
    TopLevelRoute.Updates,
    TopLevelRoute.History,
    TopLevelRoute.Browse,
    TopLevelRoute.More,
)
