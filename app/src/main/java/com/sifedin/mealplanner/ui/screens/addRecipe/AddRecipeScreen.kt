package com.sifedin.mealplanner.ui.screens.addrecipe

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.sifedin.mealplanner.data.entity.Recipe
import com.sifedin.mealplanner.ui.components.AppBottomBar
import com.sifedin.mealplanner.viewmodel.RecipeViewModel
import androidx.compose.ui.platform.LocalContext

@Composable
fun AddRecipeScreen(navController: NavController) {
    val context = LocalContext.current
    val viewModel: RecipeViewModel = viewModel(
        factory = androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner.current?.let {
            androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.getInstance(
                context.applicationContext as android.app.Application
            )
        }!!
    )
    var name by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Breakfast") }
    var cookingTime by remember { mutableStateOf("") }
    var servings by remember { mutableStateOf("") }
    var ingredients by remember { mutableStateOf("") }
    var instructions by remember { mutableStateOf("") }
    var difficulty by remember { mutableStateOf("Easy") }

    Scaffold(
        bottomBar = { AppBottomBar(navController) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            item { AddRecipeHeader(navController) }
            item { Spacer(Modifier.height(12.dp)) }
            item { ImageUploadCard() }
            item { Spacer(Modifier.height(16.dp)) }
            item { RecipeNameField(name) { name = it } }
            item { CategoryDropdown(category) { category = it } }
            item { CookingInfoRow(cookingTime, { cookingTime = it }, servings, { servings = it }) }
            item { IngredientsSection(ingredients) { ingredients = it } }
            item { InstructionsField(instructions) { instructions = it } }
            item { DifficultySelector(difficulty) { difficulty = it } }
            item {
                SaveRecipeButton {
                    viewModel.addRecipe(
                        Recipe(
                            name = name,
                            category = category,
                            cookingTime = cookingTime.toIntOrNull() ?: 0,
                            servings = servings.toIntOrNull() ?: 1,
                            ingredients = ingredients,
                            instructions = instructions,
                            difficulty = difficulty
                        )
                    )
                    navController.popBackStack()
                }
            }
        }
    }
}

@Composable
fun AddRecipeHeader(navController: NavController) {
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
            "Add Recipe",
            style = MaterialTheme.typography.titleLarge
        )
        Icon(Icons.Default.Check, "")
    }
}

@Composable
fun ImageUploadCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp),
        border = BorderStroke(1.dp, Color(0xFFFF8C42))
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()
        ) {
            Icon(Icons.Default.AddCircle, "") // TODO: Replace with CameraAlt icon
            Text("Add recipe photo")
            Text(
                "Up to 5MB, PNG or JPG",
                color = Color.Gray
            )
        }
    }
}

@Composable
fun RecipeNameField(value: String, onValueChange: (String) -> Unit) {
    Column {
        Text("Recipe Name")
        TextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text("Enter recipe name") },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun CategoryDropdown(value: String, onValueChange: (String) -> Unit) {
    Column {
        Text("Category")
        TextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {
                Icon(Icons.Default.ArrowDropDown, "")
            }
        )
    }
}

@Composable
fun CookingInfoRow(time: String, onTimeChange: (String) -> Unit, servings: String, onServingsChange: (String) -> Unit) {
    Row {
        Column(Modifier.weight(1f)) {
            Text("Cooking Time")
            TextField(
                value = time,
                onValueChange = onTimeChange,
                placeholder = { Text("Minutes") }
            )
        }
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text("Servings")
            TextField(
                value = servings,
                onValueChange = onServingsChange,
                placeholder = { Text("Number") }
            )
        }
    }
}

@Composable
fun IngredientsSection(value: String, onValueChange: (String) -> Unit) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Ingredients")
            Text("3 Added", color = Color(0xFFFF8C42))
        }
        TextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text("Enter ingredients") },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun InstructionsField(value: String, onValueChange: (String) -> Unit) {
    Column {
        Text("Instructions")
        TextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text("Write cooking steps...") },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
        )
    }
}

@Composable
fun DifficultySelector(selected: String, onSelect: (String) -> Unit) {
    Column {
        Text("Difficulty")
        Row {
            DifficultyButton("Easy", selected == "Easy") { onSelect("Easy") }
            DifficultyButton("Medium", selected == "Medium") { onSelect("Medium") }
            DifficultyButton("Hard", selected == "Hard") { onSelect("Hard") }
        }
    }
}

@Composable
fun DifficultyButton(text: String, isSelected: Boolean = false, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .padding(6.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) Color(0xFFFF8C42) else MaterialTheme.colorScheme.surface
        )
    ) {
        Text(
            text,
            modifier = Modifier.padding(10.dp)
        )
    }
}

@Composable
fun SaveRecipeButton(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 20.dp)
    ) {
        Text("Save Recipe")
    }
}
