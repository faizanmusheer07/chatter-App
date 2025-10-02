package com.example.chatapp.domain.usecases

import com.example.chatapp.data.network.NetworkResponse
import com.example.chatapp.domain.repository.AuthRepository
import com.google.firebase.auth.FirebaseUser

class SignInUseCase(private val repository: AuthRepository) {

    suspend operator fun invoke(
        email: String,
        password: String
    ): NetworkResponse<FirebaseUser> = repository.signIn(email, password)
}