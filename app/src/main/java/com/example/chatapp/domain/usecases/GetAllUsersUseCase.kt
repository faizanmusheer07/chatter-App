package com.example.chatapp.domain.usecases

import com.example.chatapp.UserModel
import com.example.chatapp.UserRepository
import com.example.chatapp.data.network.NetworkResponse

class GetAllUsersUseCase(
    private val repository: UserRepository
) {

    suspend operator fun invoke(): NetworkResponse<List<UserModel>> = repository.getAllUsers()
}