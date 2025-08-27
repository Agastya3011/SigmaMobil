package com.sigmasocial.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import com.sigmasocial.app.data.model.Post
import com.sigmasocial.app.data.model.Friend
import com.sigmasocial.app.data.repository.PostRepository
import com.sigmasocial.app.data.repository.UserRepository
import javax.inject.Inject

class HomeViewModel @Inject constructor(
    private val postRepository: PostRepository,
    private val userRepository: UserRepository
) : ViewModel() {
    // … code you pasted …
}






