package com.sifedin.mealplanner.ui.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.sifedin.mealplanner.ui.components.AppBottomBar

@Composable
fun ProfileScreen(navController: NavController) {
    Scaffold(
        bottomBar = { AppBottomBar(navController) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            item { ProfileHeader() }
            item { Spacer(Modifier.height(16.dp)) }
            item { ProfileCard(navController) }
            item { Spacer(Modifier.height(16.dp)) }
            item { StatsRow() }
            item { Spacer(Modifier.height(20.dp)) }
            item { AccountSettingsSection() }
            item { Spacer(Modifier.height(20.dp)) }
            item { AppPreferencesSection() }
            item { Spacer(Modifier.height(20.dp)) }
            item { FirebaseSyncCard() }
            item { Spacer(Modifier.height(20.dp)) }
            item { LogoutButton() }
            item { DeleteAccountButton() }
        }
    }
}

@Composable
fun ProfileHeader() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            "Profile",
            style = MaterialTheme.typography.titleLarge
        )
        Icon(Icons.Default.Settings, "")
    }
}

@Composable
fun ProfileCard(navController: NavController) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(20.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .background(Color.LightGray, CircleShape)
            )
            Spacer(Modifier.height(10.dp))
            Text(
                "John Doe",
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                "john@email.com",
                color = Color.Gray
            )
            Spacer(Modifier.height(10.dp))
            Button(onClick = { navController.navigate("editProfile") }) {
                Text("Edit Profile")
            }
        }
    }
}

@Composable
fun StatsRow() {
    Row {
        StatCard("32", "RECIPES")
        Spacer(Modifier.width(8.dp))
        StatCard("18", "PLANNED")
        Spacer(Modifier.width(8.dp))
        StatCard("12", "LISTS")
    }
}

@Composable
fun RowScope.StatCard(value: String, label: String) {
    Card(
        modifier = Modifier.weight(1f)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(12.dp)
        ) {
            Text(
                value,
                fontWeight = FontWeight.Bold
            )
            Text(
                label,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun AccountSettingsSection() {
    Column {
        Text(
            "ACCOUNT SETTINGS",
            color = Color.Gray
        )
        SettingsItem("My Recipes")
        SettingsItem("Meal History")
        SettingsItem("Favorites")
        SettingsItem("Notifications")
    }
}

@Composable
fun SettingsItem(title: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(title)
            Icon(Icons.Default.KeyboardArrowRight, "") // TODO: Replace with ChevronRight icon
        }
    }
}

@Composable
fun AppPreferencesSection() {
    Column {
        Text(
            "APP PREFERENCES",
            color = Color.Gray
        )
        PreferenceSwitch("Dark Mode")
        PreferenceSwitch("Meal Reminders")
        PreferenceSwitch("Shopping Notifications")
    }
}

@Composable
fun PreferenceSwitch(title: String) {
    var checked by remember { mutableStateOf(false) }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(title)
        Switch(
            checked = checked,
            onCheckedChange = { checked = it }
        )
    }
}

@Composable
fun FirebaseSyncCard() {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("Firebase Sync")
                Text(
                    "Connected",
                    color = Color.Green
                )
            }
            Button(onClick = {}) {
                Text("Sync Now")
            }
        }
    }
}

@Composable
fun LogoutButton() {
    Button(
        onClick = {},
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Log Out")
    }
}

@Composable
fun DeleteAccountButton() {
    Text(
        "Delete Account",
        color = Color.Red,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        textAlign = TextAlign.Center
    )
}
