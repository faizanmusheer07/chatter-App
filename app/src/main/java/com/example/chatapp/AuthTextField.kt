package com.example.chatapp



import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.chatapp.ui.theme.MainColor

@Composable
fun AuthTextField(modifier: Modifier = Modifier,
                  value : String,
                  onValueChange: (String) -> Unit,
                  label : String,
                  leadingIcon : ImageVector,
                  keyboardType : KeyboardType = KeyboardType.Text,
                  shape  : Shape = RoundedCornerShape(12.dp),
                  isPassword : Boolean = false,


                  )
{
    var passwordVisible by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = { Icon(imageVector = leadingIcon, contentDescription = "") },
        trailingIcon = if (isPassword) {
            {
                val icon = if (passwordVisible)
                   painterResource(id = R.drawable.baseline_visibility_24)
                else
                   painterResource(id = R.drawable.baseline_visibility_off_24)
                IconButton(onClick = {passwordVisible = !passwordVisible}) {
                    Icon(painter = icon,
                        contentDescription = "")
                }
            }
        }
        else null,
        singleLine = true,
        visualTransformation = if (isPassword && !passwordVisible) PasswordVisualTransformation() else VisualTransformation.None,
        keyboardOptions = KeyboardOptions.Default.copy(keyboardType = keyboardType),
        shape = shape,
        modifier = modifier.fillMaxWidth(),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MainColor,
            cursorColor = MainColor,
            focusedLabelColor = MainColor
        )
    )
}