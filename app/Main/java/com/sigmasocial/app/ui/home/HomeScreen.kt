// ui/home/HomeScreen.kt
package com.sigmaelite.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = viewModel()
) {
    var theme by remember { mutableStateOf("dark") }
    
    val themeOptions = mapOf(
        "dark" to "Dark Theme",
        "light" to "Light Theme", 
        "warm" to "Warm Theme",
        "bluemoon" to "Blue Theme"
    )
    
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Background Gradient (you can replace this with VantaBackground equivalent)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    androidx.compose.ui.graphics.Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF1F2937),
                            Color(0xFF7C3AED),
                            Color(0xFF8B5CF6)
                        )
                    )
                )
        )
        
        // Top Navigation
        TopAppBar(
            title = { },
            actions = {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 16.dp)
                ) {
                    TextButton(
                        onClick = { navController.navigate("read") }
                    ) {
                        Text("| Read, Comment, Rate |", color = Color.White.copy(alpha = 0.7f))
                    }
                    
                    TextButton(
                        onClick = { navController.navigate("profile") }
                    ) {
                        Text("| Profile |", color = Color.White.copy(alpha = 0.7f))
                    }
                    
                    TextButton(
                        onClick = { navController.navigate("findpeople") }
                    ) {
                        Text("| Find People |", color = Color.White.copy(alpha = 0.7f))
                    }
                    
                    TextButton(
                        onClick = { navController.navigate("top") }
                    ) {
                        Text("| Explore Top Posts |", color = Color.White.copy(alpha = 0.7f))
                    }
                    
                    TextButton(
                        onClick = { navController.navigate("messages") }
                    ) {
                        Text("| Messages |", color = Color.White.copy(alpha = 0.7f))
                    }
                    
                    TextButton(
                        onClick = { 
                            viewModel.logout()
                            navController.navigate("landing")
                        }
                    ) {
                        Text("| Logout |", color = Color.White.copy(alpha = 0.7f))
                    }
                    
                    var themeMenuExpanded by remember { mutableStateOf(false) }
                    
                    Box {
                        TextButton(
                            onClick = { themeMenuExpanded = true }
                        ) {
                            Text("| ${themeOptions[theme]} |", color = Color.White.copy(alpha = 0.7f))
                        }
                        
                        DropdownMenu(
                            expanded = themeMenuExpanded,
                            onDismissRequest = { themeMenuExpanded = false }
                        ) {
                            themeOptions.forEach { (key, label) ->
                                DropdownMenuItem(
                                    text = { Text("| $label |") },
                                    onClick = {
                                        theme = key
                                        themeMenuExpanded = false
                                    }
                                )
                            }
                        }
                    }
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Black.copy(alpha = 0.2f)
            )
        )
        
        // Main Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 80.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // SigmaSocial at top-left
            Box(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "SigmaSocial",
                    modifier = Modifier
                        .padding(start = 16.dp, top = 8.dp)
                        .align(Alignment.TopStart),
                    color = Color.Black,
                    fontSize = 14.sp,
                    fontFamily = FontFamily.Cursive
                )
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Main content centered
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(horizontal = 32.dp)
            ) {
                // Sigma Elite heading
                Text(
                    text = "Σ Elite",
                    fontSize = 64.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.White,
                    fontFamily = FontFamily.Serif,
                    letterSpacing = 2.sp,
                    modifier = Modifier.padding(bottom = 32.dp)
                )
                
                // New slogan
                Text(
                    text = "Look around, there is a new world to explore",
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 18.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .padding(bottom = 32.dp)
                        .widthIn(max = 600.dp)
                )
                
                // Quote
                Text(
                    text = "\"In the digital monastery, every word is weighed, every truth is treasured, and every mind is honored.\"",
                    fontSize = 18.sp,
                    color = Color.White.copy(alpha = 0.8f),
                    textAlign = TextAlign.Center,
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                    modifier = Modifier.widthIn(max = 600.dp)
                )
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Footer links
            Row(
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                modifier = Modifier.padding(bottom = 32.dp)
            ) {
                TextButton(
                    onClick = { navController.navigate("about") }
                ) {
                    Text("| About Us |", color = Color.White.copy(alpha = 0.7f))
                }
                
                TextButton(
                    onClick = { navController.navigate("aim") }
                ) {
                    Text("| Our Aim |", color = Color.White.copy(alpha = 0.7f))
                }
                
                TextButton(
                    onClick = { navController.navigate("contact") }
                ) {
                    Text("| Contacts |", color = Color.White.copy(alpha = 0.7f))
                }
            }
        }
    }
}