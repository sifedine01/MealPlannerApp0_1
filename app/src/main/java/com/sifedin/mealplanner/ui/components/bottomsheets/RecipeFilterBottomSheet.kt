package com.sifedin.mealplanner.ui.components.bottomsheets

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sifedin.mealplanner.ui.components.CategoryChip
import com.sifedin.mealplanner.ui.screens.addrecipe.DifficultyButton

@Composable
fun RecipeFilterBottomSheet(onApply: () -> Unit) {
    Column(
        modifier = Modifier.padding(20.dp)
    ) {
        Text("Filters")
        Text("Category")
        LazyRow {
            items(listOf("Breakfast", "Lunch", "Dinner")) {
                CategoryChip(it)
            }
        }
        Spacer(Modifier.height(10.dp))
        Text("Difficulty")
        LazyRow {
            items(listOf("Easy", "Medium", "Hard")) {
                DifficultyButton(it, false) {}
            }
        }
        Spacer(Modifier.height(20.dp))
        Button(
            onClick = onApply,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Apply Filters")
        }
    }
}
