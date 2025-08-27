// ui/auth/AuthCallback.kt
package com.sigmaelite.ui.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthCallbackScreen(
    navController: NavController,
    authCode: String?,
    state: String?,
    error: String?,
    viewModel: AuthCallbackViewModel = viewModel()
) {
    val authState by viewModel.authState.collectAsState()
    
    LaunchedEffect(authCode, state, error) {
        when {
            error != null -> {
                viewModel.setError("Authentication error: $error")
                delay(3000)
                navController.navigate("auth") {
                    popUpTo("auth-callback") { inclusive = true }
                }
            }
            authCode == null -> {
                viewModel.setError("No authorization code received")
                delay(3000)
                navController.navigate("auth") {
                    popUpTo("auth-callback") { inclusive = true }
                }
            }
            else -> {
                viewModel.processAuth(authCode, state)
            }
        }
    }
    
    LaunchedEffect(authState.isSuccess) {
        if (authState.isSuccess) {
            delay(1500)
            navController.navigate("dashboard") {
                popUpTo("auth-callback") { inclusive = true }
            }
        }
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0x1A000000)
            )
        ) {
            Column(
                modifier = Modifier.padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Status Icon
                when {
                    authState.isLoading -> {
                        CircularProgressIndicator(
                            modifier = Modifier.size(64.dp),
                            color = Color(0xFFFCD34D)
                        )
                    }
                    authState.isSuccess -> {
                        Text(
                            text = "✅",
                            fontSize = 64.sp
                        )
                    }
                    authState.error != null -> {
                        Text(
                            text = "❌",
                            fontSize = 64.sp
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Status Title
                Text(
                    text = when {
                        authState.isLoading -> "Authenticating..."
                        authState.isSuccess -> "Authentication Successful!"
                        authState.error != null -> "Authentication Failed"
                        else -> ""
                    },
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = when {
                        authState.isLoading -> Color(0xFFFCD34D)
                        authState.isSuccess -> Color(0xFF10B981)
                        authState.error != null -> Color(0xFFEF4444)
                        else -> Color.White
                    }
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Status Message
                Text(
                    text = authState.message,
                    color = Color.White.copy(alpha = 0.8f),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Action Buttons for Error State
                if (authState.error != null) {
                    Column {
                        Button(
                            onClick = {
                                navController.navigate("auth") {
                                    popUpTo("auth-callback") { inclusive = true }
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0x33FCD34D)
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Try Again", color = Color(0xFFFCD34D))
                        }
                        
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        OutlinedButton(
                            onClick = {
                                navController.navigate("home") {
                                    popUpTo("auth-callback") { inclusive = true }
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Go Home", color = Color.White.copy(alpha = 0.7f))
                        }
                    }
                }
                
                // Loading Message
                if (authState.isLoading) {
                    Text(
                        text = "This may take a few seconds...",
                        color = Color.White.copy(alpha = 0.6f),
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}

data class AuthCallbackState(
    val isLoading: Boolean = true,
    val isSuccess: Boolean = false,
    val error: String? = null,
    val message: String = "Processing authentication..."
)