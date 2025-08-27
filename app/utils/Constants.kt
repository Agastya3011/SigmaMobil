// Constants.kt
package com.sigmasocial.app.utils

object Constants {
    const val BASE_URL = "http://10.0.2.2:4000/" // Android emulator localhost
    const val PREF_NAME = "sigma_social_prefs"
    const val KEY_USER_TOKEN = "user_token"
    const val KEY_USER_ID = "user_id"
    const val KEY_IS_LOGGED_IN = "is_logged_in"
    
    // Request codes
    const val REQUEST_IMAGE_CAPTURE = 1001
    const val REQUEST_IMAGE_GALLERY = 1002
    const val REQUEST_PERMISSIONS = 1003
    
    // Notification channels
    const val CHANNEL_MESSAGES = "messages"
    const val CHANNEL_POSTS = "posts"
    
    // Shared preferences keys
    const val PREF_THEME = "theme"
    const val PREF_NOTIFICATIONS_ENABLED = "notifications_enabled"
}