package com.example.chatapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chatapp.core.VerticalSpace
import com.example.chatapp.ui.theme.MainColor

@Composable
fun ProfileInfoItem(
    modifier: Modifier = Modifier,
    name: String,
    email: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = modifier
                .size(100.dp)
                .clip(CircleShape)
                .background(MainColor), contentAlignment = Alignment.Center
        ) {
            Text(
                text = name.firstOrNull()?.uppercase() ?: "U",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
        }
        VerticalSpace(
            16
        )
        Text(
            text = name,
            color = Color.Black,
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium
        )
        VerticalSpace(
            4
        )
        Text(text =email,
            color = Color.Gray,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )
    }

}