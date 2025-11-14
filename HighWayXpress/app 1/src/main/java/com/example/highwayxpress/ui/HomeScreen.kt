package com.example.highwayxpress.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {
        // Top bar – logo + menu
        TopAppBar(
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(R.drawable.ic_logo),
                        contentDescription = "Highway Xpress logo",
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(stringResource(R.string.app_name), style = MaterialTheme.typography.titleLarge)
                }
            },
            actions = {
                IconButton(onClick = { /* open drawer */ }) {
                    Icon(painterResource(R.drawable.ic_menu), contentDescription = null)
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
        )

        // Header banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .background(Color(0xFF2E7D32))
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(R.drawable.ic_star),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(48.dp)
                )
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("Premium Cannabis", color = Color.White, style = MaterialTheme.typography.headlineSmall)
                    Text(
                        "Browse our curated selection of high‑quality products delivered to your door.",
                        color = Color.White,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }

        // Search bar
        var query by remember { mutableStateOf("") }
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            leadingIcon = {
                Icon(painterResource(R.drawable.ic_search), contentDescription = null)
            },
            placeholder = { Text("Search products…") },
            singleLine = true,
            keyboardActions = KeyboardActions(onSearch = { /* TODO */ }),
            imeAction = ImeAction.Search,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        )

        // Filter chips
        val filters = listOf("All", "Flower", "Edibles", "Concentrates", "Vapes", "Pre_rolls", "Topicals", "Accessories")
        var selected by remember { mutableStateOf("All") }

        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(start = 16.dp, top = 8.dp, bottom = 8.dp)
        ) {
            filters.forEach { label ->
                FilterChip(
                    selected = selected == label,
                    onClick = { selected = label },
                    label = { Text(label) },
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = if (selected == label) Color(0xFF2E7D32) else Color(0xFFE0F2F1),
                        labelColor = if (selected == label) Color.White else Color(0xFF2E7D32)
                    ),
                    modifier = Modifier.padding(end = 8.dp)
                )
            }
        }

        Divider()
        // Example product row (replace with LazyColumn for real data)
        ProductItem(
            name = "Rolling Papers - King Size",
            onClick = { navController.navigate("product/rolling_papers") }
        )
    }
}

@Composable
fun ProductItem(name: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .background(Color(0xFFE0F2F1), shape = RoundedCornerShape(4.dp))
        )
        Spacer(Modifier.width(12.dp))
        Text(name, style = MaterialTheme.typography.bodyLarge, color = Color.Black)
    }
}