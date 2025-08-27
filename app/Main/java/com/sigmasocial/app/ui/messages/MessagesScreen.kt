// ui/messages/MessagesPage.kt
package com.sigmaelite.ui.messages

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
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
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MessagesPage(
    navController: NavController,
    conversationId: String? = null,
    viewModel: MessagesViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var newMessage by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    
    LaunchedEffect(Unit) {
        viewModel.fetchConversations()
    }
    
    LaunchedEffect(conversationId) {
        if (conversationId != null) {
            val conversation = uiState.conversations.find { it.id == conversationId.toInt() }
            if (conversation != null) {
                viewModel.selectConversation(conversation)
                viewModel.fetchMessages(conversationId.toInt())
            }
        }
    }
    
    // Auto-scroll to bottom when new messages arrive
    LaunchedEffect(uiState.messages.size) {
        if (uiState.messages.isNotEmpty()) {
            listState.animateScrollToItem(uiState.messages.size - 1)
        }
    }
    
    Row(
        modifier = Modifier.fillMaxSize()
    ) {
        // Conversations List
        Card(
            modifier = Modifier
                .width(320.dp)
                .fillMaxHeight(),
            colors = CardDefaults.cardColors(
                containerColor = Color.Black.copy(alpha = 0.5f)
            ),
            shape = RoundedCornerShape(topEnd = 12.dp, bottomEnd = 12.dp)
        ) {
            Column {
                // Header
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Messages",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                }
                
                Divider(color = Color.White.copy(alpha = 0.2f))
                
                // Conversations List
                LazyColumn(
                    modifier = Modifier.fillMaxHeight()
                ) {
                    items(uiState.conversations) { conversation ->
                        ConversationItem(
                            conversation = conversation,
                            isSelected = uiState.selectedConversation?.id == conversation.id,
                            currentUserId = uiState.currentUser?.id,
                            onClick = {
                                viewModel.selectConversation(conversation)
                                viewModel.fetchMessages(conversation.id)
                            }
                        )
                    }
                }
            }
        }
        
        // Messages View
        Box(
            modifier = Modifier
                .fillMaxSize()
        ) {
            if (uiState.selectedConversation != null) {
                Column(
                    modifier = Modifier.fillMaxSize()
                ) {
                    // Chat Header
                    val otherUser = uiState.selectedConversation.participants
                        ?.find { it.id != uiState.currentUser?.id }
                    
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.Black.copy(alpha = 0.5f)
                        ),
                        shape = RoundedCornerShape(bottomStart = 12.dp, bottomEnd = 12.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            UserAvatar(
                                user = otherUser,
                                size = 40.dp
                            )
                            
                            Column {
                                Text(
                                    text = otherUser?.displayName ?: "Unknown User",
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color.White
                                )
                                Text(
                                    text = "Online",
                                    fontSize = 14.sp,
                                    color = Color.White.copy(alpha = 0.6f)
                                )
                            }
                        }
                    }
                    
                    // Messages
                    LazyColumn(
                        modifier = Modifier
                            .weight(1f)
                            .padding(16.dp),
                        state = listState,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(uiState.messages) { message ->
                            MessageBubble(
                                message = message,
                                isFromCurrentUser = message.senderId == uiState.currentUser?.id
                            )
                        }
                    }
                    
                    // Message Input
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.Black.copy(alpha = 0.3f)
                        ),
                        shape = RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = newMessage,
                                onValueChange = { newMessage = it },
                                placeholder = { Text("Type a message...") },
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
                                    if (newMessage.trim().isNotEmpty()) {
                                        viewModel.sendMessage(newMessage.trim())
                                        newMessage = ""
                                    }
                                },
                                enabled = newMessage.trim().isNotEmpty(),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF3B82F6)
                                )
                            ) {
                                Icon(
                                    Icons.Default.Send,
                                    contentDescription = "Send",
                                    tint = Color.White
                                )
                            }
                        }
                    }
                }
            } else {
                // No conversation selected
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Select a conversation to start messaging",
                        color = Color.White.copy(alpha = 0.5f),
                        fontSize = 18.sp
                    )
                }
            }
        }
    }
}

@Composable
fun ConversationItem(
    conversation: Conversation,
    isSelected: Boolean,
    currentUserId: Int?,
    onClick: () -> Unit
) {
    val otherUser = conversation.participants?.find { it.id != currentUserId }
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) 
                Color(0xFF3B82F6).copy(alpha = 0.2f) 
            else Color.Transparent
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            UserAvatar(
                user = otherUser,
                size = 40.dp
            )
            
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = otherUser?.displayName ?: "Unknown User",
                    color = Color.White,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1
                )
                
                Text(
                    text = conversation.lastMessage ?: "No messages yet",
                    color = Color.White.copy(alpha = 0.6f),
                    fontSize = 14.sp,
                    maxLines = 1
                )
            }
            
            if (conversation.updatedAt != null) {
                Text(
                    text = formatTime(conversation.updatedAt),
                    color = Color.White.copy(alpha = 0.5f),
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun MessageBubble(
    message: Message,
    isFromCurrentUser: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isFromCurrentUser) 
            Arrangement.End else Arrangement.Start
    ) {
        Card(
            modifier = Modifier.widthIn(max = 280.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (isFromCurrentUser) 
                    Color(0xFF3B82F6) else Color.White.copy(alpha = 0.1f)
            ),
            shape = RoundedCornerShape(
                topStart = 16.dp,
                topEnd = 16.dp,
                bottomStart = if (isFromCurrentUser) 16.dp else 4.dp,
                bottomEnd = if (isFromCurrentUser) 4.dp else 16.dp
            )
        ) {
            Column(
                modifier = Modifier.padding(12.dp)
            ) {
                Text(
                    text = message.content,
                    color = Color.White
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Text(
                    text = formatTime(message.createdAt),
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun UserAvatar(
    user: User?,
    size: androidx.compose.ui.unit.Dp
) {
    if (user?.photoUrl != null) {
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
                .background(Color(0xFF3B82F6).copy(alpha = 0.3f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = user?.displayName?.take(2)?.uppercase() ?: "U",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = (size.value * 0.3).sp
            )
        }
    }
}

fun formatTime(dateString: String): String {
    return try {
        val date = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault()).parse(dateString)
        SimpleDateFormat("HH:mm", Locale.getDefault()).format(date ?: Date())
    } catch (e: Exception) {
        dateString
    }
}

data class Conversation(
    val id: Int,
    val participants: List<User>?,
    val lastMessage: String?,
    val updatedAt: String?
)

data class Message(
    val id: Int,
    val senderId: Int,
    val content: String,
    val createdAt: String
)