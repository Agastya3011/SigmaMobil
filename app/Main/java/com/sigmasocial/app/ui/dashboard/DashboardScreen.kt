// ui/dashboard/Dashboard.kt
package com.sigmaelite.ui.dashboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    navController: NavController,
    viewModel: DashboardViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var searchQuery by remember { mutableStateOf("") }
    var searchType by remember { mutableStateOf("Post") }
    var showLeftMenu by remember { mutableStateOf(false) }
    var showProfileMenu by remember { mutableStateOf(false) }
    
    val trendingPosts = remember {
        listOf(
            TrendingPost(
                id = 1,
                title = "The Future of Digital Truth Verification",
                author = "Athena",
                community = "Philosophy",
                upvotes = 247,
                comments = 34,
                time = "2 hours ago"
            ),
            TrendingPost(
                id = 2,
                title = "Building Better Community Standards", 
                author = "Orion",
                community = "Community",
                upvotes = 189,
                comments = 28,
                time = "4 hours ago"
            ),
            TrendingPost(
                id = 3,
                title = "The Art of Constructive Discourse",
                author = "Luna",
                community = "Discussion",
                upvotes = 156,
                comments = 19,
                time = "6 hours ago"
            )
        )
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Menu Button
                        IconButton(onClick = { showLeftMenu = !showLeftMenu }) {
                            Icon(
                                Icons.Default.Menu,
                                contentDescription = "Menu",
                                tint = Color.White
                            )
                        }
                        
                        // App Title
                        Text(
                            text = "Σ Elite",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                },
                actions = {
                    // Search Bar
                    Row(
                        modifier = Modifier.weight(1f).padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        DropdownMenu(
                            expanded = false,
                            onDismissRequest = { }
                        ) {
                            listOf("User", "Community", "Post", "Comment").forEach { type ->
                                DropdownMenuItem(
                                    onClick = { searchType = type },
                                    text = { Text(type) }
                                )
                            }
                        }
                        
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = { Text("Search for ${searchType.lowercase()}...") },
                            modifier = Modifier.weight(1f),
                            colors = TextFieldDefaults.outlinedTextFieldColors(
                                focusedBorderColor = Color(0xFF3B82F6),
                                unfocusedBorderColor = Color.White.copy(alpha = 0.3f),
                                textColor = Color.White
                            )
                        )
                        
                        Button(
                            onClick = { viewModel.search(searchQuery, searchType) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF3B82F6)
                            )
                        ) {
                            Text("Search")
                        }
                    }
                    
                    // Notifications
                    IconButton(onClick = { }) {
                        BadgedBox(
                            badge = {
                                Badge {
                                    Text("3")
                                }
                            }
                        ) {
                            Icon(
                                Icons.Default.Notifications,
                                contentDescription = "Notifications",
                                tint = Color.White
                            )
                        }
                    }
                    
                    // Messages
                    IconButton(onClick = { navController.navigate("messages") }) {
                        Icon(
                            Icons.Default.Message,
                            contentDescription = "Messages", 
                            tint = Color.White
                        )
                    }
                    
                    // Profile
                    Box {
                        IconButton(onClick = { showProfileMenu = !showProfileMenu }) {
                            AsyncImage(
                                model = uiState.user?.photoUrl,
                                contentDescription = "Profile",
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape),
                                contentScale = ContentScale.Crop
                            )
                        }
                        
                        DropdownMenu(
                            expanded = showProfileMenu,
                            onDismissRequest = { showProfileMenu = false }
                        ) {
                            DropdownMenuItem(
                                onClick = { 
                                    navController.navigate("profile")
                                    showProfileMenu = false
                                },
                                text = { Text("Profile Settings") }
                            )
                            DropdownMenuItem(
                                onClick = { 
                                    viewModel.logout()
                                    navController.navigate("auth")
                                    showProfileMenu = false
                                },
                                text = { Text("Logout") }
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black.copy(alpha = 0.2f)
                )
            )
        },
        navigationRail = if (showLeftMenu) {
            {
                NavigationRail(
                    containerColor = Color.Black.copy(alpha = 0.2f)
                ) {
                    NavigationRailItem(
                        selected = false,
                        onClick = { navController.navigate("home") },
                        icon = { Icon(Icons.Default.Home, "Home") },
                        label = { Text("Home") }
                    )
                    NavigationRailItem(
                        selected = false,
                        onClick = { navController.navigate("top") },
                        icon = { Icon(Icons.Default.TrendingUp, "Top Posts") },
                        label = { Text("Top Posts") }
                    )
                    NavigationRailItem(
                        selected = false,
                        onClick = { navController.navigate("findpeople") },
                        icon = { Icon(Icons.Default.People, "Find People") },
                        label = { Text("Find People") }
                    )
                    NavigationRailItem(
                        selected = false,
                        onClick = { },
                        icon = { Icon(Icons.Default.Group, "Communities") },
                        label = { Text("Communities") }
                    )
                }
            }
        } else null
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text(
                text = "Trending Posts",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFCD34D),
                modifier = Modifier.padding(bottom = 16.dp)
            )
            
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(trendingPosts) { post ->
                    TrendingPostCard(
                        post = post,
                        onPostClick = { navController.navigate("post/${post.id}") }
                    )
                }
            }
        }
    }
}

@Composable
fun TrendingPostCard(
    post: TrendingPost,
    onPostClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onPostClick() },
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.1f)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = post.title,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            
            Text(
                text = "r/${post.community} • Posted by u/${post.author} • ${post.time}",
                fontSize = 14.sp,
                color = Color(0xFF3B82F6),
                modifier = Modifier.padding(vertical = 8.dp)
            )
            
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        Icons.Default.ArrowUpward,
                        contentDescription = "Upvotes",
                        tint = Color.White.copy(alpha = 0.7f),
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "${post.upvotes}",
                        color = Color.White.copy(alpha = 0.7f),
                        fontSize = 14.sp
                    )
                }
                
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        Icons.Default.Comment,
                        contentDescription = "Comments",
                        tint = Color.White.copy(alpha = 0.7f),
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "${post.comments} comments",
                        color = Color.White.copy(alpha = 0.7f),
                        fontSize = 14.sp
                    )
                }
                
                Spacer(modifier = Modifier.weight(1f))
                
                TextButton(onClick = { }) {
                    Text("Share", color = Color.White.copy(alpha = 0.7f))
                }
                
                TextButton(onClick = { }) {
                    Text("Save", color = Color.White.copy(alpha = 0.7f))
                }
            }
        }
    }
}

data class TrendingPost(
    val id: Int,
    val title: String,
    val author: String,
    val community: String,
    val upvotes: Int,
    val comments: Int,
    val time: String
)