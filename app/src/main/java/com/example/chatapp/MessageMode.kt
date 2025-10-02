package com.example.chatapp

data class MessageMode(
    val senderId : String = "",
    val receiverId : String = "",
    val message : String = "",
    val timeStamp : Long = System.currentTimeMillis()
)
