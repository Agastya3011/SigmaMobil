// 6. Create viewmodel/MainViewModel.kt
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.LiveData
import kotlinx.coroutines.launch

class MainViewModel(private val repository: Repository) : ViewModel() {
    
    private val _posts = MutableLiveData<List<Post>>()
    val posts: LiveData<List<Post>> = _posts
    
    private val _users = MutableLiveData<List<User>>()
    val users: LiveData<List<User>> = _users
    
    private val _currentUser = MutableLiveData<User?>()
    val currentUser: LiveData<User?> = _currentUser
    
    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading
    
    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error
    
    fun loadPosts(sort: String = "new") {
        viewModelScope.launch {
            _loading.value = true
            repository.getPosts(sort)
                .onSuccess { _posts.value = it }
                .onFailure { _error.value = it.message }
            _loading.value = false
        }
    }
    
    fun loadUsers() {
        viewModelScope.launch {
            _loading.value = true
            repository.getAllUsers()
                .onSuccess { _users.value = it }
                .onFailure { _error.value = it.message }
            _loading.value = false
        }
    }
    
    fun loadCurrentUser() {
        viewModelScope.launch {
            repository.getCurrentUser()
                .onSuccess { _currentUser.value = it }
                .onFailure { _error.value = it.message }
        }
    }
    
    fun createPost(title: String, content: String, onSuccess: (Post) -> Unit = {}) {
        viewModelScope.launch {
            _loading.value = true
            repository.createPost(title, content)
                .onSuccess { 
                    onSuccess(it)
                    loadPosts() // Refresh posts
                }
                .onFailure { _error.value = it.message }
            _loading.value = false
        }
    }
    
    fun voteOnPost(postId: Int, value: Int) {
        viewModelScope.launch {
            repository.voteOnPost(postId, value)
                .onSuccess { 
                    // Update the specific post in the list
                    val currentPosts = _posts.value?.toMutableList()
                    currentPosts?.let { list ->
                        val index = list.indexOfFirst { it.id == postId }
                        if (index != -1) {
                            list[index] = it
                            _posts.value = list
                        }
                    }
                }
                .onFailure { _error.value = it.message }
        }
    }
    
    fun clearError() {
        _error.value = null
    }
}

class MainViewModelFactory(private val repository: Repository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MainViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}