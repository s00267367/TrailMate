package com.example.trailmate

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.vector.ImageVector


/**
 * enum values that represent the screens in the app
 */
enum class TrailMateScreen(@StringRes val title: Int) {
    Dashboard(title = R.string.dashboard),
    ActiveHike(title = R.string.active_hike),
    Camera(title = R.string.camera),
    Explorer(title = R.string.explorer),
    Journal(title = R.string.journal),
    TrailDetails(title = R.string.trail_details),
    TrailForm(title = R.string.trail_form)
}

enum class TrailMateNavigationType {
    BOTTOM_NAVIGATION,
    NAVIGATION_RAIL,
    PERMANENT_NAVIGATION_DRAWER
}

data class NavigationItemContent(
    val screen: TrailMateScreen,
    val icon: ImageVector,
    val text: String
)