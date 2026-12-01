package com.example.trailmate.ui

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Hiking
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.PermanentDrawerSheet
import androidx.compose.material3.PermanentNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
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
            screen = TrailMateScreen.Dashboard,
            icon = Icons.Default.Dashboard,
            text = stringResource(R.string.dashboard)
        ),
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

    // To check if nav should show
    // Checks list of screens on navbar
    val showNav = navigationItemContentList.any { it.screen == currentScreen }

    val onTabPressed: (TrailMateScreen) -> Unit = { destination ->
        navController.navigate(destination.name) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    // PermanentNavigationDrawer for Expanded tablets, from reply codelab
    if (navigationType == TrailMateNavigationType.PERMANENT_NAVIGATION_DRAWER && showNav) {
        PermanentNavigationDrawer(
            drawerContent = {
                PermanentDrawerSheet(modifier = Modifier.width(240.dp)) {
                    Spacer(modifier = Modifier.height(16.dp))
                    navigationItemContentList.forEach { navItem ->
                        NavigationDrawerItem(
                            selected = currentScreen == navItem.screen,
                            label = { Text(text = navItem.text) },
                            icon = { Icon(imageVector = navItem.icon, contentDescription = navItem.text) },
                            onClick = { onTabPressed(navItem.screen) },
                            modifier = Modifier.padding(horizontal = 12.dp)
                        )
                    }
                }
            }
        ) {
            TrailMateScaffold(
                currentScreen = currentScreen,
                navigationType = navigationType,
                navItems = navigationItemContentList,
                showNav = showNav,
                onTabPressed = onTabPressed,
                navController = navController
            )
        }
    } else {
        TrailMateScaffold(
            currentScreen = currentScreen,
            navigationType = navigationType,
            navItems = navigationItemContentList,
            showNav = showNav,
            onTabPressed = onTabPressed,
            navController = navController
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TrailMateScaffold(
    currentScreen: TrailMateScreen,
    navigationType: TrailMateNavigationType,
    navItems: List<NavigationItemContent>,
    showNav: Boolean,
    onTabPressed: (TrailMateScreen) -> Unit,
    navController: NavHostController
) {
    Scaffold(
        topBar = {
            // TopAppBar for back button from Cupcake lab
            CenterAlignedTopAppBar(
                title = { Text(stringResource(currentScreen.title)) },
                navigationIcon = {
                    if (!showNav && navController.previousBackStackEntry != null) {
                        IconButton(onClick = { navController.navigateUp() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = stringResource(R.string.back_button)
                            )
                        }
                    }
                }
            )
        },
        bottomBar = {
            // NavBar in small portrait screen like in reply codelab
            if (navigationType == TrailMateNavigationType.BOTTOM_NAVIGATION && showNav) {
                NavigationBar {
                    navItems.forEach { navItem ->
                        NavigationBarItem(
                            selected = currentScreen == navItem.screen,
                            onClick = { onTabPressed(navItem.screen) },
                            icon = { Icon(imageVector = navItem.icon, contentDescription = navItem.text) },
                            label = { Text(text = navItem.text) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Side NavRail in medium landscape screen from reply lab
            if (navigationType == TrailMateNavigationType.NAVIGATION_RAIL && showNav) {
                NavigationRail {
                    navItems.forEach { navItem ->
                        NavigationRailItem(
                            selected = currentScreen == navItem.screen,
                            onClick = { onTabPressed(navItem.screen) },
                            icon = { Icon(imageVector = navItem.icon, contentDescription = navItem.text) },
                            label = { Text(text = navItem.text) }
                        )
                    }
                }
            }

            // NavHost connecting all screens
            NavHost(
                navController = navController,
                startDestination = TrailMateScreen.Dashboard.name,
                modifier = Modifier.weight(1f)
            ) {
                composable(route = TrailMateScreen.Dashboard.name) {
                    Text(text = stringResource(R.string.dashboard))
                }
                composable(route = TrailMateScreen.Journal.name) {
                    Text(text = stringResource(R.string.journal))
                }
                composable(route = TrailMateScreen.ActiveHike.name) {
                    Text(text = stringResource(R.string.active_hike))
                }
                composable(route = TrailMateScreen.Explorer.name) {
                    Text(text = stringResource(R.string.explorer))
                }
                composable(route = TrailMateScreen.TrailDetails.name) {
                    Text(text = stringResource(R.string.trail_details))
                }
                composable(route = TrailMateScreen.TrailForm.name) {
                    Text(text = stringResource(R.string.trail_form))
                }
            }
        }
    }
}