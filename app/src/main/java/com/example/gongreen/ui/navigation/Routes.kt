package com.example.gongreen.ui.navigation

import kotlinx.serialization.Serializable

sealed interface Route {
    @Serializable data object Login : Route
    @Serializable data object Home : Route
    @Serializable data object Inventory : Route
    @Serializable data object Recipes : Route
    @Serializable data object Statistics : Route
    @Serializable data object Profile : Route
}