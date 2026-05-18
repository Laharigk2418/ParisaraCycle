package com.example.parisaracycle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.People
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.parisaracycle.data.EcoStatsRepository
import com.example.parisaracycle.ui.navigation.Screen
import com.example.parisaracycle.ui.screens.BuddyScreen
import com.example.parisaracycle.ui.screens.EcoStatsScreen
import com.example.parisaracycle.ui.screens.MapScreen
import com.example.parisaracycle.ui.screens.PitStopScreen
import com.example.parisaracycle.ui.theme.ParisaraCycleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val repository = EcoStatsRepository(applicationContext)
        enableEdgeToEdge()
        setContent {
            ParisaraCycleTheme {
                MainApp(repository)
            }
        }
    }
}

@Composable
fun MainApp(repository: EcoStatsRepository) {
    val navController = rememberNavController()
    val screens = listOf(
        Screen.Stats, // Moved Stats to first position to avoid immediate Map load
        Screen.Map,
        Screen.Buddy,
        Screen.PitStops
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                screens.forEach { screen ->
                    NavigationBarItem(
                        icon = {
                            val icon = when (screen) {
                                Screen.Map -> Icons.Default.Map
                                Screen.Stats -> Icons.Default.BarChart
                                Screen.Buddy -> Icons.Default.People
                                Screen.PitStops -> Icons.Default.Build
                                else -> Icons.Default.Map
                            }
                            Icon(icon, contentDescription = null)
                        },
                        label = { Text(screen.title) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Stats.route, // Start on Stats screen
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Stats.route) { EcoStatsScreen(repository) }
            composable(Screen.Map.route) { MapScreen() }
            composable(Screen.Buddy.route) { BuddyScreen() }
            composable(Screen.PitStops.route) { PitStopScreen() }
        }
    }
}
