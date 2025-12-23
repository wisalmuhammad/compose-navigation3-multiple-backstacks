package com.wisal.android.compose.nav3.app

import android.util.Log
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.wisal.android.compose.nav3.app.navigation.Navigator
import com.wisal.android.compose.nav3.app.navigation.rememberNavigationState
import com.wisal.android.compose.nav3.app.navigation.toEntries
import com.wisal.android.compose.nav3.app.screens.featureAbout
import com.wisal.android.compose.nav3.app.screens.featureFavorites
import com.wisal.android.compose.nav3.app.screens.featureHome
import com.wisal.android.compose.nav3.app.screens.featureProfile
import com.wisal.android.compose.nav3.app.screens.featureSettings
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable

private const val TAG = "App"
/**
 * A sealed interface representing all possible navigation destinations (keys) in the app.
 * Using a sealed interface with serializable objects allows for type-safe navigation.
 */
@Serializable
sealed interface AppKey : NavKey {

    // Represents the Home screen
    @Serializable
    object Home : AppKey

    // Represents a secondary screen within the Home feature
    @Serializable
    object Home1 : AppKey

    // Represents the Favorites screen
    @Serializable
    object Favorites : AppKey

    // Represents the Profile screen
    @Serializable
    object Profile : AppKey

    // Drawer destinations
    // Represents the Settings screen, accessible from the navigation drawer
    @Serializable
    object Settings : AppKey

    // Represents a secondary screen within the Settings feature
    @Serializable
    object Setting1: AppKey

    // Represents the About screen, accessible from the navigation drawer
    @Serializable
    object About : AppKey

}

// --- Small helpers for Bottom/Drawer items ---

/**
 * Data class to hold the label and icon for a navigation item.
 */
data class NavItem(val label: String, val icon: ImageVector)

/**
 * A map that associates top-level drawer navigation keys with their corresponding label and icon.
 */
private val drawerTopLevelNavItems = mapOf<AppKey, NavItem>(
    AppKey.Settings to NavItem("Settings", Icons.Default.Settings),
    AppKey.About to NavItem("About", Icons.Default.Info),
)

/**
 * A map that associates top-level bottom bar navigation keys with their corresponding label and icon.
 */
private val bottomTopLevelNavItems = mapOf<AppKey, NavItem>(
    AppKey.Home to NavItem("Home", Icons.Default.Home),
    AppKey.Favorites to NavItem("Favorites", Icons.Default.Favorite),
    AppKey.Profile to NavItem("Profile", Icons.Default.Person),
)

/**
 * A combined set of all top-level navigation keys from both the bottom bar and the drawer.
 */
private val topLevelNavKeys = bottomTopLevelNavItems.keys + drawerTopLevelNavItems.keys


/**
 * Extension function to check if a NavKey corresponds to a top-level destination shown in the bottom navigation bar.
 */
fun NavKey.isBottomLevelDestination() =   when(this) {
    AppKey.Home, AppKey.Favorites, AppKey.Profile -> true
    else -> false
}

