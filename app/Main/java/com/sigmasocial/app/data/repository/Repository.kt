// 5. Create repository/Repository.kt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Repository {
    private val apiService = NetworkModule.apiService
    
    // User operations
    suspend fun getCurrentUser(): Result<User> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getCurrentUser()
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!.user)
            } else {
                Result.failure(Exception("Failed to get user: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun updateUser(userUpdates: Map<String, String>): Result<User> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.updateUser(userUpdates)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!.user)
            } else {
                Result.failure(Exception("Failed to update user: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getAllUsers(): Result<List<User>> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getAllUsers()
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!.users)
            } else {
                Result.failure(Exception("Failed to get users: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // Post operations
    suspend fun getPosts(sort: String = "new"): Result<List<Post>> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getPosts(sort)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!.posts)
            } else {
                Result.failure(Exception("Failed to get posts: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getPost(postId: Int): Result<Post> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getPost(postId)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!.post)
            } else {
                Result.failure(Exception("Failed to get post: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun createPost(title: String, content: String, communitySlug: String? = null): Result<Post> = withContext(Dispatchers.IO) {
        try {
            val request = mutableMapOf(
                "title" to title,
                "content" to content
            )
            communitySlug?.let { request["community_slug"] = it }
            
            val response = apiService.createPost(request)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!.post)
            } else {
                Result.failure(Exception("Failed to create post: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun voteOnPost(postId: Int, value: Int): Result<Post> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.voteOnPost(postId, mapOf("value" to value))
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!.post)
            } else {
                Result.failure(Exception("Failed to vote: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // Community operations
    suspend fun getCommunity(slug: String): Result<Community> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getCommunity(slug)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!.community)
            } else {
                Result.failure(Exception("Failed to get community: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getCommunityPosts(slug: String, sort: String = "new"): Result<List<Post>> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getCommunityPosts(slug, sort)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!.posts)
            } else {
                Result.failure(Exception("Failed to get community posts: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun createCommunity(name: String, description: String): Result<Community> = withContext(Dispatchers.IO) {
        try {
            val request = mapOf(
                "name" to name,
                "description" to description
            )
            val response = apiService.createCommunity(request)
            if (response.isSuccessful && response.body()?.data != null) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception("Failed to create community: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // Comment operations
    suspend fun getPostComments(postId: Int): Result<List<Comment>> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getPostComments(postId)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!.comments)
            } else {
                Result.failure(Exception("Failed to get comments: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun addComment(postId: Int, text: String): Result<Comment> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.addComment(postId, mapOf("text" to text))
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!.comment)
            } else {
                Result.failure(Exception("Failed to add comment: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}