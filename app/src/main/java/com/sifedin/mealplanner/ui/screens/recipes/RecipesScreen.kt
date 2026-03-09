package com.sifedin.mealplanner.ui.screens.recipes

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.sifedin.mealplanner.ui.components.*
import com.sifedin.mealplanner.viewmodel.RecipeViewModel

@Composable
fun RecipesScreen(navController: NavController) {
    val context = LocalContext.current
    val viewModel: RecipeViewModel = viewModel(
        factory = androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.getInstance(
            context.applicationContext as android.app.Application
        )
    )
    val recipes by viewModel.recipes.collectAsState()

    Scaffold(
        bottomBar = { AppBottomBar(navController) },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("addRecipe") }
            ) {
                Icon(Icons.Default.Add, "")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            RecipesHeader(navController)
            Spacer(modifier = Modifier.height(12.dp))
            RecipeSearchBar()
            Spacer(modifier = Modifier.height(10.dp))
            CategoryRow()
            Spacer(modifier = Modifier.height(10.dp))
            LazyColumn {
                items(recipes) { recipe ->
                    RecipeListCard(
                        recipe = recipe,
                        onClick = { navController.navigate("recipeDetails") }
                    )
                }
            }
        }
    }
}

@Composable
fun RecipesHeader(navController: NavController) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Icon(
            Icons.Default.ArrowBack,
            "",
            modifier = Modifier.clickable { navController.popBackStack() }
        )
        Text(
            "Recipes",
            style = MaterialTheme.typography.titleLarge
        )
        Row {
            Icon(Icons.Default.Search, "")
            Spacer(Modifier.width(10.dp))
            Icon(Icons.Default.Settings, "") // TODO: Replace with Tune icon
        }
    }
}

@Composable
fun RecipeSearchBar() {
    TextField(
        value = "",
        onValueChange = {},
        placeholder = { Text("Search recipes...") },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp)
    )
}

@Composable
fun CategoryRow() {
    val categories = listOf(
        "All", "Breakfast", "Lunch", "Dinner"
    )
    LazyRow {
        items(categories) { cat ->
            CategoryChip(cat)
        }
    }
}

@Composable
fun RecipeListCard(recipe: com.sifedin.mealplanner.data.entity.Recipe, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(70.dp)
                    .background(Color.LightGray)
            )
            Spacer(Modifier.width(12.dp))
            Column {
                Text(
                    recipe.name,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "⭐ 4.8  •  ${recipe.cookingTime} min",
                    color = Color.Gray
                )
                Text(
                    recipe.category,
                    color = Color(0xFFFF6B00)
                )
            }
        }
    }
}
