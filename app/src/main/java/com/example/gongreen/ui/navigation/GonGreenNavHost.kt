package com.example.gongreen.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.gongreen.ui.feature.ai_agent.RecipesScreen
import com.example.gongreen.ui.feature.auth.LoginScreen
import com.example.gongreen.ui.feature.home.HomeScreen
import com.example.gongreen.ui.feature.inventory.InventoryScreen
import com.example.gongreen.ui.feature.profile.ProfileScreen
import com.example.gongreen.ui.feature.statistics.StatisticsScreen

@Composable
fun GonGreenNavHost(
    navController: NavHostController,
    startDestination: Route = Route.Home
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable<Route.Login> { LoginScreen() }
        composable<Route.Home> { HomeScreen() }
        composable<Route.Inventory> { InventoryScreen() }
        composable<Route.Recipes> { RecipesScreen() }
        composable<Route.Statistics> { StatisticsScreen() }
        composable<Route.Profile> { ProfileScreen() }
    }
}