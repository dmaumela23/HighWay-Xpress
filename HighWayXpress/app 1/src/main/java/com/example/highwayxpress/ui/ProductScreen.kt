package com.example.highwayxpress.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ProductScreen(navController: NavController, productId: String) {
    // Hard‑coded Mango Gummies example (replace with real lookup if needed)
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.app_name)) },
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
                .padding(16.dp)
        ) {
            // Placeholder image box
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(Color(0xFFE0F2F1), RoundedCornerShape(8.dp))
            )

            Spacer(Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Mango Gummies", style = MaterialTheme.typography.headlineSmall, color = Color(0xFF2E7D32))
                Spacer(Modifier.width(8.dp))
                Box(
                    modifier = Modifier
                        .background(Color(0xFFB9F6CA), RoundedCornerShape(4.dp))
                        .border(1.dp, Color(0xFF2E7D32), RoundedCornerShape(4.dp))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text("edibles", color = Color(0xFF2E7D32), style = MaterialTheme.typography.labelMedium)
                }
            }

            Spacer(Modifier.height(8.dp))
            Text(
                "Tropical mango‑flavored gummies. 5 mg THC per gummy, 20 count.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Black
            )

            Spacer(Modifier.height(12.dp))
            Row {
                InfoBox(label = "THC", value = "100 mg per pack")
                Spacer(Modifier.width(12.dp))
                InfoBox(label = "CBD", value = "0 mg")
            }

            Spacer(Modifier.height(16.dp))
            Text("R30.00", style = MaterialTheme.typography.headlineMedium, color = Color(0xFF2E7D32))

            Spacer(Modifier.height(16.dp))
            Button(
                onClick = { navController.navigate("order") },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))
            ) {
                Icon(painterResource(R.drawable.ic_cart), contentDescription = null, tint = Color.White)
                Spacer(Modifier.width(8.dp))
                Text("Add to Cart", color = Color.White)
            }
        }
    }
}

@Composable
fun InfoBox(label: String, value: String) {
    Column(
        modifier = Modifier
            .border(1.dp, Color(0xFF2E7D32), RoundedCornerShape(4.dp))
            .padding(8.dp)
    ) {
        Text(label, style = MaterialTheme.typography.labelSmall, color = Color(0xFF2E7D32))
        Text(value, style = MaterialTheme.typography.bodySmall, color = Color.Black)
    }
}