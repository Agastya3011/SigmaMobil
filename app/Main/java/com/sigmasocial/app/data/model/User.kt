package com.sigmasocial.app.data.model

data class User(
    val id: String,
    val provider: String,
    val providerUserId: String,
    val displayName: String,
    val username: String?,
    val email: String?,
    val photoUrl: String?,
    val status: String?,
    val about: String?,
    val lastLogin: Long?,
    val createdAt: Long,
    val updatedAt: Long
)
data class User(
    val id: Int,
    val provider: String?,
    val provider_user_id: String?,
    val display_name: String?,
    val username: String?,
    val email: String?,
    val photo_url: String?,
    val status: String?,
    val about: String?,
    val last_login: String?,
    val created_at: String?,
    val updated_at: String?
)

data class Community(
    val id: Int,
    val slug: String,
    val name: String,
    val description: String?,
    val creator_name: String?,
    val member_count: Int,
    val post_count: Int,
    val created_at: String?
)

data class Post(
    val id: Int,
    val title: String,
    val content: String,
    val author_id: Int,
    val community_id: Int?,
    val author_name: String?,
    val author_photo: String?,
    val community_name: String?,
    val community_slug: String?,
    val created_at: String,
    val stats: PostStats?,
    val images: List<PostImage>?
)

data class PostStats(
    val likes: Int,
    val dislikes: Int,
    val score: Int,
    val avg_rating: Double,
    val rating_count: Int,
    val comments: Int,
    val views: Int
)

data class PostImage(
    val url: String,
    val position: Int
)

data class Comment(
    val id: Int,
    val post_id: Int,
    val author_id: Int,
    val author_name: String,
    val text: String,
    val score: Int,
    val created_at: String
)

// API Response wrappers
data class ApiResponse<T>(
    val success: Boolean? = null,
    val message: String? = null,
    val error: String? = null
) {
    // Dynamic property to handle various response formats
    var data: T? = null
        private set
    
    fun withData(data: T): ApiResponse<T> {
        this.data = data
        return this
    }
}

data class UserResponse(val user: User)
data class UsersResponse(val users: List<User>)
data class CommunityResponse(val community: Community)
data class CommunitiesResponse(val communities: List<Community>)
data class PostsResponse(val posts: List<Post>)
data class PostResponse(val post: Post)
data class CommentsResponse(val comments: List<Comment>)
data class CommentResponse(val comment: Comment)