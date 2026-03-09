package com.sifedin.mealplanner.ui.components.bottomsheets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.sifedin.mealplanner.ui.screens.scanner.QuantitySelector

@Composable
fun ScannerResultBottomSheet() {
    Column(
        modifier = Modifier.padding(20.dp)
    ) {
        Row {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(Color.LightGray)
            )
            Spacer(Modifier.width(10.dp))
            Column {
                Text("Milk")
                Text("Category: Dairy")
            }
        }
        Spacer(Modifier.height(10.dp))
        QuantitySelector()
        Spacer(Modifier.height(10.dp))
        Button(
            onClick = {},
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add to Shopping List")
        }
    }
}
