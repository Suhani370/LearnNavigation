package com.example.learnnavigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.learnnavigation.ui.theme.LearnNavigationTheme

@Composable
fun MyAppNavigation() {
    LearnNavigationTheme {
        val navController = rememberNavController()
        NavHost(navController = navController, startDestination = Route.screenA) {
            composable(Route.screenA) {
                ScreenA(navController)
            }
            composable(
                route = Route.screenB + "/{name}",
                arguments = listOf(navArgument("name") { type = NavType.StringType })
            ) { backStackEntry ->
                val name = backStackEntry.arguments?.getString("name")
                ScreenB(name ?: "No name", navController)
            }
        }
    }
}
