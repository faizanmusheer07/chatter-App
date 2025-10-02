package com.example.chatapp.presentation.auth.state

import com.example.chatapp.presentation.auth.event.AuthType
import com.example.chatapp.data.network.NetworkResponse
import com.google.firebase.auth.FirebaseUser

data class AuthState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val signInResponse: NetworkResponse<FirebaseUser> = NetworkResponse.Idle,
    val signUpResponse: NetworkResponse<Boolean> = NetworkResponse.Idle,
    val authType: AuthType = AuthType.SIGN_IN

)