package com.sifedin.mealplanner.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.sifedin.mealplanner.ui.components.*

@Composable
fun HomeScreen(navController: NavController) {
    Scaffold(
        bottomBar = {
            AppBottomBar(navController)
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            item { GreetingHeader() }
            item { Spacer(modifier = Modifier.height(16.dp)) }
            item { QuickActionsGrid(navController) }
            item { Spacer(modifier = Modifier.height(20.dp)) }
            item { TodayDinnerCard(navController) }
            item { Spacer(modifier = Modifier.height(20.dp)) }
            item { WeeklyPlanSection() }
            item { Spacer(modifier = Modifier.height(20.dp)) }
            item { RecommendedRecipesSection(navController) }
        }
    }
}

@Composable
fun QuickActionsGrid(navController: NavController) {
    Column {
        Row {
            QuickActionCard("Recipes") {
                navController.navigate("recipes")
            }
            QuickActionCard("Meal Planner") {
                navController.navigate("planner")
            }
        }
        Row {
            QuickActionCard("Shopping List") {
                navController.navigate("shopping")
            }
            QuickActionCard("Scan Ingredient") {
                navController.navigate("scanner")
            }
        }
    }
}

@Composable
fun WeeklyPlanSection() {
    Column {
        Text(
            text = "Weekly Plan",
            style = MaterialTheme.typography.titleMedium
        )
        Row {
            WeekDayCard("Mon")
            WeekDayCard("Tue")
            WeekDayCard("Wed")
        }
    }
}

@Composable
fun RecommendedRecipesSection(navController: NavController) {
    Column {
        Text(
            text = "Recommended for you",
            style = MaterialTheme.typography.titleMedium
        )
        LazyRow {
            items(5) {
                RecipeSmallCard {
                    navController.navigate("recipeDetails")
                }
            }
        }
    }
}
