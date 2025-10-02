package com.example.chatapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.chatapp.data.network.NetworkResponse
import com.example.chatapp.domain.usecases.GetAllUsersUseCase
import com.example.chatapp.domain.usecases.GetLoggedInUserUseCase
import com.example.chatapp.domain.usecases.SetDisplayNameUseCase
import com.example.chatapp.domain.usecases.SignOutUseCase
import com.google.firebase.firestore.auth.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class HomeState(
    val users: NetworkResponse<List<UserModel>> = NetworkResponse.Idle,
    val loggedInUser: NetworkResponse<UserModel> = NetworkResponse.Idle,
    val name : String = ""
)

class HomeViewModel(
    private val signOutUseCase: SignOutUseCase,
    private val getAllUsersUseCase: GetAllUsersUseCase,
    private val getLoggedInUserUseCase: GetLoggedInUserUseCase,
    private val  setDisplayNameUseCase: SetDisplayNameUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(HomeState())
    val state = _state.asStateFlow()

    init {

        fetchUsers()
        fetchLoggedInUser()
    }

 fun signOut() {
        signOutUseCase.invoke()
    }
    private fun fetchLoggedInUser(){
        viewModelScope.launch {
            _state.update {
                it.copy(
                    loggedInUser = NetworkResponse.Loading
                )
            }
            val currentUser = getLoggedInUserUseCase.invoke()
            _state.update {
                it.copy(
                    loggedInUser = currentUser
                )
            }
        }
    }
    private fun fetchUsers() {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    users = NetworkResponse.Loading
                )
            }
            val users = getAllUsersUseCase.invoke()
            _state.update {
                it.copy(
                    users = users
                )
            }
        }
    }

    fun setName(name : String){
        _state.update {
            it.copy(
                name = name
            )
        }
    }
     fun updateName(name : String){
        viewModelScope.launch {
            setDisplayNameUseCase.invoke(name)
         fetchLoggedInUser()

        }
    }
}