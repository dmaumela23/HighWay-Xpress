package com.example.highwayxpress.ui

import android.app.Activity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.IntentSenderRequest
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.highwayxpress.repository.AuthRepository
import com.google.android.gms.auth.api.identity.BeginSignInRequest
import com.google.android.gms.auth.api.identity.Identity
import kotlinx.coroutines.launch

@Composable
fun AuthScreen(navController: NavController, authRepo: AuthRepository) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var role by remember { mutableStateOf("customer") }

    // Google One‑Tap configuration
    val oneTapClient = remember { Identity.getSignInClient(ctx) }
    val signInRequest = remember {
        BeginSignInRequest.builder()
            .setGoogleIdTokenRequestOptions(
                BeginSignInRequest.GoogleIdTokenRequestOptions.builder()
                    .setSupported(true)
                    .setServerClientId("YOUR_WEB_CLIENT_ID") // <‑‑ replace!
                    .setFilterByAuthorizedAccounts(false)
                    .build()
            )
            .build()
    }

    // Launcher for the Google One‑Tap UI
    val googleLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartIntentSenderForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            try {
                val credential = oneTapClient.getSignInCredentialFromIntent(result.data)
                val idToken = credential.googleIdToken
                if (idToken != null) {
                    scope.launch {
                        val res = authRepo.signInWithGoogle(idToken)
                        if (res.isSuccess) navController.navigate("home")
                    }
                }
            } catch (e: Exception) { /* handle */ }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(id = R.string.app_name),
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text(stringResource(R.string.email)) },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text(stringResource(R.string.password)) },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text(stringResource(R.string.display_name)) },
            modifier = Modifier.fillMaxWidth()
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(selected = role == "customer", onClick = { role = "customer" })
            Text(stringResource(R.string.customer))
            Spacer(Modifier.width(16.dp))
            RadioButton(selected = role == "driver", onClick = { role = "driver" })
            Text(stringResource(R.string.driver))
        }

        Spacer(Modifier.height(12.dp))
        Button(
            onClick = {
                scope.launch {
                    val result = authRepo.register(email, password, role, name)
                    if (result.isSuccess) navController.navigate("home")
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.register)) }

        Spacer(Modifier.height(8.dp))
        Button(
            onClick = {
                scope.launch {
                    val result = authRepo.login(email, password)
                    if (result.isSuccess) navController.navigate("home")
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.login)) }

        Spacer(Modifier.height(16.dp))
        OutlinedButton(
            onClick = {
                oneTapClient.beginSignIn(signInRequest)
                    .addOnSuccessListener { result ->
                        googleLauncher.launch(
                            IntentSenderRequest.Builder(result.pendingIntent.intentSender).build()
                        )
                    }
                    .addOnFailureListener { /* fallback if needed */ }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(painterResource(R.drawable.ic_google), contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Continue with Google")
        }
    }
}