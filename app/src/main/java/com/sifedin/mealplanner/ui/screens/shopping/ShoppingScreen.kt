package com.sifedin.mealplanner.ui.screens.shopping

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
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.sifedin.mealplanner.ui.components.AppBottomBar

@Composable
fun ShoppingScreen(navController: NavController) {
    Scaffold(
        bottomBar = { AppBottomBar(navController) },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { }
            ) {
                Icon(Icons.Default.Add, "")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            item { ShoppingHeader(navController) }
            item { Spacer(Modifier.height(12.dp)) }
            item { SummaryRow() }
            item { Spacer(Modifier.height(12.dp)) }
            item { ScanProductButton(navController) }
            item { CategorySection("Vegetables") }
            item { IngredientItem("Tomatoes", "2 pieces") }
            item { IngredientItem("Spinach", "1 bunch") }
            item { CategorySection("Dairy") }
            item { IngredientItem("Milk", "1 liter") }
            item { IngredientItem("Cheese", "100g") }
            item { CategorySection("Meat") }
            item { IngredientItem("Chicken breast", "500g") }
            item { CategorySection("Grains") }
            item { IngredientItem("Pasta", "200g") }
        }
    }
}

@Composable
fun ShoppingHeader(navController: NavController) {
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
            "Shopping List",
            style = MaterialTheme.typography.titleLarge
        )
        Row {
            Icon(Icons.Default.Share, "")
            Spacer(Modifier.width(10.dp))
            Icon(Icons.Default.Edit, "")
        }
    }
}

@Composable
fun SummaryRow() {
    Row {
        SummaryCard("Items", "12")
        Spacer(Modifier.width(10.dp))
        SummaryCard("Estimated Cost", "--")
    }
}

@Composable
fun RowScope.SummaryCard(title: String, value: String) {
    Card(
        modifier = Modifier.weight(1f)
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Text(title, color = Color.Gray)
            Text(
                value,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Composable
fun ScanProductButton(navController: NavController) {
    OutlinedButton(
        onClick = { navController.navigate("scanner") },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Scan product to add")
    }
}

@Composable
fun CategorySection(title: String) {
    Text(
        text = title.uppercase(),
        modifier = Modifier.padding(vertical = 10.dp),
        color = Color.Gray
    )
}

@Composable
fun IngredientItem(name: String, qty: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = false,
                onCheckedChange = {}
            )
            Column {
                Text(name)
                Text(
                    qty,
                    color = Color.Gray
                )
            }
        }
    }
}
