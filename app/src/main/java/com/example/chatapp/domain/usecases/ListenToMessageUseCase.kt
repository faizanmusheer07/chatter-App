package com.example.chatapp.domain.usecases

import com.example.chatapp.ChatRepository
import com.example.chatapp.MessageMode

class ListenToMessageUseCase(
    private val repository: ChatRepository
) {

    suspend fun invoke(
        currentUserId : String,
        otherUserId : String,
        onMessageChanged:(List<MessageMode>) -> Unit
    ){
        repository.listenToMessages(currentUserId = currentUserId,
            otherUserId = otherUserId,
            onMessageChanged = onMessageChanged)
    }
}