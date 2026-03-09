package com.sifedin.mealplanner.ui.screens.planner

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.sifedin.mealplanner.ui.components.AppBottomBar

@Composable
fun PlannerScreen(navController: NavController) {
    Scaffold(
        bottomBar = { AppBottomBar(navController) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            PlannerHeader()
            Spacer(Modifier.height(16.dp))
            DaySelector()
            Spacer(Modifier.height(20.dp))
            MealsSection()
        }
    }
}

@Composable
fun PlannerHeader() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            "Meal Planner",
            style = MaterialTheme.typography.titleLarge
        )
        Icon(Icons.Default.DateRange, "") // TODO: Replace with CalendarMonth icon
    }
}

@Composable
fun DaySelector() {
    val days = listOf(
        "Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"
    )
    LazyRow {
        items(days) { day ->
            DayCard(day)
        }
    }
}

@Composable
fun DayCard(day: String) {
    Card(
        modifier = Modifier
            .padding(6.dp)
            .size(70.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(day)
        }
    }
}

@Composable
fun MealsSection() {
    Column {
        MealCard("Breakfast")
        MealCard("Lunch")
        MealCard("Dinner")
    }
}

@Composable
fun MealCard(type: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(type)
                Text(
                    "No recipe selected",
                    color = Color.Gray
                )
            }
            Icon(Icons.Default.Add, "")
        }
    }
}
