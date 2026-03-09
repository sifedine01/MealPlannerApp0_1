package com.sifedin.mealplanner.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun AppBottomBar(navController: NavController) {
    NavigationBar {
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("home") },
            icon = { Icon(Icons.Default.Home, "") },
            label = { Text("Home") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("recipes") },
            icon = { Icon(Icons.Default.List, "") }, // TODO: Replace with MenuBook icon
            label = { Text("Recipes") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("planner") },
            icon = { Icon(Icons.Default.DateRange, "") }, // TODO: Replace with CalendarMonth icon
            label = { Text("Planner") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("profile") },
            icon = { Icon(Icons.Default.Person, "") },
            label = { Text("Profile") }
        )
    }
}
