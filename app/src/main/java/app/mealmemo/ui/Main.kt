package app.mealmemo.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import app.mealmemo.ui.navigation.Destination
import app.mealmemo.ui.screens.diary.DiaryScreen
import app.mealmemo.ui.screens.ideas.IdeasScreen
import app.mealmemo.ui.screens.overview.OverviewScreen
import app.mealmemo.ui.screens.review.ReviewScreen
import app.mealmemo.ui.screens.settings.SettingsScreen
import app.mealmemo.ui.screens.today.TodayScreen

@Composable
internal fun Main() {
    val navController = rememberNavController()

    Scaffold { innerPadding ->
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
