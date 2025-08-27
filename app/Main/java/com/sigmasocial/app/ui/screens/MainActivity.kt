package com.sigmasocial.app.ui.screens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navArgument
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContent {
      AppRoot()
    }
  }
}

@Composable
fun AppRoot() {
  val nav = rememberNavController()
  MaterialTheme {
    NavHost(navController = nav, startDestination = "login") {
      composable("login") { LoginScreen(nav) }
      composable("home") { HomeScreen(nav) }
      composable("findpeople") { FindPeopleScreen(nav) }
      composable("top") { TopPostsScreen(nav) }
      composable(
        route = "post/{id}",
        arguments = listOf(navArgument("id") { type = NavType.StringType })
      ) { backStack ->
        val id = backStack.arguments?.getString("id") ?: "0"
        PostPage(nav, id)
      }
      composable(
        route = "profile/{id}",
        arguments = listOf(navArgument("id") { type = NavType.StringType })
      ) {
        ProfileScreen(nav)
      }
      composable(
        route = "chat/{conversationId}",
        arguments = listOf(navArgument("conversationId") { type = NavType.StringType })
      ) { backStack ->
        val cid = backStack.arguments?.getString("conversationId") ?: ""
        ChatScreen(cid, nav)
      }
    }
  }
}
