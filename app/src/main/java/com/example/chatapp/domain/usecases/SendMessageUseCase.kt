package com.example.chatapp.domain.usecases

import com.example.chatapp.ChatRepository
import com.example.chatapp.data.network.NetworkResponse

class SendMessageUseCase(
    private val repository: ChatRepository
) {
    suspend fun invoke(
        senderId: String,
        receiverId: String,
        message: String
    ): NetworkResponse<Boolean> = repository.sendMessage(
        senderId,
        receiverId, message
    )
}