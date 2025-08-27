package com.sigmasocial.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { Surface { Text("✅ MAIN WIRED — BYE Hello") } } }
        // UNCOMMENT to *force* a crash if this Activity runs:
        // error("FORCED CRASH IN MAINACTIVITY")
    }
}
