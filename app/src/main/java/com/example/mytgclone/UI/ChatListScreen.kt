// WowGram/app/src/main/java/com/example/mytgclone/ui/ChatListScreen.kt
package com.example.mytgclone.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mytgclone.model.Chat

private val testChats = listOf(
    Chat(id = "1", name = "Алексей"),
    Chat(id = "2", name = "Мария"),
    Chat(id = "3", name = "Команда WowGram"),
    Chat(id = "4", name = "Дмитрий"),
    Chat(id = "5", name = "Ольга")
)

@Composable
fun ChatListScreen(onChatClick: (String) -> Unit) {
    Column(modifier = Modifier.fillMaxSize().background(Color(0xFF17212B))) {
        Text(
            text = "WowGram",
            color = Color.White,
            fontSize = 24.sp,
            modifier = Modifier.padding(16.dp)
        )
        LazyColumn {
            items(testChats) { chat ->
                ChatRow(chat = chat, onClick = { onChatClick(chat.id) })
            }
        }
    }
}

@Composable
private fun ChatRow(chat: Chat, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(50.dp)
                .clip(CircleShape)
                .background(Color(0xFF2B5278))
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(text = chat.name, color = Color.White, fontSize = 18.sp)
    }
}
