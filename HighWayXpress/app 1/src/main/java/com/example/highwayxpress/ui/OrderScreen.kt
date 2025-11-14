package com.example.highwayxpress.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun OrderScreen(navController: NavController) {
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
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text("Order Summary", style = MaterialTheme.typography.titleLarge, color = Color(0xFF2E7D32))
            Spacer(Modifier.height(8.dp))
            SummaryRow("Subtotal", "R35.00")
            SummaryRow("Delivery", "FREE")
            SummaryRow("Total", "R35.00")
            Divider(Modifier.padding(vertical = 12.dp), color = Color(0xFFB9F6CA))
            Text("Delivery Details", style = MaterialTheme.typography.titleLarge, color = Color(0xFF2E7D32))
            Spacer(Modifier.height(8.dp))
            DeliveryField("Street Address *", "123 Main Street, Unit 4")
            DeliveryField("Suburb *", "e.g., Sandton")
            DeliveryField("City *", "e.g., Johannesburg")
            Spacer(Modifier.height(24.dp))
            Button(
                onClick = { navController.navigate("payment") },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Proceed to Payment", color = Color.White)
            }
        }
    }
}

@Composable
fun SummaryRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge, color = Color(0xFF2E7D32))
        Text(value, style = MaterialTheme.typography.bodyLarge, color = Color.Black)
    }
    Spacer(Modifier.height(4.dp))
}

@Composable
fun DeliveryField(label: String, placeholder: String) {
    OutlinedTextField(
        value = "",
        onValueChange = {},
        label = { Text(label) },
        placeholder = { Text(placeholder) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = TextFieldDefaults.outlinedTextFieldColors(
            containerColor = Color.Transparent,
            unfocusedBorderColor = Color(0xFFB9F6CA)
        ),
        keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Next)
    )
}