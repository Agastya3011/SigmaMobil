// AuthViewModel.kt
package com.sigmasocial.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.sigmasocial.app.data.repository.AuthRepository
import com.sigmasocial.app.utils.SessionManager
import javax.inject.Inject

class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _isAuthenticated = MutableStateFlow(sessionManager.isLoggedIn())
    val isAuthenticated: StateFlow<Boolean> = _isAuthenticated.asStateFlow()

    fun signInWithGoogle() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                // This would trigger Google Sign-In flow
                // Implementation depends on Google Sign-In SDK
                // For now, placeholder
                _error.value = "Google Sign-In implementation needed"
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun signInWithDiscord() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                // This would trigger Discord OAuth flow
                // Implementation depends on Discord OAuth
                // For now, placeholder
                _error.value = "Discord Sign-In implementation needed"
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            try {
                authRepository.logout()
                sessionManager.clearSession()
                _isAuthenticated.value = false
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }
}