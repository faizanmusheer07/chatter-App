package com.example.chatapp.domain.usecases

import com.example.chatapp.UserModel
import com.example.chatapp.UserRepository
import com.example.chatapp.data.network.NetworkResponse

class GetLoggedInUserUseCase(
    private val repository: UserRepository
) {
    suspend fun invoke() : NetworkResponse<UserModel> {
      return  repository.getLoggedInUser()
    }
}