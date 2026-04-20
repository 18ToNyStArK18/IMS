package com.example.idk.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
// IMPORTANT: This import connects your code to your 'res' folder
import com.example.idk.R

import com.example.idk.ui.Pages.userCredentials
import androidx.compose.ui.graphics.Color

@Composable
fun LoginBox(
    onLoginClick: (String, String) -> Unit
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var eye by remember { mutableStateOf(value = false) }
    var errorMessage by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
       //the heading
        Spacer(modifier = Modifier.height(63.dp))

        Image(
            painter = painterResource(id = R.drawable.login_heading),
            contentDescription = "Login Page",
            modifier = Modifier.size(width = 117.dp, height = 52.dp )
        )
        Spacer(modifier = Modifier.height(16.dp))
        //the login page boxes design
        Image(
            painter = painterResource(id = R.drawable.login_boxes),
            contentDescription = "Login Illustration",
            modifier = Modifier.size(width = 353.dp, height = 287.dp)
        )

        Spacer(modifier = Modifier.height(37.dp))

       // mail input
        Box() {
            Image(
                painter = painterResource(id = R.drawable.mail_input),
                contentDescription = "Input_MAIL",
                modifier = Modifier.size(width = 360.dp, height = 91.dp)
            )

            BasicTextField(
                value = username,
                onValueChange = { username = it },
                modifier = Modifier
                    .width(330.dp)
                    .padding(horizontal = 25.dp, vertical = 50.dp),
                singleLine = true
            )
        }

        Spacer(modifier = Modifier.height(35.dp))

        //password input
        Box() {
            Image(
                painter = painterResource(id = R.drawable.password_input),
                contentDescription = "Input_Password",
                modifier = Modifier.size(width = 360.dp, height = 96.dp)
            )

            // 2. The Actual Input
            BasicTextField(
                value = password,
                onValueChange = { password = it },
                modifier = Modifier
                    .width(280.dp)
                    .padding(bottom = 23.dp, start = 25.dp)
                    .align(alignment = Alignment.BottomStart),
                visualTransformation = if (eye) VisualTransformation.None else PasswordVisualTransformation(),
                singleLine = true
            )

            // 3. The Eye Icon
            if(!eye) {
                Icon(
                    painter = painterResource(id = R.drawable.eye_icon),
                    contentDescription = "Toggle Password Visibility",
                    modifier = Modifier
                        .padding(
                            end = 20.dp,
                            top = 10.dp,
                            bottom = 25.dp
                        )
                        .size(width = 19.95.dp, height = 12.91.dp)
                        .align(Alignment.BottomEnd)
                        .clickable { eye = !eye }
                )
            }
            else {
                Icon(
                    painter = painterResource(id = R.drawable.visibility_off),
                    contentDescription = "Toggle Password Visibility",
                    modifier = Modifier
                        .padding(
                            end = 15.dp,
                            top = 10.dp,
                            bottom = 20.dp
                        )
                        .size(width = 29.95.dp, height = 22.91.dp)
                        .align(Alignment.BottomEnd)
                        .clickable { eye = !eye }
                )
            }
        }

        if (errorMessage.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = errorMessage,
                color = Color.Red
            )
        }

        Spacer(modifier = Modifier.height(15.dp))

       //login button
        Image(
            painter = painterResource(id = R.drawable.login_button),
            contentDescription = "Login_button",
            modifier = Modifier
                .size(width = 221.dp, height = 65.dp)
                .clickable(enabled = !username.isEmpty() && password.length>=6) {
                    val credential = userCredentials.find { it.email == username || it.rollNumber == username || it.email.substringBefore("@") == username}
                    if (credential != null && credential.password == password) {
                        val passId = if (credential.role == "admin") "admin" else credential.rollNumber
                        onLoginClick(passId, password)
                        username = ""
                        password = ""
                        errorMessage = ""
                    } else {
                        errorMessage = "Invalid email or password"
                    }
                }
        )

    }
}