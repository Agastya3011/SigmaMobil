// ui/people/FindPeople.kt
package com.sigmasocial.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FindPeopleScreen(
    navController: NavController,
    viewModel: FindPeopleViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var searchQuery by remember { mutableStateOf("") }
    var searchCriterion by remember { mutableStateOf("all") }
    var showModal by remember { mutableStateOf(false) }
    var selectedUser by remember { mutableStateOf<User?>(null) }
    var modalMode by remember { mutableStateOf("connect") }
    var messageText by remember { mutableStateOf("") }
    
    val criteria = listOf(
        "name" to "Name",
        "username" to "Username", 
        "recent" to "Recently joined",
        "provider" to "Auth provider (Google/Discord)",
        "all" to "All users"
    )
    
    LaunchedEffect(Unit) {
        viewModel.fetchUsers()
    }
    
    LaunchedEffect(searchQuery, searchCriterion) {
        viewModel.filterUsers(searchQuery, searchCriterion)
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Header
        Text(
            text = "Find People",
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFFCD34D),
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        Text(
            text = "Discover fellow members of our digital monastery.",
            fontSize = 16.sp,
            color = Color.White.copy(alpha = 0.8f),
            modifier = Modifier.padding(bottom = 24.dp)
        )
        
        // Login Warning
        if (!uiState.isLoggedIn) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0x1AFCD34D)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "⚠️ You need to be logged in to connect with other users.",
                        color = Color(0xFFFCD34D)
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Button(
                        onClick = { navController.navigate("login") },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0x33FCD34D)
                        )
                    ) {
                        Text("Log In / Sign Up", color = Color(0xFFFCD34D))
                    }
                }
            }
        }
        
        // Search Controls
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White.copy(alpha = 0.1f)
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        label = { Text("Search users", color = Color(0xFF3B82F6)) },
                        placeholder = { Text("Enter name, username, or provider...") },
                        modifier = Modifier.weight(1f),
                        colors = TextFieldDefaults.outlinedTextFieldColors(
                            focusedBorderColor = Color(0xFF3B82F6),
                            unfocusedBorderColor = Color(0xFF3B82F6).copy(alpha = 0.5f),
                            textColor = Color.White,
                            placeholderColor = Color.White.copy(alpha = 0.5f)
                        )
                    )
                    
                    var expanded by remember { mutableStateOf(false) }
                    
                    ExposedDropdownMenuBox(
                        expanded = expanded,
                        onExpandedChange = { expanded = !expanded },
                        modifier = Modifier.width(200.dp)
                    ) {
                        OutlinedTextField(
                            value = criteria.find { it.first == searchCriterion }?.second ?: "All users",
                            onValueChange = { },
                            readOnly = true,
                            label = { Text("Search by", color = Color(0xFF3B82F6)) },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                            },
                            modifier = Modifier.menuAnchor(),
                            colors = TextFieldDefaults.outlinedTextFieldColors(
                                focusedBorderColor = Color(0xFF3B82F6),
                                unfocusedBorderColor = Color(0xFF3B82F6).copy(alpha = 0.5f),
                                textColor = Color.White
                            )
                        )
                        
                        ExposedDropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            criteria.forEach { (value, label) ->
                                DropdownMenuItem(
                                    text = { Text(label) },
                                    onClick = {
                                        searchCriterion = value
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${uiState.filteredUsers.size} user${if (uiState.filteredUsers.size != 1) "s" else ""} found" +
                                if (searchQuery.isNotEmpty()) " matching \"$searchQuery\"" else "",
                        color = Color.White.copy(alpha = 0.7f),
                        fontSize = 14.sp
                    )
                    
                    Text(
                        text = "Total registered: ${uiState.allUsers.size}",
                        color = Color.White.copy(alpha = 0.7f),
                        fontSize = 14.sp
                    )
                }
            }
        }
        
        // Loading State
        if (uiState.isLoading) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = Color(0xFFFCD34D)
                )
            }
        }
        
        // Error State
        if (uiState.error != null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0x1AEF4444)
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "⚠️ Error Loading Users",
                        color = Color(0xFFEF4444),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = uiState.error,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    Button(
                        onClick = { viewModel.fetchUsers() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0x33EF4444)
                        )
                    ) {
                        Text("Retry", color = Color(0xFFEF4444))
                    }
                }
            }
        }
        
        // Users List
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(uiState.filteredUsers) { user ->
                UserCard(
                    user = user,
                    currentUser = uiState.currentUser,
                    onViewProfile = {
                        selectedUser = user
                        modalMode = "profile"
                        showModal = true
                    },
                    onConnect = {
                        if (uiState.isLoggedIn) {
                            selectedUser = user
                            modalMode = "connect"
                            showModal = true
                        } else {
                            navController.navigate("login")
                        }
                    }
                )
            }
            
            // Empty State
            if (uiState.filteredUsers.isEmpty() && !uiState.isLoading && uiState.error == null) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White.copy(alpha = 0.1f)
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "🔍",
                                fontSize = 64.sp
                            )
                            Text(
                                text = "No users found",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White.copy(alpha = 0.7f)
                            )
                            Text(
                                text = if (searchQuery.isNotEmpty()) 
                                    "No users match \"$searchQuery\" with the selected criteria."
                                else "No users are registered yet.",
                                color = Color.White.copy(alpha = 0.5f)
                            )
                            
                            if (searchQuery.isNotEmpty()) {
                                Button(
                                    onClick = { searchQuery = "" },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0x333B82F6)
                                    )
                                ) {
                                    Text("Clear Search", color = Color(0xFF3B82F6))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    // Modal Dialog
    if (showModal && selectedUser != null) {
        Dialog(onDismissRequest = { showModal = false }) {
            UserModal(
                user = selectedUser!!,
                mode = modalMode,
                messageText = messageText,
                onMessageTextChange = { messageText = it },
                onSendMessage = { 
                    viewModel.sendMessage(selectedUser!!.id, messageText)
                    messageText = ""
                    showModal = false
                },
                onDismiss = { showModal = false },
                onSwitchMode = { modalMode = if (modalMode == "connect") "profile" else "connect" },
                navController = navController
            )
        }
    }
}

