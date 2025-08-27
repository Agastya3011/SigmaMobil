// ui/posts/TopPosts.kt
package com.sigmasocial.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
import kotlin.math.max

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopPostsScreen(
    navController: NavController,
    viewModel: TopPostsViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var metric by remember { mutableStateOf("popularity") }
    var range by remember { mutableStateOf("all") }
    var autoRefresh by remember { mutableStateOf(true) }
    
    val metrics = listOf(
        "popularity" to "Popularity score",
        "likes" to "Likes",
        "views" to "Views",
        "comments" to "Comments",
        "rating" to "Average Rating"
    )
    
    val ranges = listOf(
        "now" to "Now",
        "1h" to "Last 1 hour",
        "24h" to "Last 24 hours",
        "7d" to "Last 7 days",
        "all" to "All time"
    )
    
    // Auto-refresh effect
    LaunchedEffect(autoRefresh) {
        if (autoRefresh) {
            while (true) {
                delay(30000) // 30 seconds
                viewModel.refreshPosts()
            }
        }
    }
    
    LaunchedEffect(Unit) {
        viewModel.loadPosts()
    }
    
    LaunchedEffect(metric, range) {
        viewModel.filterAndSortPosts(metric, range)
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Header
        Text(
            text = "Explore Top Posts",
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFFCD34D),
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        Column(
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text(
                text = "Live digest of what's resonating across the monastery right now.",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 16.sp
            )
            
            if (uiState.lastUpdate != null) {
                Text(
                    text = "Last updated: ${uiState.lastUpdate}",
                    color = Color.White.copy(alpha = 0.6f),
                    fontSize = 14.sp
                )
            }
        }
        
        // Error Display
        if (uiState.error != null) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0x1AEF4444)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "⚠️ Error loading posts:",
                        color = Color(0xFFEF4444),
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = uiState.error,
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 14.sp
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Button(
                        onClick = { viewModel.loadPosts() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0x33EF4444)
                        )
                    ) {
                        Text("Try Again", color = Color(0xFFEF4444))
                    }
                }
            }
        }
        
        // Controls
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
                    // Sort By
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Sort by",
                            color = Color.White.copy(alpha = 0.8f),
                            fontSize = 14.sp
                        )
                        
                        var sortExpanded by remember { mutableStateOf(false) }
                        
                        ExposedDropdownMenuBox(
                            expanded = sortExpanded,
                            onExpandedChange = { sortExpanded = !sortExpanded }
                        ) {
                            OutlinedTextField(
                                value = metrics.find { it.first == metric }?.second ?: "Popularity score",
                                onValueChange = { },
                                readOnly = true,
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = sortExpanded)
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .menuAnchor(),
                                colors = TextFieldDefaults.outlinedTextFieldColors(
                                    focusedBorderColor = Color(0xFF3B82F6),
                                    unfocusedBorderColor = Color(0xFF3B82F6).copy(alpha = 0.3f),
                                    textColor = Color.White
                                )
                            )
                            
                            ExposedDropdownMenu(
                                expanded = sortExpanded,
                                onDismissRequest = { sortExpanded = false }
                            ) {
                                metrics.forEach { (value, label) ->
                                    DropdownMenuItem(
                                        text = { Text(label) },
                                        onClick = {
                                            metric = value
                                            sortExpanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }
                    
                    // Time Range
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Time range",
                            color = Color.White.copy(alpha = 0.8f),
                            fontSize = 14.sp
                        )
                        
                        var rangeExpanded by remember { mutableStateOf(false) }
                        
                        ExposedDropdownMenuBox(
                            expanded = rangeExpanded,
                            onExpandedChange = { rangeExpanded = !rangeExpanded }
                        ) {
                            OutlinedTextField(
                                value = ranges.find { it.first == range }?.second ?: "All time",
                                onValueChange = { },
                                readOnly = true,
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = rangeExpanded)
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .menuAnchor(),
                                colors = TextFieldDefaults.outlinedTextFieldColors(
                                    focusedBorderColor = Color(0xFF3B82F6),
                                    unfocusedBorderColor = Color(0xFF3B82F6).copy(alpha = 0.3f),
                                    textColor = Color.White
                                )
                            )
                            
                            ExposedDropdownMenu(
                                expanded = rangeExpanded,
                                onDismissRequest = { rangeExpanded = false }
                            ) {
                                ranges.forEach { (value, label) ->
                                    DropdownMenuItem(
                                        text = { Text(label) },
                                        onClick = {
                                            range = value
                                            rangeExpanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }
                    
                    // Auto-refresh Toggle
                    Column {
                        Spacer(modifier = Modifier.height(14.dp))
                        
                        Button(
                            onClick = { autoRefresh = !autoRefresh },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.White.copy(alpha = 0.1f)
                            )
                        ) {
                            Text(
                                text = if (autoRefresh) "🔄 Auto-refresh: On" else "⏸️ Auto-refresh: Off",
                                color = Color.White,
                                fontSize = 14.sp
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                // Stats
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Text(
                        text = "Total posts: ${uiState.totalPosts}",
                        color = Color.White.copy(alpha = 0.7f),
                        fontSize = 14.sp
                    )
                    Text(
                        text = "Filtered: ${uiState.filteredPosts}",
                        color = Color.White.copy(alpha = 0.7f),
                        fontSize = 14.sp
                    )
                    Text(
                        text = "Showing: ${uiState.rankedPosts.size}",
                        color = Color.White.copy(alpha = 0.7f),
                        fontSize = 14.sp
                    )
                }
            }
        }
        
        // Loading State
        if (uiState.isLoading && uiState.rankedPosts.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator(color = Color(0xFFFCD34D))
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Loading posts...", color = Color.White.copy(alpha = 0.8f))
                }
            }
        }
        
        // Posts List
        if (uiState.rankedPosts.isNotEmpty()) {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(uiState.rankedPosts.take(20)) { (post, index) ->
                    TopPostCard(
                        post = post,
                        rank = index + 1,
                        onViewPost = { navController.navigate("post/${post.id}") },
                        onViewAuthor = { navController.navigate("profile/${post.authorId}") }
                    )
                }
            }
        } else if (!uiState.isLoading && uiState.error == null) {
            // Empty State
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.1f)
                )
            ) {
                Column(
                    modifier = Modifier.padding(48.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("🔭", fontSize = 64.sp)
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Text(
                        text = "No posts found",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White.copy(alpha = 0.7f)
                    )
                    
                    Text(
                        text = if (uiState.error != null) {
                            "There was an error loading posts. Please try refreshing."
                        } else if (range == "all") {
                            "No posts have been created yet."
                        } else {
                            "No posts found in the selected time range."
                        },
                        color = Color.White.copy(alpha = 0.5f),
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                    
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { viewModel.loadPosts() },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0x333B82F6)
                            )
                        ) {
                            Text("Refresh Posts", color = Color(0xFF3B82F6))
                        }
                        
                        if (range != "all") {
                            Button(
                                onClick = { range = "all" },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0x33FCD34D)
                                )
                            ) {
                                Text("Show All Time", color = Color(0xFFFCD34D))
                            }
                        }
                    }
                }
            }
        }
        
        // Manual Refresh Button
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = { viewModel.refreshPosts() },
                enabled = !uiState.isLoading,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White.copy(alpha = 0.1f)
                ),
                modifier = Modifier.padding(top = 16.dp)
            ) {
                if (uiState.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(16.dp),
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Refreshing...")
                } else {
                    Text("🔄 Refresh Posts")
                }
            }
        }
    }
}

