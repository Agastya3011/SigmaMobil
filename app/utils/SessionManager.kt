// SessionManager.kt - For handling user session
package com.sigmasocial.app.utils

import android.content.Context
import android.content.SharedPreferences
import com.sigmasocial.app.data.model.User
import com.google.gson.Gson
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SessionManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val prefs: SharedPreferences = context.getSharedPreferences(
        Constants.PREF_NAME, 
        Context.MODE_PRIVATE
    )
    private val gson = Gson()
    
    fun saveUserSession(user: User) {
        prefs.edit().apply {
            putString("user_data", gson.toJson(user))
            putString(Constants.KEY_USER_ID, user.id)
            putBoolean(Constants.KEY_IS_LOGGED_IN, true)
            apply()
        }
    }
    
    fun getUserSession(): User? {
        val userData = prefs.getString("user_data", null)
        return if (userData != null) {
            try {
                gson.fromJson(userData, User::class.java)
            } catch (e: Exception) {
                null
            }
        } else null
    }
    
    fun isLoggedIn(): Boolean {
        return prefs.getBoolean(Constants.KEY_IS_LOGGED_IN, false)
    }
    
    fun getCurrentUserId(): String? {
        return prefs.getString(Constants.KEY_USER_ID, null)
    }
    
    fun clearSession() {
        prefs.edit().clear().apply()
    }
    
    fun updateUser(user: User) {
        saveUserSession(user)
    }
}
