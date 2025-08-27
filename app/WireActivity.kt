package com.sigmasocial.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*

class WireActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { Surface { Text("✅ WIRE ACTIVITY LIVE") } } }
        // If you still don't see this, uncomment the next line to *force* a crash on launch:
        // throw RuntimeException("FORCED CRASH FROM WireActivity")
    }
}
