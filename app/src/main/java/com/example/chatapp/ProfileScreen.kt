package com.example.chatapp

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.chatapp.core.LoadingBox
import com.example.chatapp.core.TextView
import com.example.chatapp.data.network.NetworkResponse
import com.example.chatapp.ui.theme.BgColor
import com.example.chatapp.ui.theme.MainColor
import org.koin.androidx.compose.koinViewModel

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    TextView(
                        value = "Talk",
                        fontSize = 22,
                        color = Color.White
                    )
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MainColor
                )
            )
        },
        containerColor = BgColor,

        )
    {
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(it)
                .padding(horizontal = 24.dp)
        ) {
            when (val user = state.loggedInUser) {
                is NetworkResponse.Failure -> {
                    TextView(
                        value = user.error,
                        color = Color.Red,
                        modifier = modifier.align(Alignment.Center)
                    )
                }

                is NetworkResponse.Success -> {
                    val userData = user.data
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .align(Alignment.TopCenter)
                            .padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally

                    ) {
                        Card(
                            modifier = modifier.fillMaxWidth()
                                .padding(bottom = 24.dp),

                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            shape = RoundedCornerShape(16.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                        ) {
                            Column(
                                modifier = modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),

                                ) {
                                ProfileInfoItem(
                                    name = userData.name,
                                    email = userData.email
                                )
                            }
                        }
                        AuthTextField(
                            value = state.name,
                            onValueChange = {
viewModel.setName(it)
                                            },
                            label = "Update your name",
                            leadingIcon = Icons.Default.Person
                        )

                        Spacer(modifier = modifier.height(16.dp))

                        Button(
                            onClick = {
viewModel.updateName(state.name)
                            },
                            modifier = modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MainColor
                            )
                        ) {
                            Text(text = "Save", fontWeight = FontWeight.Bold)
                        }
                    }
                }

                else -> null
            }

        }
        if (state.loggedInUser is NetworkResponse.Loading) {
            LoadingBox()
        }
    }
}