@Composable
fun UserCard(
    user: User,
    currentUser: User?,
    onViewProfile: () -> Unit,
    onConnect: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (currentUser?.id == user.id) 
                Color(0x1AFCD34D) else Color.White.copy(alpha = 0.1f)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // User Avatar
                UserAvatar(
                    user = user,
                    size = 60.dp
                )
                
                // User Info
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = user.displayName ?: "Unknown User",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF3B82F6)
                        )
                        
                        if (currentUser?.id == user.id) {
                            Badge {
                                Text("You", fontSize = 10.sp)
                            }
                        }
                    }
                    
                    if (user.username != null) {
                        Text(
                            text = "@${user.username}",
                            color = Color.White.copy(alpha = 0.7f),
                            fontSize = 14.sp
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // User Details
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                UserDetailRow("Provider", "${getProviderIcon(user.provider)} ${user.provider}")
                UserDetailRow("Last active", formatDate(user.lastLogin))
                UserDetailRow("Member since", formatDate(user.createdAt))
                
                if (user.status != null) {
                    UserDetailRow("Status", user.status)
                }
            }
            
            // About Section
            if (user.about != null) {
                Spacer(modifier = Modifier.height(16.dp))
                Divider(color = Color.White.copy(alpha = 0.2f))
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "\"${user.about}\"",
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 14.sp,
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Action Buttons
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onViewProfile,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0x333B82F6)
                    )
                ) {
                    Text("View Profile", color = Color(0xFF3B82F6))
                }
                
                if (currentUser != null && currentUser.id != user.id) {
                    Button(
                        onClick = onConnect,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0x3310B981)
                        )
                    ) {
                        Text("Connect", color = Color(0xFF10B981))
                    }
                }
            }
        }
    }
}

