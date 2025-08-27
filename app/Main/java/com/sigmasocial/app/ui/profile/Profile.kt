// ui/profile/Profile.kt
package com.sigmasocial.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    navController: NavController,
    viewModel: ProfileViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var theme by remember { mutableStateOf("dark") }
    
    val themeOptions = mapOf(
        "dark" to "Dark Theme",
        "light" to "Light Theme",
        "warm" to "Warm Theme", 
        "bluemoon" to "Blue Theme"
    )
    
    LaunchedEffect(Unit) {
        viewModel.loadUserProfile()
    }
    
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Top Navigation
        TopAppBar(
            title = { },
            actions = {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 16.dp)
                ) {
                    TextButton(onClick = { navController.navigate("home") }) {
                        Text("| Home |", color = Color.White.copy(alpha = 0.7f))
                    }
                    
                    TextButton(onClick = { navController.navigate("read") }) {
                        Text("| Read, Comment, Rate |", color = Color.White.copy(alpha = 0.7f))
                    }
                    
                    Text("| Profile |", color = Color(0xFFFCD34D))
                    
                    TextButton(onClick = { navController.navigate("findpeople") }) {
                        Text("| Find People |", color = Color.White.copy(alpha = 0.7f))
                    }
                    
                    TextButton(onClick = { navController.navigate("top") }) {
                        Text("| Explore Top Posts |", color = Color.White.copy(alpha = 0.7f))
                    }
                    
                    TextButton(onClick = { navController.navigate("messages") }) {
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
                        TextButton(onClick = { themeMenuExpanded = true }) {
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
        
            // Title
            Text(
                text = "Your Profile",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFCD34D),
                modifier = Modifier.padding(bottom = 24.dp)
            )
            
            if (uiState.isLoading) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = Color(0xFFFCD34D))
                }
            } else {
                val user = uiState.user
                if (user != null) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 500.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White.copy(alpha = 0.1f)
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp)
                        ) {
                            // User Avatar and Basic Info
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                AsyncImage(
                                    model = uiState.formData.photoUrl.ifEmpty { "/default-avatar.png" },
                                    contentDescription = "Avatar",
                                    modifier = Modifier
                                        .size(64.dp)
                                        .clip(CircleShape),
                                    contentScale = ContentScale.Crop
                                )
                                
                                Column {
                                    Text(
                                        text = "Serial ID",
                                        color = Color.White.copy(alpha = 0.7f),
                                        fontSize = 14.sp
                                    )
                                    Text(
                                        text = "${user.id}",
                                        color = Color.White.copy(alpha = 0.9f),
                                        fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                                    )
                                    
                                    Spacer(modifier = Modifier.height(8.dp))
                                    
                                    Text(
                                        text = "Provider",
                                        color = Color.White.copy(alpha = 0.7f),
                                        fontSize = 14.sp
                                    )
                                    Text(
                                        text = user.provider,
                                        color = Color.White.copy(alpha = 0.9f),
                                        fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                                    )
                                }
                            }
                            
                            Spacer(modifier = Modifier.height(24.dp))
                            
                            // Form Fields
                            OutlinedTextField(
                                value = uiState.formData.username,
                                onValueChange = { viewModel.updateFormField("username", it) },
                                label = { Text("Username", color = Color(0xFF3B82F6)) },
                                modifier = Modifier.fillMaxWidth(),
                                colors = TextFieldDefaults.outlinedTextFieldColors(
                                    focusedBorderColor = Color(0xFF3B82F6),
                                    unfocusedBorderColor = Color(0xFF3B82F6).copy(alpha = 0.5f),
                                    textColor = Color.White
                                )
                            )
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            OutlinedTextField(
                                value = uiState.formData.displayName,
                                onValueChange = { viewModel.updateFormField("displayName", it) },
                                label = { Text("Display name", color = Color(0xFF3B82F6)) },
                                modifier = Modifier.fillMaxWidth(),
                                colors = TextFieldDefaults.outlinedTextFieldColors(
                                    focusedBorderColor = Color(0xFF3B82F6),
                                    unfocusedBorderColor = Color(0xFF3B82F6).copy(alpha = 0.5f),
                                    textColor = Color.White
                                )
                            )
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            OutlinedTextField(
                                value = uiState.formData.about,
                                onValueChange = { viewModel.updateFormField("about", it) },
                                label = { Text("About", color = Color(0xFF3B82F6)) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(120.dp),
                                colors = TextFieldDefaults.outlinedTextFieldColors(
                                    focusedBorderColor = Color(0xFF3B82F6),
                                    unfocusedBorderColor = Color(0xFF3B82F6).copy(alpha = 0.5f),
                                    textColor = Color.White
                                )
                            )
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            OutlinedTextField(
                                value = uiState.formData.status,
                                onValueChange = { viewModel.updateFormField("status", it) },
                                label = { Text("Status", color = Color(0xFF3B82F6)) },
                                modifier = Modifier.fillMaxWidth(),
                                colors = TextFieldDefaults.outlinedTextFieldColors(
                                    focusedBorderColor = Color(0xFF3B82F6),
                                    unfocusedBorderColor = Color(0xFF3B82F6).copy(alpha = 0.5f),
                                    textColor = Color.White
                                )
                            )
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            OutlinedTextField(
                                value = uiState.formData.photoUrl,
                                onValueChange = { viewModel.updateFormField("photoUrl", it) },
                                label = { Text("Profile picture URL", color = Color(0xFF3B82F6)) },
                                modifier = Modifier.fillMaxWidth(),
                                colors = TextFieldDefaults.outlinedTextFieldColors(
                                    focusedBorderColor = Color(0xFF3B82F6),
                                    unfocusedBorderColor = Color(0xFF3B82F6).copy(alpha = 0.5f),
                                    textColor = Color.White
                                )
                            )
                            
                            Spacer(modifier = Modifier.height(24.dp))
                            
                            // Save Changes Button
                            if (uiState.isDirty) {
                                Button(
                                    onClick = { viewModel.saveChanges() },
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFF3B82F6)
                                    ),
                                    enabled = !uiState.isSaving
                                ) {
                                    if (uiState.isSaving) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(16.dp),
                                            color = Color.White
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text("Saving...")
                                    } else {
                                        Text("Save changes")
                                    }
                                }
                                
                                Spacer(modifier = Modifier.height(16.dp))
                            }
                            
                            Divider(color = Color.White.copy(alpha = 0.2f))
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            // Logout Button
                            OutlinedButton(
                                onClick = { 
                                    viewModel.logout()
                                    navController.navigate("landing") {
                                        popUpTo(0) { inclusive = true }
                                    }
                                },
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = Color.White
                                )
                            ) {
                                Text("Log out")
                            }
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            // Last Login Info
                            Text(
                                text = "Last login: ${user.lastLogin ?: "—"}",
                                color = Color.White.copy(alpha = 0.6f),
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

data class ProfileFormData(
    val username: String = "",
    val displayName: String = "",
    val about: String = "",
    val status: String = "",
    val photoUrl: String = ""
)