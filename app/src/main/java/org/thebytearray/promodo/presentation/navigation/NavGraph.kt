package org.thebytearray.promodo.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import org.thebytearray.promodo.presentation.settings.SettingsScreen
import org.thebytearray.promodo.presentation.timer.TimerScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Timer.route
    ) {
        composable(Screen.Timer.route) {
            TimerScreen()
        }
        composable(Screen.Settings.route) {
            SettingsScreen()
        }
    }
}

