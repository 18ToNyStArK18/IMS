package com.example.idk.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
// IMPORTANT: This import connects your code to your 'res' folder
import com.example.idk.R

@Composable
fun LoginBox(
    // We pass the click action as a parameter so the component stays reusable
    onLoginClick: (String, String) -> Unit
) {
    // These 'remember' variables hold whatever the user types into the text fields
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp), // Overall padding from the edges of the screen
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
            // This is the actual functional input
            BasicTextField(
                value = username,
                onValueChange = { username = it },
                modifier = Modifier
                    .width(300.dp) // Make this slightly smaller than the image width
                    .padding(horizontal = 20.dp, vertical = 50.dp),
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
            BasicTextField(
                value = password,
                onValueChange = { password = it },
                modifier = Modifier
                    .width(300.dp)
                    .padding(horizontal = 20.dp, vertical = 53.dp),
                visualTransformation = PasswordVisualTransformation(), // Hides text
                singleLine = true
            )
        }

        Spacer(modifier = Modifier.height(45.dp))

       //login button
        Image(
            painter = painterResource(id = R.drawable.login_button),
            contentDescription = "Login_button",
            modifier = Modifier.size(width = 221.dp, height = 65.dp).clickable {
                onLoginClick(username,password)
            }
        )
        Spacer(modifier = Modifier.height(35.dp))
        //signup
        Image(
            painter = painterResource(id = R.drawable.signup),
            contentDescription = "Login_button",
            modifier = Modifier.size(width = 274.dp, height = 26.dp).clickable {
                onLoginClick(username,password)
            }
        )
    }
}