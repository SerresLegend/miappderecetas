package com.example.miappderecetas.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.miappderecetas.ui.screens.add_recipe.AddRecipeScreen
import com.example.miappderecetas.ui.screens.home.HomeScreen
import com.example.miappderecetas.ui.screens.recipe_detail.RecipeDetailScreen
import com.example.miappderecetas.ui.screens.recipe_list.RecipeListScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {

        composable("home") {
            HomeScreen(navController = navController)
        }


        composable(
            route = "recipe_list/{ingredients}",
            arguments = listOf(navArgument("ingredients") { type = NavType.StringType })
        ) {
            RecipeListScreen(navController = navController)
        }


        composable(
            route = "recipe_detail/{recipeName}",
            arguments = listOf(navArgument("recipeName") { type = NavType.StringType })
        ) {
            RecipeDetailScreen(navController = navController)
        }


        composable("add_recipe") {
            AddRecipeScreen(navController = navController)
        }
    }
}