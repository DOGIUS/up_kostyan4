package com.example.dotaheroes.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.dotaheroes.ui.screens.*

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screens.SplashScreen.route
    ) {
        composable(route = Screens.SplashScreen.route) {
            SplashScreen(navController = navController)
        }
        composable(route = Screens.MainScreen.route) {
            MainScreen(navController = navController)
        }
        composable(route = Screens.AttributesScreen.route) {
            AttributesScreen(navController = navController)
        }
        composable(route = Screens.RolesScreen.route) {
            RolesScreen(navController = navController)
        }
        composable(route = Screens.AllHeroesScreen.route) {
            AllHeroesScreen(navController = navController)
        }
        composable(route = Screens.AboutScreen.route) {
            AboutScreen(navController = navController)
        }

        composable(route = "hero_list/{attribute}") { backStackEntry ->
            val attribute = backStackEntry.arguments?.getString("attribute") ?: ""
            HeroListByAttributeScreen(
                navController = navController,
                attribute = attribute
            )
        }

        composable(route = "hero_detail/{heroId}") { backStackEntry ->
            val heroId = backStackEntry.arguments?.getString("heroId")?.toIntOrNull() ?: -1
            HeroDetailScreen(
                navController = navController,
                heroId = heroId
            )
        }

        composable(route = "hero_list/role/{role}") { backStackEntry ->
            val role = backStackEntry.arguments?.getString("role") ?: ""
            HeroListByRoleScreen(
                navController = navController,
                role = role
            )
        }
    }
}

sealed class Screens(val route: String) {
    object SplashScreen : Screens("splash_screen")
    object MainScreen : Screens("main_screen")
    object AttributesScreen : Screens("attributes_screen")
    object RolesScreen : Screens("roles_screen")
    object AllHeroesScreen : Screens("all_heroes_screen")
    object AboutScreen : Screens("about_screen")
}