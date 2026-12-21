package com.example.gongreen.ui.navigation

import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.gongreen.R

@Composable
fun GonGreenBottomBar(navController: NavController) {
    val current = navController.currentBackStackEntryAsState().value?.destination
    val items = listOf(
        Triple(Route.Home, "Home", R.drawable.ic_home),
        Triple(Route.Inventory, "Inventory", R.drawable.ic_inventory),
        Triple(Route.Recipes, "Recipes", R.drawable.ic_recipes),
        Triple(Route.Statistics, "Statistics", R.drawable.ic_statistics),
        Triple(Route.Profile, "Profile", R.drawable.ic_profile),
    )

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        items.forEach { (route, label, iconRes) ->
            NavigationBarItem(
                selected = current?.hasRoute(route::class) == true,
                onClick = {
                    navController.navigate(route) {
                        popUpTo(Route.Home)
                        launchSingleTop = true
                    }
                },
                icon = {
                    Icon(
                        painter = painterResource(id = iconRes),
                        contentDescription = "Home"
                    )
                },
                label = { Text(label) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurface,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurface,
                    indicatorColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    }
}