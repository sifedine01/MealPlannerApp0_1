package com.sifedin.mealplanner.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun GreetingHeader() {
    Column {
        Text(
            text = "Good Evening",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "What are you cooking today?",
            color = Color.Gray
        )
    }
}
