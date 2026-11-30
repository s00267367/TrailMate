package com.example.trailmate.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Hiking
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.trailmate.NavigationItemContent
import com.example.trailmate.R
import com.example.trailmate.TrailMateNavigationType
import com.example.trailmate.TrailMateScreen

@Composable
fun TrailMateApp(
    windowSize: WindowWidthSizeClass,
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
){
    val navigationType = when (windowSize) {
        WindowWidthSizeClass.Compact -> TrailMateNavigationType.BOTTOM_NAVIGATION
        WindowWidthSizeClass.Medium -> TrailMateNavigationType.NAVIGATION_RAIL
        WindowWidthSizeClass.Expanded -> TrailMateNavigationType.PERMANENT_NAVIGATION_DRAWER
        else -> TrailMateNavigationType.BOTTOM_NAVIGATION
    }

    val navigationItemContentList = listOf(
        NavigationItemContent(
            screen = TrailMateScreen.Explorer,
            icon = Icons.Default.Explore,
            text = stringResource(R.string.explorer)
        ),
        NavigationItemContent(
            screen = TrailMateScreen.ActiveHike,
            icon = Icons.Default.Hiking,
            text = stringResource(R.string.active_hike)
        ),
        NavigationItemContent(
            screen = TrailMateScreen.Journal,
            icon = Icons.Default.Book,
            text = stringResource(R.string.journal)
        )
    )

    // Get current back stack entry
    val backStackEntry by navController.currentBackStackEntryAsState()
    // Get the name of the current screen
    val currentScreen = TrailMateScreen.valueOf(
        backStackEntry?.destination?.route ?: TrailMateScreen.Dashboard.name
    )
}