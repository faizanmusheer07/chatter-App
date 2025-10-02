package com.example.chatapp.di

import com.example.chatapp.domain.repository.AuthRepository
import com.example.chatapp.data.repository.AuthRepositoryImpl
import com.example.chatapp.presentation.auth.viewmodel.AuthViewModel
import com.example.chatapp.ChatRepository
import com.example.chatapp.ChatRepositoryImpl
import com.example.chatapp.ChatViewModel
import com.example.chatapp.domain.usecases.GetAllUsersUseCase
import com.example.chatapp.domain.usecases.GetLoggedInUserUseCase
import com.example.chatapp.HomeViewModel
import com.example.chatapp.domain.usecases.IsUserLoggedInUseCase
import com.example.chatapp.domain.usecases.ListenToMessageUseCase
import com.example.chatapp.domain.usecases.SendMessageUseCase
import com.example.chatapp.domain.usecases.SetDisplayNameUseCase
import com.example.chatapp.domain.usecases.SignInUseCase
import com.example.chatapp.domain.usecases.SignOutUseCase
import com.example.chatapp.domain.usecases.SignUpUseCase
import com.example.chatapp.UserRepository
import com.example.chatapp.UserRepositoryImpl
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val KoinModule = module {

    singleOf(::AuthRepositoryImpl) {
        bind<AuthRepository>()
    }
    singleOf(::UserRepositoryImpl) {
        bind<UserRepository>()
    }
    singleOf(::ChatRepositoryImpl) {
        bind<ChatRepository>()
    }
    singleOf(::IsUserLoggedInUseCase)
    singleOf(::SignUpUseCase)
    singleOf(::SetDisplayNameUseCase)
    singleOf(::SignInUseCase)
    singleOf(::SignOutUseCase)
    singleOf(::GetAllUsersUseCase)
    singleOf(::GetLoggedInUserUseCase)
    singleOf(::SendMessageUseCase)
    singleOf(::ListenToMessageUseCase)


    viewModelOf(::AuthViewModel)
    viewModelOf(::HomeViewModel)
    viewModelOf(::ChatViewModel)

}