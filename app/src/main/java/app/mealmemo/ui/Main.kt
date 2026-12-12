package app.mealmemo.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import app.mealmemo.ui.navigation.Destination
import app.mealmemo.ui.navigation.TopLevelDestination
import app.mealmemo.ui.screens.diary.DiaryScreen
import app.mealmemo.ui.screens.ideas.IdeasScreen
import app.mealmemo.ui.screens.overview.OverviewScreen
import app.mealmemo.ui.screens.review.ReviewScreen
import app.mealmemo.ui.screens.settings.SettingsScreen
import app.mealmemo.ui.screens.today.TodayScreen

@Composable
internal fun Main() {
    val navController = rememberNavController()
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = currentBackStackEntry?.destination
    val showBottomBar = TopLevelDestination.entries.any { currentDestination.isOnTab(it) }

    Scaffold(
        bottomBar = {
            // In Review Tab we want the bottom navigation to be hidden.
            if (showBottomBar) {
                MealMemoBottomBar(
                    currentDestination = currentDestination,
                    onTabClick = { tab -> navController.navigateToTab(tab) },
                )
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Destination.Today,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable<Destination.Today> {
                TodayScreen(
                    onAddEntryClick = { navController.navigate(Destination.Review()) },
                )
            }
            composable<Destination.Diary> {
                DiaryScreen(
                    onEntryClick = { entryId -> navController.navigate(Destination.Review(entryId)) },
                )
            }
            composable<Destination.Overview> {
                OverviewScreen()
            }
            composable<Destination.Ideas> {
                IdeasScreen()
            }
            composable<Destination.Settings> {
                SettingsScreen()
            }
            composable<Destination.Review> { backStackEntry ->
                val route = backStackEntry.toRoute<Destination.Review>()
                ReviewScreen(entryId = route.entryId)
            }
        }
    }
}

@Composable
private fun MealMemoBottomBar(
    currentDestination: NavDestination?,
    onTabClick: (TopLevelDestination) -> Unit,
) {
    NavigationBar {
        TopLevelDestination.entries.forEach { tab ->
            NavigationBarItem(
                selected = currentDestination.isOnTab(tab),
                onClick = { onTabClick(tab) },
                icon = {
                    Icon(painter = painterResource(tab.icon), contentDescription = null)
                },
                label = { Text(text = stringResource(tab.label)) },
            )
        }
    }
}

/** True if this destination is the tab's screen. */
private fun NavDestination?.isOnTab(tab: TopLevelDestination): Boolean =
    this?.hierarchy?.any { it.hasRoute(tab.route::class) } == true

/**
 * Opens a tab without growing the back stack:
 * Back from any tab returns to Today, and tapping the current tab does not add a copy of it.
 */
private fun NavHostController.navigateToTab(tab: TopLevelDestination) {
    navigate(tab.route) {
        popUpTo(graph.findStartDestination().id)
        launchSingleTop = true
    }
}
