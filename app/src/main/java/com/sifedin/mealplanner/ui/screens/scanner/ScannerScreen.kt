package com.sifedin.mealplanner.ui.screens.scanner

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.sifedin.mealplanner.ui.components.AppBottomBar

@Composable
fun ScannerScreen(navController: NavController) {
    Scaffold(
        bottomBar = { AppBottomBar(navController) }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            CameraPreview()
            ScannerOverlay()
            ProductDetectedCard()
        }
    }
}

@Composable
fun CameraPreview() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    )
}

@Composable
fun BoxScope.ScannerOverlay() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .align(Alignment.Center),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(260.dp)
                .border(
                    3.dp,
                    Color(0xFFFF8C42),
                    RoundedCornerShape(12.dp)
                )
        )
        Spacer(Modifier.height(16.dp))
        Text(
            "Align the barcode within the frame to scan",
            color = Color.White
        )
        Text(
            "Scanning will automatically add the ingredient to your list",
            color = Color.LightGray
        )
    }
}

@Composable
fun BoxScope.ProductDetectedCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .align(Alignment.BottomCenter),
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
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
                    Text(
                        "Category: Dairy",
                        color = Color.Gray
                    )
                }
            }
            Spacer(Modifier.height(10.dp))
            QuantitySelector()
            Spacer(Modifier.height(10.dp))
            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add to Shopping List")
            }
        }
    }
}

@Composable
fun QuantitySelector() {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Quantity:")
        Spacer(Modifier.width(10.dp))
        IconButton(onClick = { }) {
            Icon(Icons.Default.Add, "") // TODO: Replace with Remove icon
        }
        Text("1")
        IconButton(onClick = { }) {
            Icon(Icons.Default.Add, "")
        }
    }
}
