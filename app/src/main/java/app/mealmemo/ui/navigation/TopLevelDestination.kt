package app.mealmemo.ui.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import app.mealmemo.R

/**
 * The tabs shown in the bottom navigation bar, in display order.
 *
 * Only top-level screens belong here; screens opened on top of a tab
 * ([Destination.Review]) is not part of the bar.
 */
internal enum class TopLevelDestination(
    val route: Destination,
    @param:StringRes val label: Int,
    @param:DrawableRes val icon: Int,
) {
    TODAY(Destination.Today, R.string.today_title, R.drawable.ic_nav_today),
    DIARY(Destination.Diary, R.string.diary_title, R.drawable.ic_nav_diary),
    OVERVIEW(Destination.Overview, R.string.overview_title, R.drawable.ic_nav_overview),
    IDEAS(Destination.Ideas, R.string.ideas_title, R.drawable.ic_nav_ideas),
    SETTINGS(Destination.Settings, R.string.settings_title, R.drawable.ic_nav_settings),
}
