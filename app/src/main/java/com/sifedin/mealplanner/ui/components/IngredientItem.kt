package com.sifedin.mealplanner.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun IngredientItem(text: String) {
    Row(
        modifier = Modifier.padding(vertical = 6.dp)
    ) {
        Checkbox(
            checked = false,
            onCheckedChange = {}
        )
        Text(text)
    }
}
