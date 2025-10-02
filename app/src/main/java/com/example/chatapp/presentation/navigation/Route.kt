package com.example.chatapp.presentation.navigation

import kotlinx.serialization.Serializable

sealed class Route {

    @Serializable
    data object HomeScreen : Route()

    @Serializable
    data object AuthScreen : Route()


    @Serializable
    data object ProfileScreen : Route()

    @Serializable
    data class ChatScreen (val name : String, val id : String): Route()



    @Serializable
    data object MainScreen : Route()
}