/**
 * The main Composable function for the application, setting up the entire UI structure.
 * It includes the navigation drawer, scaffold, top app bar, bottom navigation bar, and the main content area.
 * @OptIn for ExperimentalMaterial3Api is used because some Material 3 components are still in an experimental phase.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview(showSystemUi = true)
fun MyApp() {

    // State holder for navigation, initialized with the starting route and all top-level routes.
    val navigationState = rememberNavigationState(
        startRoute = AppKey.Home,
        topLevelRoutes = topLevelNavKeys
    )
    // A stable navigator instance to perform navigation actions.
    val navigator = remember { Navigator(navigationState) }

    // Determines if the current top-level route is a bottom bar destination.
    val isBottomLevel = navigationState.topLevelRoute.isBottomLevelDestination()
    // State for the navigation drawer (e.g., open or closed).
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    // Coroutine scope for launching asynchronous operations, like opening/closing the drawer.
    val coroutineScope = rememberCoroutineScope()

    // Provides the actual Composable content for each navigation key.
    val entryProvider = entryProvider {
        featureHome { navigator.navigate(AppKey.Home1) }
        featureFavorites()
        featureProfile()
        featureSettings { navigator.navigate(AppKey.Setting1) }
        featureAbout()
    }

    // The root layout that provides the modal navigation drawer behavior.
    ModalNavigationDrawer(
        drawerState = drawerState,
        // Gestures to open/close the drawer are only enabled for top-level screens.
        gesturesEnabled = isBottomLevel,
        drawerContent = {
            // The sheet that appears when the drawer is opened.
            ModalDrawerSheet(
                modifier = Modifier.fillMaxWidth(0.8f) // Drawer occupies 80% of the screen width
            ) {
                // A simple header for the drawer.
                Box(
                    modifier = Modifier.fillMaxWidth()
                        .height(140.dp)
                        .background(color = Color.Blue),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Header content")
                }
                HorizontalDivider(thickness = 0.5.dp)
                // Iterates through the drawer navigation items to create the list.
                drawerTopLevelNavItems.forEach { (key, value) ->
                    NavigationDrawerItem(
                        label = { Text(value.label) },
                        icon = { Icon(value.icon, contentDescription = null) },
                        selected = navigationState.topLevelRoute == key, // Highlights the current screen's item
                        onClick = {
                            coroutineScope.launch {
                                drawerState.close() // Close the drawer
                                navigator.navigate(key) // Navigate to the selected screen
                            }
                        }
                    )
                    HorizontalDivider(thickness = 0.5.dp)
                }
            }
        }
    ) {
        // Scaffold provides a standard layout structure (top bar, bottom bar, content area).
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("TopAppBar") },
                    navigationIcon = {
                        // Show hamburger menu icon for top-level screens, back arrow otherwise.
                        if(isBottomLevel) {
                            IconButton(onClick = {
                                coroutineScope.launch {
                                    drawerState.open() // Open the drawer
                                }
                            }) {
                                Icon(Icons.Default.Menu, contentDescription = "Open navigation drawer")
                            }
                        } else {
                            IconButton(onClick = {
                                navigator.goBack() // Navigate back
                            }) {
                                Icon(Icons.Default.ArrowBack, contentDescription = "Navigate back")
                            }
                        }
                    }
                )
            },
            bottomBar = {
                // The bottom navigation bar is only shown for top-level bottom bar destinations.
                if(isBottomLevel){
                    NavigationBar {
                        // Iterates through the bottom navigation items.
                        bottomTopLevelNavItems.forEach { (key,value) ->
                            NavigationBarItem(
                                selected = navigationState.topLevelRoute == key, // Highlights the current screen's item
                                icon = { Icon(value.icon, contentDescription = value.label) },
                                onClick = {
                                    navigator.navigate(key) // Navigate to the selected screen
                                },
                            )
                        }
                    }
                }
            }
        ) { paddingValues ->
            // NavDisplay is the container that displays the Composable for the current navigation entry.
            NavDisplay(
                onBack = { navigator.goBack() }, // Handles back presses
                entries = navigationState.toEntries(entryProvider), // The list of navigation entries to display
                modifier = Modifier.padding(paddingValues), // Applies padding from the Scaffold
                // Defines the transition animation when navigating to a new screen.
                transitionSpec = {
                    // Slide in from right when navigating forward
                    slideInHorizontally(initialOffsetX = { it }) togetherWith
                            slideOutHorizontally(targetOffsetX = { -it })
                },
                // Defines the transition animation when popping the back stack (navigating back).
                popTransitionSpec = {
                    // Slide in from left when navigating back
                    slideInHorizontally(initialOffsetX = { -it }) togetherWith
                            slideOutHorizontally(targetOffsetX = { it })
                },
                // Defines the transition for predictive back gestures.
                predictivePopTransitionSpec = {
                    // Slide in from left when navigating back
                    slideInHorizontally(initialOffsetX = { -it }) togetherWith
                            slideOutHorizontally(targetOffsetX = { it })
                },
            )
        }
    }
}



