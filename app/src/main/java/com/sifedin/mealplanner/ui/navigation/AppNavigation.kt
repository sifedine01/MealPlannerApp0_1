package com.sifedin.mealplanner.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.sifedin.mealplanner.ui.screens.home.HomeScreen
import com.sifedin.mealplanner.ui.screens.recipes.RecipesScreen
import com.sifedin.mealplanner.ui.screens.addrecipe.AddRecipeScreen
import com.sifedin.mealplanner.ui.screens.recipedetails.RecipeDetailsScreen
import com.sifedin.mealplanner.ui.screens.planner.PlannerScreen
import com.sifedin.mealplanner.ui.screens.shopping.ShoppingScreen
import com.sifedin.mealplanner.ui.screens.scanner.ScannerScreen
import com.sifedin.mealplanner.ui.screens.profile.ProfileScreen
import com.sifedin.mealplanner.ui.screens.profile.EditProfileScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") { 
            HomeScreen(navController) 
        }

        composable("recipes") { 
            RecipesScreen(navController) 
        }

        composable("addRecipe") { 
            AddRecipeScreen(navController) 
        }

        composable("recipeDetails") { 
            RecipeDetailsScreen(navController)
        }

        composable("planner") { 
            PlannerScreen(navController)
        }

        composable("shopping") { 
            ShoppingScreen(navController)
        }

        composable("scanner") { 
            ScannerScreen(navController)
        }

        composable("profile") { 
            ProfileScreen(navController)
        }

        composable("editProfile") { 
            EditProfileScreen(navController)
        }
    }
}
