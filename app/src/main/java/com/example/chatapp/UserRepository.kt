package com.example.chatapp

import com.example.chatapp.data.network.NetworkResponse

interface UserRepository {

    suspend fun getAllUsers() : NetworkResponse<List<UserModel>>
    suspend fun getLoggedInUser() : NetworkResponse<UserModel>
}