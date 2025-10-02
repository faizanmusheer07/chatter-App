package com.example.chatapp.presentation.auth.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.chatapp.data.network.NetworkResponse
import com.example.chatapp.domain.usecases.IsUserLoggedInUseCase
import com.example.chatapp.domain.usecases.SignInUseCase
import com.example.chatapp.domain.usecases.SignUpUseCase
import com.example.chatapp.presentation.auth.event.AuthEvent
import com.example.chatapp.presentation.auth.event.AuthType
import com.example.chatapp.presentation.auth.state.AuthState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AuthViewModel(
    private val signInUseCase: SignInUseCase,
    private val signUpUseCase: SignUpUseCase,
    private val isUserLoggedInUseCase: IsUserLoggedInUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(AuthState())
    val state = _state.asStateFlow()

    private val _event = Channel<AuthEvent>()
    val event = _event.receiveAsFlow()

    fun setEmail(email : String){
        _state.update {
            it.copy(
                email = email
            )
        }
    }
    fun setPassword(password: String){
        _state.update {
            it.copy(
                password = password
            )
        }
    }
    fun switchAuthTpe(){
        val authType = if (_state.value.authType == AuthType.SIGN_UP){
            AuthType.SIGN_IN
        }
        else {
            AuthType.SIGN_UP
        }
        _state.update {
            it.copy(
                authType = authType
            )
        }
    }
    fun setName(name : String){
        _state.update {
            it.copy(
                name = name
            )
        }
    }


    fun signIn(){
       viewModelScope.launch {
           _state.update {
               it.copy(
                   signInResponse = NetworkResponse.Loading
               )
           }
        val response =    signInUseCase.invoke(
               email = _state.value.email,
               password = _state.value.password
           )
           _state.update {
               it.copy(
                   signInResponse = response
               )
           }
           when(response){
               is NetworkResponse.Failure -> {
                   _event.send(AuthEvent.ShowToast("Sign in Failure"))

               }
               is NetworkResponse.Success<*> -> {
                   _event.send(AuthEvent.ShowToast("Sign In SuccessFully"))
          _event.send(AuthEvent.NavToHome)

               }

               else -> {}
           }
       }
    }
    fun signUp(){
       viewModelScope.launch {
           _state.update {
               it.copy(
                   signUpResponse = NetworkResponse.Loading
               )
           }
        val response =    signUpUseCase.invoke(
               email = _state.value.email,
               password = _state.value.password,
            name = _state.value.name
           )
           _state.update {
               it.copy(
                   signUpResponse = response
               )
           }
           when(response){
               is NetworkResponse.Failure -> {
                   _event.send(AuthEvent.ShowToast("Sign Up Failure"))

               }
               is NetworkResponse.Success<*> -> {
                   _event.send(AuthEvent.ShowToast("Sign Up SuccessFully"))
          _event.send(AuthEvent.NavToHome)

               }

               else -> {}
           }
       }
    }

    fun checkAuthStatus(){
        if (isUserLoggedInUseCase.invoke()){
            viewModelScope.launch {
                _event.send(AuthEvent.NavToHome)
            }
        }
    }



}