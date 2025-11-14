package com.example.highwayxpress

import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Scaffold
import androidx.navigation.compose.*
import com.example.highwayxpress.ui.*
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject lateinit var authRepo: com.example.highwayxpress.repository.AuthRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        createNotificationChannel()

        setContent {
            HighwayTheme {
                val navController = rememberNavController()
                Scaffold { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "auth",
                        modifier = androidx.compose.ui.Modifier.padding(innerPadding)
                    ) {
                        composable("auth") { AuthScreen(navController, authRepo) }
                        composable("home") { HomeScreen(navController) }
                        composable("product/{id}") { backStackEntry ->
                            val id = backStackEntry.arguments?.getString("id") ?: ""
                            ProductScreen(navController, id)
                        }
                        composable("order") { OrderScreen(navController) }
                        composable("payment") { PaymentScreen(navController) }
                        composable("orders") { OrdersScreen(navController) }
                        composable("settings") { SettingsScreen(navController, authRepo) }
                        composable("driver") { DriverDashboard(navController) }
                        composable("customer") { CustomerDashboard(navController) }
                    }
                }
            }
        }
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                "highway_channel",
                "HighWay Xpress Updates",
                NotificationManager.IMPORTANCE_HIGH
            ).apply { description = "Order status & driver alerts" }
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }
}