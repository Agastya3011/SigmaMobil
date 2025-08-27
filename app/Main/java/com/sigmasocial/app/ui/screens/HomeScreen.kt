// HomeScreen.kt
package com.sigmasocial.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.sigmasocial.app.ui.components.PostCard
import com.sigmasocial.app.ui.components.FriendsSection
import com.sigmasocial.app.viewmodel.HomeViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel()
) {
    val posts by viewModel.posts.collectAsState()
    val friends by viewModel.friends.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5)),
        verticalArrangement = Arrangement.spacedBy(0.dp)
    ) {
        // Friends section (like in the image)
        item {
            FriendsSection(
                friends = friends,
                onFriendClick = { friendId ->
                    navController.navigate("profile/$friendId")
                }
            )
        }
        
        // Posts section
        items(posts) { post ->
            PostCard(
                post = post,
                onLikeClick = { viewModel.toggleLike(post.id) },
                onShareClick = { viewModel.sharePost(post.id) },
                onMoreClick = { /* Handle more options */ }
            )
        }
        
        // Loading indicator
        if (isLoading) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
        }
    }
}
