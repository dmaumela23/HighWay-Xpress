package com.example.highwayxpress.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun DriverDashboard(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Driver Dashboard", style = MaterialTheme.typography.headlineSmall)

        var online by remember { mutableStateOf(false) }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(if (online) "Online" else "Offline")
            Switch(checked = online, onCheckedChange = { online = it })
        }

        Spacer(Modifier.height(16.dp))
        Text("Pending Orders", style = MaterialTheme.typography.titleMedium)

        // Placeholder card – replace with real data later
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text("Order #12345", style = MaterialTheme.typography.bodyLarge)
                Text("2 × Mango Gummies – R60.00")
                Text("Pickup: 123 Main St.")
            }
        }
    }
}