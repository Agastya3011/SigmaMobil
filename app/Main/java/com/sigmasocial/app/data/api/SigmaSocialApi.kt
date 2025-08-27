package com.sigmasocial.app.data.api

import com.sigmasocial.app.data.model.*
import retrofit2.Response
import retrofit2.http.*

interface SigmaSocialApi {
    
    // Posts
    @GET("api/posts")
    suspend fun getPosts(
        @Query("sort") sort: String = "new"
    ): Response<PostsResponse>
    
    @POST("api/posts")
    suspend fun createPost(
        @Body request: CreatePostRequest
    ): Response<ApiResponse<Post>>
    
    @GET("api/posts/{id}")
    suspend fun getPost(
        @Path("id") postId: String
    ): Response<ApiResponse<Post>>
    
    @POST("api/posts/{id}/vote")
    suspend fun votePost(
        @Path("id") postId: String,
        @Body request: VoteRequest
    ): Response<ApiResponse<Post>>
    
    @POST("api/posts/{id}/rate")
    suspend fun ratePost(
        @Path("id") postId: String,
        @Body request: RateRequest
    ): Response<ApiResponse<Post>>
    
    // Users
    @GET("api/users/me")
    suspend fun getCurrentUser(): Response<UserResponse>
    
    @PUT("api/users/me")
    suspend fun updateUser(
        @Body request: UpdateUserRequest
    ): Response<UserResponse>
    
    @GET("api/users")
    suspend fun getAllUsers(): Response<ApiResponse<List<User>>>
    
    @GET("api/users/{id}")
    suspend fun getUserById(
        @Path("id") userId: String
    ): Response<UserResponse>
    
    @GET("api/users/me/communities")
    suspend fun getUserCommunities(): Response<CommunitiesResponse>
    
    // Messages
    @GET("api/conversations")
    suspend fun getConversations(): Response<ConversationsResponse>
    
    @GET("api/conversations/{id}/messages")
    suspend fun getMessages(
        @Path("id") conversationId: String
    ): Response<ApiResponse<List<Message>>>
    
    @POST("api/messages")
    suspend fun sendMessage(
        @Body request: SendMessageRequest
    ): Response<ApiResponse<Message>>
    
    @POST("api/conversations/direct")
    suspend fun createDirectConversation(
        @Body request: CreateConversationRequest
    ): Response<ApiResponse<Conversation>>
    
    // Communities
    @GET("api/communities")
    suspend fun getCommunities(): Response<CommunitiesResponse>
    
    @GET("api/communities/{slug}")
    suspend fun getCommunity(
        @Path("slug") slug: String
    ): Response<ApiResponse<Community>>
    
    @POST("api/communities")
    suspend fun createCommunity(
        @Body request: CreateCommunityRequest
    ): Response<ApiResponse<Community>>
    
    // Comments
    @GET("api/posts/{id}/comments")
    suspend fun getComments(
        @Path("id") postId: String
    ): Response<ApiResponse<List<Comment>>>
    
    @POST("api/posts/{id}/comments")
    suspend fun addComment(
        @Path("id") postId: String,
        @Body request: AddCommentRequest
    ): Response<ApiResponse<Comment>>
    
    @POST("api/comments/{id}/vote")
    suspend fun voteComment(
        @Path("id") commentId: String,
        @Body request: VoteRequest
    ): Response<ApiResponse<VoteResponse>>
    
    // Auth
    @POST("api/auth/google")
    suspend fun authenticateGoogle(
        @Body request: GoogleAuthRequest
    ): Response<UserResponse>
    
    @POST("api/auth/discord")
    suspend fun authenticateDiscord(
        @Body request: DiscordAuthRequest
    ): Response<UserResponse>
    
    @POST("api/logout")
    suspend fun logout(): Response<ApiResponse<Unit>>
}

// Request/Response Models
data class CreatePostRequest(
    val title: String,
    val content: String,
    val community_slug: String? = null
)

data class VoteRequest(
    val value: Int // 1 for upvote, -1 for downvote
)

data class RateRequest(
    val rating: Int // 1-5
)

data class UpdateUserRequest(
    val display_name: String,
    val username: String?,
    val about: String?,
    val status: String?
)

data class SendMessageRequest(
    val conversation_id: String,
    val content: String
)

data class CreateConversationRequest(
    val recipient_id: String
)

data class CreateCommunityRequest(
    val name: String,
    val slug: String,
    val description: String?,
    val visibility: String = "public"
)

data class AddCommentRequest(
    val text: String
)

data class GoogleAuthRequest(
    val code: String
)

data class DiscordAuthRequest(
    val access_token: String
)

data class VoteResponse(
    val score: Int
)
