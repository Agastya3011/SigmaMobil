package com.sigmasocial.app.data.model

data class ApiResponse<T>(
    val success: Boolean,
    val data: T?,
    val error: String?,
    val message: String?
)

data class PostsResponse(val posts: List<Post>)
data class UserResponse(val user: User)
data class ConversationsResponse(val conversations: List<Conversation>)
data class CommunitiesResponse(val communities: List<Community>)
