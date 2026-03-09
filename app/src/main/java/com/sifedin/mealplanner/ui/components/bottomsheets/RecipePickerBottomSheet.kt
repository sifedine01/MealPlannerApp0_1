package com.sifedin.mealplanner.ui.components.bottomsheets

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sifedin.mealplanner.data.entity.Recipe
import com.sifedin.mealplanner.ui.screens.recipes.RecipeListCard

@Composable
fun RecipePickerBottomSheet(onSelect: () -> Unit) {
    Column(
        modifier = Modifier.padding(20.dp)
    ) {
        Text(
            "Select Recipe",
            style = MaterialTheme.typography.titleMedium
        )
        LazyColumn {
            items(10) {
                RecipeListCard(
                    recipe = Recipe(
                        name = "Sample Recipe",
                        category = "Lunch",
                        cookingTime = 30,
                        servings = 2,
                        ingredients = "",
                        instructions = "",
                        difficulty = "Easy"
                    ),
                    onClick = { onSelect() }
                )
            }
        }
    }
}
