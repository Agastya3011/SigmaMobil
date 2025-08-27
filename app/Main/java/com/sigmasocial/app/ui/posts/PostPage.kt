// ui/posts/PostPage.kt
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
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostPage(
    navController: NavController,
    postId: String,
    viewModel: PostPageViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var commentText by remember { mutableStateOf("") }
    var myRating by remember { mutableStateOf(0) }
    
    LaunchedEffect(postId) {
        viewModel.loadPost(postId.toInt())
        viewModel.loadComments(postId.toInt())
    }
    
    if (uiState.isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = Color.White)
        }
        return
    }
    
    val post = uiState.post
    if (post == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Post not found", color = Color.White)
        }
        return
    }
    
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            // Post Header
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.1f)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp)
                ) {
                    Text(
                        text = post.title,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Text(
                        text = "by ${post.authorName} • ${formatDate(post.createdAt)}",
                        color = Color.White.copy(alpha = 0.6f),
                        fontSize = 14.sp
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Text(
                        text = post.content,
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 16.sp,
                        lineHeight = 24.sp
                    )
                }
            }
        }
        
        item {
            // Post Stats
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.1f)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    PostStatButton(
                        icon = Icons.Default.ThumbUp,
                        count = post.stats.likes,
                        label = "👍",
                        onClick = { viewModel.votePost(postId.toInt(), 1) }
                    )
                    
                    PostStatButton(
                        icon = Icons.Default.ThumbDown,
                        count = post.stats.dislikes,
                        label = "👎",
                        onClick = { viewModel.votePost(postId.toInt(), -1) }
                    )
                    
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text("⭐", fontSize = 16.sp)
                        Text(
                            text = "${post.stats.avgRating} (${post.stats.ratingCount})",
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                    
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text("👁️", fontSize = 16.sp)
                        Text(
                            text = "${post.stats.views}",
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                    
                    Spacer(modifier = Modifier.weight(1f))
                    
                    TextButton(
                        onClick = { /* Navigate to analytics */ }
                    ) {
                        Text("… analytics", color = Color.White.copy(alpha = 0.8f))
                    }
                }
            }
        }
        
        item {
            // Rating Section
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.1f)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Rate this post:",
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 16.sp
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        (1..5).forEach { star ->
                            TextButton(
                                onClick = { myRating = star }
                            ) {
                                Text(
                                    text = "⭐",
                                    fontSize = 24.sp,
                                    color = if (myRating >= star) 
                                        Color(0xFFFCD34D) else Color.White.copy(alpha = 0.4f)
                                )
                            }
                        }
                        
                        Spacer(modifier = Modifier.width(16.dp))
                        
                        Button(
                            onClick = {
                                if (myRating > 0) {
                                    viewModel.ratePost(postId.toInt(), myRating)
                                    myRating = 0
                                }
                            },
                            enabled = myRating > 0,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF3B82F6)
                            )
                        ) {
                            Text("Submit")
                        }
                    }
                }
            }
        }
        
        item {
            // Comments Section Header
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.1f)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Comments (${uiState.comments.size})",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                    
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    // Add Comment
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = commentText,
                            onValueChange = { commentText = it },
                            placeholder = { Text("Write a thoughtful comment…") },
                            modifier = Modifier.weight(1f),
                            colors = TextFieldDefaults.outlinedTextFieldColors(
                                focusedBorderColor = Color(0xFF3B82F6),
                                unfocusedBorderColor = Color.White.copy(alpha = 0.2f),
                                textColor = Color.White,
                                placeholderColor = Color.White.copy(alpha = 0.5f)
                            )
                        )
                        
                        Button(
                            onClick = {
                                if (commentText.trim().isNotEmpty()) {
                                    viewModel.addComment(postId.toInt(), commentText.trim())
                                    commentText = ""
                                }
                            },
                            enabled = commentText.trim().isNotEmpty(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF3B82F6)
                            )
                        ) {
                            Text("Comment")
                        }
                    }
                }
            }
        }
        
        // Comments List
        items(uiState.comments) { comment ->
            CommentCard(
                comment = comment,
                onVote = { commentId, value ->
                    viewModel.voteComment(commentId, value)
                }
            )
        }
    }
}

@Composable
fun PostStatButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    count: Int,
    label: String,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.White.copy(alpha = 0.1f)
        ),
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(label, fontSize = 16.sp)
            Text("$count", color = Color.White)
        }
    }
}

@Composable
fun CommentCard(
    comment: Comment,
    onVote: (Int, Int) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.1f)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "${comment.authorName} • ${formatDate(comment.createdAt)}",
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 14.sp
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = comment.text,
                color = Color.White,
                fontSize = 16.sp
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            CommentVotes(
                commentId = comment.id,
                score = comment.score,
                onVote = onVote
            )
        }
    }
}

@Composable
fun CommentVotes(
    commentId: Int,
    score: Int,
    onVote: (Int, Int) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            onClick = { onVote(commentId, 1) },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White.copy(alpha = 0.1f)
            ),
            contentPadding = PaddingValues(8.dp)
        ) {
            Text("▲", color = Color.White.copy(alpha = 0.8f))
        }
        
        Text(
            text = "$score",
            color = Color.White.copy(alpha = 0.8f),
            fontSize = 14.sp
        )
        
        Button(
            onClick = { onVote(commentId, -1) },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White.copy(alpha = 0.1f)
            ),
            contentPadding = PaddingValues(8.dp)
        ) {
            Text("▼", color = Color.White.copy(alpha = 0.8f))
        }
    }
}

fun formatDate(dateString: String): String {
    return try {
        val date = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault()).parse(dateString)
        SimpleDateFormat("MMM dd, yyyy 'at' HH:mm", Locale.getDefault()).format(date ?: Date())
    } catch (e: Exception) {
        dateString
    }
}

data class Post(
    val id: Int,
    val title: String,
    val content: String,
    val authorName: String,
    val createdAt: String,
    val stats: PostStats
)

data class PostStats(
    val likes: Int,
    val dislikes: Int,
    val views: Int,
    val avgRating: Double,
    val ratingCount: Int
)

data class Comment(
    val id: Int,
    val text: String,
    val authorName: String,
    val createdAt: String,
    val score: Int
)