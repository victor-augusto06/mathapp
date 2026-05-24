package br.com.GP1.mathapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.com.GP1.mathapp.ui.screens.CurvesScreen
import br.com.GP1.mathapp.ui.screens.HomeScreen
import br.com.GP1.mathapp.ui.screens.RootsScreen
import br.com.GP1.mathapp.ui.screens.SystemsScreen
import br.com.GP1.mathapp.ui.screens.AboutScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(navController)
        }
        composable("roots") {
            RootsScreen()
        }
        composable("systems") {
            SystemsScreen()
        }
        composable("curves") {
            CurvesScreen()
        }
        composable("about") {
            AboutScreen(navController)
        }
    }
}