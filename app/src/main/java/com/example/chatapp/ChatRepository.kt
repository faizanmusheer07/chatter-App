package com.example.chatapp

import com.example.chatapp.data.network.NetworkResponse

interface ChatRepository {
    suspend fun sendMessage(
        senderId: String,
        receiverId: String,
        message: String
    ): NetworkResponse<Boolean>

    suspend fun listenToMessages(
        currentUserId: String,
        otherUserId: String,
        onMessageChanged: (List<MessageMode>)
        -> Unit
    )
}
