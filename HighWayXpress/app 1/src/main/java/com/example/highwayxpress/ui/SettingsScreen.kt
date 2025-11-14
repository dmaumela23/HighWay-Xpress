package com.example.highwayxpress.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.highwayxpress.repository.AuthRepository
import kotlinx.coroutines.launch
import java.util.*

@Composable
fun SettingsScreen(navController: NavController, authRepo: AuthRepository) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    val user = remember { mutableStateOf(authRepo.userDao.getCurrentUser()) }

    var displayName by remember { mutableStateOf(user.value?.displayName ?: "") }
    var language by remember { mutableStateOf("en") }
    var pushEnabled by remember { mutableStateOf(true) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Profile", style = MaterialTheme.typography.titleMedium)
        OutlinedTextField(
            value = displayName,
            onValueChange = { displayName = it },
            label = { Text("Display name") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))

        Text("App language", style = MaterialTheme.typography.titleMedium)
        Row {
            RadioButton(selected = language == "en", onClick = { language = "en" })
            Text("English")
            RadioButton(selected = language == "af", onClick = { language = "af" })
            Text("Afrikaans")
            RadioButton(selected = language == "zu", onClick = { language = "zu" })
            Text("Zulu")
        }

        Spacer(Modifier.height(12.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Push notifications")
            Switch(checked = pushEnabled, onCheckedChange = { pushEnabled = it })
        }

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = {
                scope.launch {
                    val uid = user.value?.uid ?: return@launch
                    authRepo.userDao.insert(user.value!!.copy(displayName = displayName))

                    // Change locale
                    val locale = Locale(language)
                    Locale.setDefault(locale)
                    val config = LocalConfiguration.current
                    config.setLocale(locale)
                    (ctx as Activity).recreate()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save changes")
        }
    }
}