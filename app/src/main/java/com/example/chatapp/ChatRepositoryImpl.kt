package com.example.chatapp

import com.example.chatapp.data.network.NetworkResponse
import com.google.firebase.firestore.FirebaseFirestore

fun generateChatId(uid1: String, uid2: String): String {
    return listOf(uid1, uid2).sorted().joinToString("_")
}

class ChatRepositoryImpl : ChatRepository {
    private val firestore = FirebaseFirestore.getInstance()
    override suspend fun sendMessage(
        senderId: String,
        receiverId: String,
        message: String
    ): NetworkResponse<Boolean> {
        return try {
            val chatId = generateChatId(senderId, receiverId)
            val message = MessageMode(
                senderId = senderId,
                receiverId = receiverId,
                message = message
            )
            firestore.collection("chats")
                .document(chatId)
                .collection("messages")
                .add(message)
            NetworkResponse.Success(true)
        } catch (e: Exception) {
            NetworkResponse.Failure(e.localizedMessage ?: "")
        }

    }

    override suspend fun listenToMessages(
        currentUserId: String,
        otherUserId: String,
        onMessageChanged: (List<MessageMode>) -> Unit
    ) {

        val chatId = generateChatId(currentUserId, otherUserId)
        firestore.collection("chats").document(chatId)
            .collection("messages").orderBy("timestamp").addSnapshotListener {
                snapshot, _ ->
                snapshot?.let {
                    val messages = it.documents.mapNotNull {
                        doc ->
                        doc.toObject(MessageMode::class.java)

                    }
                    onMessageChanged(
                        messages
                    )
                }
            }
    }
}