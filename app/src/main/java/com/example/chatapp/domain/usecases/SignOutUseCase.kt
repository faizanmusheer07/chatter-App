package com.example.chatapp.domain.usecases

import com.example.chatapp.domain.repository.AuthRepository

class SignOutUseCase(
    private val repository: AuthRepository
) {
    operator fun invoke() {
        repository.signOut()
    }
}