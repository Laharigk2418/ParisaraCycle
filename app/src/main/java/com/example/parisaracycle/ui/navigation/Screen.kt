package com.example.parisaracycle.ui.navigation

sealed class Screen(val route: String, val title: String) {
    object Map : Screen("map", "Map")
    object Stats : Screen("stats", "Eco-Stats")
    object Buddy : Screen("buddy", "Buddy")
    object PitStops : Screen("pitstops", "Pit-Stops")
}
