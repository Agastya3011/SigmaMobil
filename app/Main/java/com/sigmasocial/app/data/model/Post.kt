package com.sigmasocial.app.data.model

data class Post(
    val id: String,
    val title: String,
    val content: String,
    val authorId: String,
    val authorName: String,
    val authorPhoto: String?,
    val communityId: String?,
    val communityName: String?,
    val createdAt: Long,
    val updatedAt: Long,
    val likesCount: Int = 0,
    val dislikesCount: Int = 0,
    val sharesCount: Int = 0,
    val commentsCount: Int = 0,
    val viewsCount: Int = 0,
    val averageRating: Double = 0.0,
    val isLiked: Boolean = false,
    val isDisliked: Boolean = false,
    val userRating: Int? = null,
    val mediaUrl: String? = null,
    val images: List<String> = emptyList()
)