@Composable
fun TopPostCard(
    post: PostWithStats,
    rank: Int,
    onViewPost: () -> Unit,
    onViewAuthor: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.1f)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            // Header with rank
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "#$rank",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFFCD34D)
                    )
                    
                    Column {
                        Text(
                            text = post.title,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF3B82F6)
                        )
                        
                        Text(
                            text = "by ${post.authorName} • ${formatTimeAgo(post.createdAt)}",
                            color = Color.White.copy(alpha = 0.7f),
                            fontSize = 14.sp
                        )
                    }
                }
                
                Text(
                    text = "Popularity: ${computePopularity(post).toInt()}",
                    color = Color(0xFFFCD34D),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp
                )
            }
            
            // Content Preview
            if (post.content.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))
                
                Text(
                    text = if (post.content.length > 200) 
                        post.content.take(200) + "..." 
                    else post.content,
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 14.sp,
                    maxLines = 2
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Stats Grid
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                PostStatColumn("Likes", "${post.stats.likes}", Color(0xFF3B82F6))
                PostStatColumn("Views", "${post.stats.views}", Color(0xFF8B5CF6))
                PostStatColumn("Comments", "${post.stats.comments}", Color(0xFF10B981))
                PostStatColumn("Rating", "${post.stats.avgRating}", Color(0xFFFCD34D))
                PostStatColumn("Reviews", "${post.stats.ratingCount}", Color(0xFFF97316))
                PostStatColumn("Dislikes", "${post.stats.dislikes}", Color(0xFFEF4444))
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
            ) {
                Button(
                    onClick = onViewPost,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF3B82F6)
                    )
                ) {
                    Text("View Post")
                }
                
                if (post.authorName.isNotEmpty()) {
                    Button(
                        onClick = onViewAuthor,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0x808B5CF6)
                        )
                    ) {
                        Text("View Author")
                    }
                }
            }
        }
    }
}

@Composable
fun PostStatColumn(
    label: String,
    value: String,
    color: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            color = color,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp
        )
        Text(
            text = label,
            color = Color.White.copy(alpha = 0.6f),
            fontSize = 12.sp
        )
    }
}

fun computePopularity(post: PostWithStats): Double {
    val ageMin = (System.currentTimeMillis() - parseDate(post.createdAt)) / 60000.0
    val recencyBoost = max(0.8, 1.2 - ageMin / 120) // fades after ~2h
    val stats = post.stats
    val score = ((stats.views * 0.002) + 
                 (stats.comments * 0.6) + 
                 (stats.likes * 0.9)) * recencyBoost +
                ((stats.avgRating) * 10)
    return max(0.0, score)
}

fun formatTimeAgo(dateString: String): String {
    val diffMs = System.currentTimeMillis() - parseDate(dateString)
    val diffMins = (diffMs / 60000).toInt()
    val diffHours = (diffMs / 3600000).toInt()
    val diffDays = (diffMs / 86400000).toInt()
    
    return when {
        diffMins < 1 -> "Just now"
        diffMins < 60 -> "${diffMins}m ago"
        diffHours < 24 -> "${diffHours}h ago"
        else -> "${diffDays}d ago"
    }
}

fun parseDate(dateString: String): Long {
    // Simplified date parsing - implement proper parsing
    return System.currentTimeMillis() - 3600000 // 1 hour ago default
}

data class PostWithStats(
    val id: Int,
    val title: String,
    val content: String,
    val authorName: String,
    val authorId: Int,
    val createdAt: String,
    val stats: PostStats
)