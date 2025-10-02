package com.example.chatapp.domain.repository

import com.example.chatapp.data.network.NetworkResponse
import com.google.firebase.auth.FirebaseUser

interface AuthRepository {
    suspend fun signUp(email: String, password: String): NetworkResponse<FirebaseUser>
    suspend fun signIn(email: String, password: String): NetworkResponse<FirebaseUser>
    fun signOut()
    fun isUserLoggedIn(): Boolean

    suspend fun saveUserInDb(
        uid: String,
        name: String,
        password: String,
        email : String
    ): NetworkResponse<Boolean>
    suspend fun setDisplayName(displayName : String) : NetworkResponse<Boolean>
}