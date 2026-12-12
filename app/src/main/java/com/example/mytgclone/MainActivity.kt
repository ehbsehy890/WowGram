// WowGram/app/src/main/java/com/example/mytgclone/MainActivity.kt
package com.example.mytgclone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mytgclone.ui.ChatListScreen
import com.example.mytgclone.ui.ChatScreen
import com.example.mytgclone.ui.theme.WowGramTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WowGramTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    NavHost(navController = navController, startDestination = "chatList") {
                        composable("chatList") {
                            ChatListScreen(onChatClick = { chatId ->
                                navController.navigate("chat/$chatId")
                            })
                        }
                        composable("chat/{chatId}") { backStackEntry ->
                            val chatId = backStackEntry.arguments?.getString("chatId") ?: ""
                            ChatScreen(chatId = chatId, onBack = { navController.popBackStack() })
                        }
                    }
                }
            }
        }
    }
}
