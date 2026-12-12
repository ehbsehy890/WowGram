// WowGram/app/src/main/java/com/example/mytgclone/model/Message.kt
package com.example.mytgclone.model

data class Message(
    val id: String = java.util.UUID.randomUUID().toString(),
    val text: String,
    val isMine: Boolean = true,
    val timestamp: Long = System.currentTimeMillis()
)
