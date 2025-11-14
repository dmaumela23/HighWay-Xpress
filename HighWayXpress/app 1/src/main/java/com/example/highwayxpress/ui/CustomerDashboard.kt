package com.example.highwayxpress.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun CustomerDashboard(navController: NavController) {
    // Re‑use the home UI for customers
    HomeScreen(navController)
}