// AuthCallbackActivity.kt
package com.sigmasocial.app.ui.screens

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.lifecycle.lifecycleScope
import com.sigmasocial.app.data.repository.AuthRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class AuthCallbackActivity : ComponentActivity() {
    
    @Inject
    lateinit var authRepository: AuthRepository
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val uri: Uri? = intent.data
        if (uri != null && uri.scheme == "sigmasocial" && uri.host == "auth") {
            handleAuthCallback(uri)
        } else {
            finish()
        }
    }
    
    private fun handleAuthCallback(uri: Uri) {
        val code = uri.getQueryParameter("code")
        val provider = uri.getQueryParameter("provider")
        
        if (code != null && provider != null) {
            lifecycleScope.launch {
                try {
                    when (provider) {
                        "google" -> {
                            authRepository.authenticateWithGoogle(code)
                        }
                        "discord" -> {
                            // Handle Discord auth callback
                            val accessToken = uri.getQueryParameter("access_token")
                            if (accessToken != null) {
                                authRepository.authenticateWithDiscord(accessToken)
                            }
                        }
                    }
                    
                    // Navigate to main activity
                    val intent = Intent(this@AuthCallbackActivity, MainActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                    
                } catch (e: Exception) {
                    // Handle authentication error
                    finish()
                }
            }
        } else {
            finish()
        }
    }
}