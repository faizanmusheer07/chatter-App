package com.example.chatapp.presentation.auth


import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.*
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.chatapp.presentation.auth.event.AuthEvent
import com.example.chatapp.AuthTextField
import com.example.chatapp.presentation.auth.event.AuthType
import com.example.chatapp.presentation.auth.viewmodel.AuthViewModel
import com.example.chatapp.data.network.NetworkResponse
import com.example.chatapp.core.LoadingBox
import com.example.chatapp.core.VerticalSpace
import com.example.chatapp.core.getValidationError
import com.example.chatapp.ui.theme.BgColor
import com.example.chatapp.ui.theme.MainColor
import org.koin.androidx.compose.koinViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthScreen(
    viewModel: AuthViewModel = koinViewModel(),
    navToHome: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        viewModel.checkAuthStatus()
        viewModel.event.collect { event ->
            when (event) {
                AuthEvent.NavToHome -> {
                    navToHome.invoke()
                }

                is AuthEvent.ShowToast -> {

                    Toast.makeText(context, "${event.msg}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
    if (state.signInResponse is NetworkResponse.Loading || state.signUpResponse is NetworkResponse.Loading) {
        LoadingBox()
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = when (state.authType) {
                            AuthType.SIGN_IN -> "Welcome Back"
                            AuthType.SIGN_UP -> "Create Account"
                        },
                        fontSize = 22.sp,
                        color = Color.Black
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
            )
        },
        containerColor = BgColor
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 24.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (state.authType == AuthType.SIGN_UP)
                AuthTextField(
                    value = state.name,
                    onValueChange = {

                    },
                    label = "Full Name",
                    leadingIcon = Icons.Default.Person
                )
            VerticalSpace()
        }
        AuthTextField(
            value = state.email,
            onValueChange = {
                viewModel.setEmail(it)
            },
            label = "Email",
            leadingIcon = Icons.Default.Email,
            keyboardType = KeyboardType.Email
        )
        VerticalSpace()
        AuthTextField(
            value = state.password,
            onValueChange = {
                viewModel.setPassword(it)
            },
            label = "Password",
            leadingIcon = Icons.Default.Lock,
            keyboardType = KeyboardType.Password
        )
        VerticalSpace()
        Button(
            onClick = {
                val error = getValidationError(
                    state.email, state.password
                )
                if (error == null) {
                    when (state.authType) {
                        AuthType.SIGN_IN -> viewModel.signIn()
                        AuthType.SIGN_UP -> viewModel.signUp()
                    }
                } else {
                    Toast.makeText(context, error, Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MainColor),
            shape = RoundedCornerShape(16.dp),
        ) {
            Text(
                text = when (state.authType) {
                    AuthType.SIGN_IN -> "Sign In"
                    AuthType.SIGN_UP -> "Sign Up"
                },
                color = Color.White,
                fontSize = 16.sp
            )
        }
        Text(text = when (state.authType)
        {
                    AuthType.SIGN_IN -> "Don't have an account? Sign Up"
                    AuthType.SIGN_UP -> "Already have an account? Sign In"
        },
            color = MainColor,
            color = Color.White,
            fontSize = 14.sp,
            modifier = Modifier
                .padding(8.dp)
                .clickable {
                    viewModel.switchAuthTpe()
                }


        )
    }
}

