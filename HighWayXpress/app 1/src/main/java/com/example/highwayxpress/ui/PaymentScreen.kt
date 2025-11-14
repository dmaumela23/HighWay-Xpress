package com.example.highwayxpress.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
fun PaymentScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Payment Method") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(painterResource(R.drawable.ic_back), contentDescription = null)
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
            PaymentOption(
                title = "Cash on Delivery",
                subtitle = "Pay with cash when your order arrives.",
                iconRes = R.drawable.ic_cash,
                bgColor = Color(0xFFE8F5E9),
                borderColor = Color(0xFF2E7D32),
                selected = true
            )
            Spacer(Modifier.height(12.dp))
            PaymentOption(
                title = "Credit/Debit Card",
                subtitle = "Pay securely with your card.",
                iconRes = R.drawable.ic_card,
                bgColor = Color(0xFFE3F2FD),
                borderColor = Color(0xFF1976D2)
            )
            Spacer(Modifier.height(12.dp))
            PaymentOption(
                title = "Instant EFT",
                subtitle = "Direct bank transfer.",
                iconRes = R.drawable.ic_bank,
                bgColor = Color(0xFFF3E5F5),
                borderColor = Color(0xFF6A1B9A)
            )
            Spacer(Modifier.height(12.dp))
            PaymentOption(
                title = "SnapScan",
                subtitle = "Pay with SnapScan QR code.",
                iconRes = R.drawable.ic_qr,
                bgColor = Color(0xFFFFF3E0),
                borderColor = Color(0xFFEF6C00)
            )
        }
    }
}

@Composable
fun PaymentOption(
    title: String,
    subtitle: String,
    iconRes: Int,
    bgColor: Color,
    borderColor: Color,
    selected: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(bgColor, shape = RoundedCornerShape(8.dp))
            .border(BorderStroke(1.dp, borderColor), shape = RoundedCornerShape(8.dp))
            .clickable { /* handle selection */ }
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = null,
            tint = borderColor,
            modifier = Modifier.size(32.dp)
        )
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleMedium, color = Color(0xFF2E7D32))
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = Color.Black)
        }
        if (selected) {
            Icon(
                painter = painterResource(R.drawable.ic_check),
                contentDescription = "Selected",
                tint = Color(0xFF2E7D32)
            )
        }
    }
}