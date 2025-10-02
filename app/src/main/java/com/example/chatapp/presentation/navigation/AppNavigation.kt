package com.example.chatapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.chatapp.presentation.auth.AuthScreen
import com.example.chatapp.ChatScreen
import com.example.chatapp.presentation.home.HomeScreen
import com.example.chatapp.MainScreen
import com.example.chatapp.ProfileScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Route.AuthScreen) {
        composable<Route.AuthScreen>
        {
            AuthScreen(navToHome = {
                navController.navigate(Route.MainScreen)
            }
            )
        }


        composable<Route.MainScreen>

        {
            MainScreen(
                popBackStack = {
                    navController.popBackStack()
                },
                navToChat = { name, Id ->
                    navController.navigate(Route.ChatScreen(name, Id))
                })

        }

        composable<Route.ChatScreen> {
            val model =  it.toRoute<Route.ChatScreen>()
            ChatScreen(
                name = model.name,
                id = model.id,
                popBackStack = {
                    navController.popBackStack()
                }
            )
        }


        composable<Route.ProfileScreen>
        {
            ProfileScreen()
        }


        composable<Route.HomeScreen>
        {
            HomeScreen(
                popBackStack = {
                    navController.popBackStack()
                },
                navToChat = { name, Id ->
                    navController.navigate(Route.ChatScreen(name, Id))
                })
        }

    }
}