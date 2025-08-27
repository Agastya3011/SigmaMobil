// ui/auth/LoginScreen.kt
package com.sigmaelite.ui.auth

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInFromBottom
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@Composable
fun LoginScreen(
    navController: NavController,
    viewModel: LoginViewModel = viewModel()
) {
    val authState by viewModel.authState.collectAsState()
    var animationPhase by remember { mutableStateOf("hidden") }
    
    // Animation sequence
    LaunchedEffect(Unit) {
        if (!authState.isLoading && authState.user == null) {
            delay(500)
            animationPhase = "peek"
            delay(1000)
            animationPhase = "unfurl"
            delay(1000)
            animationPhase = "reveal"
        }
    }
    
    // Redirect if already logged in
    LaunchedEffect(authState.user) {
        if (authState.user != null) {
            navController.navigate("top") {
                popUpTo("login") { inclusive = true }
            }
        }
    }
    
    if (authState.isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CircularProgressIndicator(color = Color(0xFFFCD34D))
                Spacer(modifier = Modifier.height(16.dp))
                Text("Loading…", color = Color.White.copy(alpha = 0.8f))
            }
        }
    } else if (authState.user != null) {
        // User is logged in, component will redirect via LaunchedEffect
        return
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Title
            Text(
                text = "Welcome to Σ Elite",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFCD34D),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(vertical = 24.dp)
            )
            
            Text(
                text = "Enter the digital monastery with grace and wisdom.",
                textAlign = TextAlign.Center,
                color = Color.White.copy(alpha = 0.8f),
                modifier = Modifier
                    .padding(bottom = 40.dp)
                    .widthIn(max = 400.dp)
            )
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Origami Peacock Section (Simplified for Android)
            AnimatedVisibility(
                visible = animationPhase != "hidden",
                enter = fadeIn(animationSpec = tween(1000))
            ) {
                Card(
                    modifier = Modifier
                        .size(300.dp)
                        .padding(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.Transparent
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        // Simplified peacock representation with text art
                        Text(
                            text = "🦚",
                            fontSize = 120.sp,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Login Buttons
            AnimatedVisibility(
                visible = animationPhase == "reveal",
                enter = slideInFromBottom(
                    animationSpec = tween(500)
                ) + fadeIn(animationSpec = tween(500))
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Google Login Button
                    Button(
                        onClick = { viewModel.initiateGoogleLogin() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White.copy(alpha = 0.9f)
                        ),
                        shape = RoundedCornerShape(28.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // Google Icon (simplified)
                            Box(
                                modifier = Modifier
                                    .size(20.dp)
                                    .background(
                                        Color(0xFF4285f4),
                                        RoundedCornerShape(4.dp)
                                    )
                            )
                            
                            Text(
                                text = "Continue with Google",
                                color = Color(0xFF1F2937),
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                    
                    // Discord Login Button
                    Button(
                        onClick = { viewModel.initiateDiscordLogin() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF5865f2).copy(alpha = 0.9f)
                        ),
                        shape = RoundedCornerShape(28.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // Discord Icon (simplified)
                            Box(
                                modifier = Modifier
                                    .size(20.dp)
                                    .background(
                                        Color.White,
                                        RoundedCornerShape(4.dp)
                                    )
                            )
                            
                            Text(
                                text = "Continue with Discord",
                                color = Color.White,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Elegant subtitle
            AnimatedVisibility(
                visible = animationPhase == "reveal",
                enter = fadeIn(
                    animationSpec = tween(1000, delayMillis = 500)
                )
            ) {
                Text(
                    text = "\"Like the peacock's display of magnificent plumage,\nyour journey to wisdom begins with a single, graceful step.\"",
                    color = Color.White.copy(alpha = 0.7f),
                    textAlign = TextAlign.Center,
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                    modifier = Modifier.padding(horizontal = 32.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}