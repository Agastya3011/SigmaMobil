import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    companion object {
        const val BASE_URL = "http://10.0.2.2:4000/api/" // Use this for Android emulator
        // For physical device, replace with your computer's IP: "http://192.168.1.XXX:4000/api/"
    }
    
    // Auth endpoints
    @POST("auth/google")
    suspend fun loginWithGoogle(@Body request: Map<String, String>): Response<UserResponse>
    
    @POST("auth/discord") 
    suspend fun loginWithDiscord(@Body request: Map<String, String>): Response<UserResponse>
    
    @POST("logout")
    suspend fun logout(): Response<Map<String, Any>>
    
    // User endpoints
    @GET("users/me")
    suspend fun getCurrentUser(): Response<UserResponse>
    
    @PUT("users/me")
    suspend fun updateUser(@Body user: Map<String, String>): Response<UserResponse>
    
    @GET("users")
    suspend fun getAllUsers(): Response<UsersResponse>
    
    @GET("users/{userId}")
    suspend fun getUserById(@Path("userId") userId: Int): Response<UserResponse>
    
    @GET("users/me/communities")
    suspend fun getUserCommunities(): Response<CommunitiesResponse>
    
    // Community endpoints
    @POST("communities")
    suspend fun createCommunity(@Body request: Map<String, String>): Response<ApiResponse<Community>>
    
    @GET("communities/{slug}")
    suspend fun getCommunity(@Path("slug") slug: String): Response<CommunityResponse>
    
    @GET("communities/{slug}/posts")
    suspend fun getCommunityPosts(
        @Path("slug") slug: String,
        @Query("sort") sort: String = "new",
        @Query("limit") limit: Int = 20,
        @Query("offset") offset: Int = 0
    ): Response<PostsResponse>
    
    @GET("communities/{slug}/membership")
    suspend fun getCommunityMembership(@Path("slug") slug: String): Response<Map<String, Any>>
    
    // Post endpoints
    @GET("posts")
    suspend fun getPosts(@Query("sort") sort: String = "new"): Response<PostsResponse>
    
    @GET("posts/{id}")
    suspend fun getPost(@Path("id") postId: Int): Response<PostResponse>
    
    @POST("posts")
    suspend fun createPost(@Body request: Map<String, String>): Response<PostResponse>
    
    @POST("posts/{id}/vote")
    suspend fun voteOnPost(@Path("id") postId: Int, @Body vote: Map<String, Int>): Response<PostResponse>
    
    @POST("posts/{id}/rate")
    suspend fun ratePost(@Path("id") postId: Int, @Body rating: Map<String, Int>): Response<PostResponse>
    
    @GET("posts/{id}/images")
    suspend fun getPostImages(@Path("id") postId: Int): Response<Map<String, List<PostImage>>>
    
    // Comment endpoints
    @GET("posts/{id}/comments")
    suspend fun getPostComments(@Path("id") postId: Int): Response<CommentsResponse>
    
    @POST("posts/{id}/comments")
    suspend fun addComment(@Path("id") postId: Int, @Body comment: Map<String, String>): Response<CommentResponse>
    
    @POST("comments/{id}/vote")
    suspend fun voteOnComment(@Path("id") commentId: Int, @Body vote: Map<String, Int>): Response<Map<String, Int>>
}