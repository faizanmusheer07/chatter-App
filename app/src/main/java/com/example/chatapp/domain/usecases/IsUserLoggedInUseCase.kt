package com.example.chatapp.domain.usecases

import com.example.chatapp.domain.repository.AuthRepository

class IsUserLoggedInUseCase(private val repository : AuthRepository) {
    operator fun invoke() : Boolean = repository.isUserLoggedIn()
}