@Composable
fun UserAvatar(
    user: User,
    size: androidx.compose.ui.unit.Dp
) {
    val colors = mapOf(
        "google" to Color(0xFF4285f4),
        "discord" to Color(0xFF7289da)
    )
    
    val color = colors[user.provider] ?: Color(0xFF60a5fa)
    val initials = user.displayName?.take(2)?.uppercase() ?: "U"
    
    if (user.photoUrl != null) {
        AsyncImage(
            model = user.photoUrl,
            contentDescription = user.displayName,
            modifier = Modifier
                .size(size)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
    } else {
        Box(
            modifier = Modifier
                .size(size)
                .clip(CircleShape)
                .background(color.copy(alpha = 0.4f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = initials,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = (size.value * 0.3).sp
            )
        }
    }
}

@Composable
fun UserDetailRow(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            color = Color.White.copy(alpha = 0.7f),
            fontSize = 14.sp
        )
        Text(
            text = value,
            color = Color.White,
            fontSize = 14.sp
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserModal(
    user: User,
    mode: String,
    messageText: String,
    onMessageTextChange: (String) -> Unit,
    onSendMessage: () -> Unit,
    onDismiss: () -> Unit,
    onSwitchMode: () -> Unit,
    navController: NavController
) {
    Card(
        modifier = Modifier
            .fillMaxWidth(0.9f)
            .wrapContentHeight(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1F2937)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (mode == "connect") "Connect with ${user.displayName}" else "Profile: ${user.displayName}",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF3B82F6)
                )
                
                IconButton(onClick = onDismiss) {
                    Icon(
                        Icons.Default.Close,
                        contentDescription = "Close",
                        tint = Color.White.copy(alpha = 0.6f)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // User Info
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                UserAvatar(user = user, size = 64.dp)
                
                Column {
                    Text(
                        text = user.displayName ?: "Unknown User",
                        color = Color.White,
                        fontWeight = FontWeight.Medium
                    )
                    
                    if (user.username != null) {
                        Text(
                            text = "@${user.username}",
                            color = Color.White.copy(alpha = 0.6f)
                        )
                    }
                    
                    Text(
                        text = "${getProviderIcon(user.provider)} ${user.provider}",
                        color = Color.White.copy(alpha = 0.6f),
                        fontSize = 14.sp
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            if (mode == "connect") {
                // Connect Mode - Message Sending
                Text(
                    text = "Send a Message",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                OutlinedTextField(
                    value = messageText,
                    onValueChange = onMessageTextChange,
                    placeholder = { Text("Type your message...") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        focusedBorderColor = Color(0xFF3B82F6),
                        unfocusedBorderColor = Color.White.copy(alpha = 0.2f),
                        textColor = Color.White,
                        placeholderColor = Color.White.copy(alpha = 0.5f)
                    )
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                Button(
                    onClick = onSendMessage,
                    modifier = Modifier.fillMaxWidth(),
                    enabled = messageText.trim().isNotEmpty(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF3B82F6)
                    )
                ) {
                    Text("✈️ Send Message")
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            onDismiss()
                            navController.navigate("profile/${user.id}")
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0x3310B981)
                        )
                    ) {
                        Text("View Full Profile", color = Color(0xFF10B981))
                    }
                    
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Cancel", color = Color.White.copy(alpha = 0.7f))
                    }
                }
            } else {
                // Profile Mode
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    UserDetailRow("Member since:", formatDate(user.createdAt))
                    UserDetailRow("Last active:", formatDate(user.lastLogin))
                    
                    if (user.status != null) {
                        UserDetailRow("Status:", user.status)
                    }
                }
                
                if (user.about != null) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Divider(color = Color.White.copy(alpha = 0.2f))
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Text(
                        text = "About:",
                        color = Color.White.copy(alpha = 0.7f)
                    )
                    Text(
                        text = "\"${user.about}\"",
                        color = Color.White,
                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                    )
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = onSwitchMode,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0x3310B981)
                        )
                    ) {
                        Text("Connect", color = Color(0xFF10B981))
                    }
                    
                    Button(
                        onClick = {
                            onDismiss()
                            navController.navigate("profile/${user.id}")
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0x333B82F6)
                        )
                    ) {
                        Text("Full Profile", color = Color(0xFF3B82F6))
                    }
                    
                    OutlinedButton(
                        onClick = onDismiss
                    ) {
                        Text("Close", color = Color.White.copy(alpha = 0.7f))
                    }
                }
            }
        }
    }
}

fun getProviderIcon(provider: String): String {
    return when (provider) {
        "google" -> "🔍"
        "discord" -> "🎮"
        else -> "👤"
    }
}

fun formatDate(dateString: String?): String {
    if (dateString == null) return "Unknown"
    // Implement actual date formatting logic here
    return dateString // Simplified for now
}

data class User(
    val id: Int,
    val displayName: String?,
    val username: String?,
    val photoUrl: String?,
    val provider: String,
    val lastLogin: String?,
    val createdAt: String,
    val status: String?,
    val about: String?
)