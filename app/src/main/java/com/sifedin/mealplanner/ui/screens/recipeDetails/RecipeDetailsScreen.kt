package com.sifedin.mealplanner.ui.screens.recipedetails

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.sifedin.mealplanner.ui.components.*

@Composable
fun RecipeDetailsScreen(navController: NavController) {
    Scaffold(
        bottomBar = { AppBottomBar(navController) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding)
        ) {
            item { RecipeDetailsHeader(navController) }
            item { RecipeImageSection() }
            item { RecipeTitleSection() }
            item { NutritionRow() }
            item { IngredientsSection() }
            item { InstructionsSection() }
            item { AddPlannerButton(navController) }
        }
    }
}

@Composable
fun RecipeDetailsHeader(navController: NavController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Icon(
            Icons.Default.ArrowBack,
            "",
            modifier = Modifier.clickable { navController.popBackStack() }
        )
        Text("Recipe")
        Row {
            Icon(Icons.Default.FavoriteBorder, "")
            Spacer(Modifier.width(10.dp))
            Icon(Icons.Default.Share, "")
        }
    }
}

@Composable
fun RecipeImageSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .background(Color.LightGray)
    )
}

@Composable
fun RecipeTitleSection() {
    Column(Modifier.padding(16.dp)) {
        Text(
            "Chicken Pasta",
            style = MaterialTheme.typography.headlineSmall
        )
        Text(
            "25 mins  •  Easy  •  2 servings",
            color = Color.Gray
        )
    }
}

@Composable
fun NutritionRow() {
    Row(
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        NutritionCard("Calories", "450")
        NutritionCard("Protein", "32g")
        NutritionCard("Carbs", "48g")
    }
}

@Composable
fun RowScope.NutritionCard(title: String, value: String) {
    Card(
        modifier = Modifier.weight(1f).padding(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(title)
            Text(
                value,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun IngredientsSection() {
    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text(
            "Ingredients",
            style = MaterialTheme.typography.titleMedium
        )
        IngredientItem("200g Pasta")
        IngredientItem("1 Chicken Breast")
        IngredientItem("2 Tomatoes")
        IngredientItem("Olive Oil")
    }
}

@Composable
fun InstructionsSection() {
    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text(
            "Instructions",
            style = MaterialTheme.typography.titleMedium
        )
        InstructionStep(1, "Boil water and cook pasta")
        InstructionStep(2, "Cook chicken with olive oil")
        InstructionStep(3, "Mix pasta with chicken")
    }
}

@Composable
fun AddPlannerButton(navController: NavController) {
    Button(
        onClick = { navController.navigate("planner") },
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text("Add to Meal Planner")
    }
}
