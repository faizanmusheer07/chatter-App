package com.example.chatapp.domain.usecases

import com.example.chatapp.data.network.NetworkResponse
import com.example.chatapp.domain.repository.AuthRepository

class SetDisplayNameUseCase(
    private val repository: AuthRepository
) {
    suspend fun  invoke(name : String) : NetworkResponse<Boolean> {
       return repository.setDisplayName(name)
    }
}