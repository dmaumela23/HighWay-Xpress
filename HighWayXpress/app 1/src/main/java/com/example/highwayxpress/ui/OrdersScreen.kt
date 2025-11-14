package com.example.highwayxpress.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun OrdersScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Orders") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(painterResource(R.drawable.ic_back), contentDescription = null)
                    }
                },
                actions = {
                    IconButton(onClick = { /* menu */ }) {
                        Icon(painterResource(R.drawable.ic_menu), contentDescription = null)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color(0xFFF1F8E9)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("My Orders", style = MaterialTheme.typography.titleLarge, color = Color(0xFF2E7D32))
            Text(
                "Track and manage your deliveries",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            // Tab bar
            var selectedTab by remember { mutableStateOf("All Orders") }
            val tabs = listOf("All Orders", "Pending", "In Transit", "Delivered")
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                tabs.forEach { tab ->
                    Text(
                        tab,
                        color = if (selectedTab == tab) Color(0xFF2E7D32) else Color.Gray,
                        style = MaterialTheme.typography.labelLarge,
                        modifier = Modifier
                            .clickable { selectedTab = tab }
                            .padding(8.dp)
                    )
                }
            }

            // Empty‑state illustration
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .background(Color(0xFFB9F6CA), shape = RoundedCornerShape(60.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_box),
                    contentDescription = null,
                    tint = Color(0xFF2E7D32),
                    modifier = Modifier.size(64.dp)
                )
            }

            Spacer(Modifier.height(16.dp))
            Text("No orders found", style = MaterialTheme.typography.titleMedium, color = Color(0xFF2E7D32))
            Text(
                "You haven't placed any orders yet",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }
    }
}
