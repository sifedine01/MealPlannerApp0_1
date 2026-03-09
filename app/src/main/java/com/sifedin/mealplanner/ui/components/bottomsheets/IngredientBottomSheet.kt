package com.sifedin.mealplanner.ui.components.bottomsheets

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun IngredientBottomSheet(onAdd: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var qty by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(20.dp)
    ) {
        Text("Add Ingredient")
        TextField(
            value = name,
            onValueChange = { name = it },
            placeholder = { Text("Ingredient name") }
        )
        TextField(
            value = qty,
            onValueChange = { qty = it },
            placeholder = { Text("Quantity") }
        )
        Spacer(Modifier.height(10.dp))
        Button(
            onClick = onAdd,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add")
        }
    }
}
