// SigmaSocialApplication.kt
package com.sigmasocial.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class SigmaSocialApplication : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}