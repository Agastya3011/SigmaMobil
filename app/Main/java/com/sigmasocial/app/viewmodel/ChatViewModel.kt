// ChatViewModel.kt (Additional ViewModel)
package com.sigmasocial.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.sigmasocial.app.data.model.Message
import com.sigmasocial.app.data.model.User
import com.sigmasocial.app.data.repository.MessageRepository
import com.sigmasocial.app.data.repository.UserRepository
import javax.inject.Inject

class ChatViewModel @Inject constructor(
    private val messageRepository: MessageRepository,
    private val userRepository: UserRepository
) : ViewModel() {

    private val _messages = MutableStateFlow<List<Message>>(emptyList())
    val messages: StateFlow<List<Message>> = _messages.asStateFlow()

    private val _otherUser = MutableStateFlow<User?>(null)
    val otherUser: StateFlow<User?> = _otherUser.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _isSending = MutableStateFlow(false)
    val isSending: StateFlow<Boolean> = _isSending.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    var currentUserId: String = "" // This should be set from session/preferences

    fun loadMessages(conversationId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val messages = messageRepository.getMessages(conversationId)
                _messages.value = messages
                
                // Get other user info from the first message
                messages.firstOrNull()?.let { firstMessage ->
                    if (firstMessage.senderId != currentUserId) {
                        val user = userRepository.getUserById(firstMessage.senderId)
                        _otherUser.value = user
                    }
                }
                
                _error.value = null
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun sendMessage(conversationId: String, content: String) {
        viewModelScope.launch {
            _isSending.value = true
            try {
                val newMessage = messageRepository.sendMessage(conversationId, content)
                _messages.value = _messages.value + newMessage
                _error.value = null
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _isSending.value = false
            }
        }
    }
}