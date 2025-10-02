package com.example.chatapp

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.chatapp.core.TextView
import com.example.chatapp.ui.theme.LightBlue
import com.example.chatapp.ui.theme.MainColor

@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    popBackStack: () -> Unit,
    navToChat: (String, String) -> Unit,

) {
    var selectedItems by remember { mutableIntStateOf(0) }

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color.White
            ) {
                BottomItems.entries.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = selectedItems == index,
                        onClick = {
                            selectedItems = index
                        },
                        label = {
                            TextView(
                                value = item.title,
                                fontSize = 22,
                                color = if (selectedItems == index) MainColor else LightBlue
                            )
                        },
                        icon = {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = "",
                                tint = if (selectedItems == index) MainColor else LightBlue
                            )

                        },
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = Color.Transparent
                        )
                    )
                }
            }
        }
    ) {

        BottomNavHost(
            modifier = Modifier.padding(it),
            selectedItems = selectedItems,
            popBackStack = {
                popBackStack.invoke()
            },
            navToChat = {name, Id ->
                navToChat.invoke(name, Id)
            }
        )
    }
}