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

@Composable
fun LoginBox(
    // We pass the click action as a parameter so the component stays reusable
    onLoginClick: (String, String) -> Unit
) {
    // These 'remember' variables hold whatever the user types into the text fields
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var eye by remember { mutableStateOf(value = false) }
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
                    .width(330.dp) // Make this slightly smaller than the image width
                    .padding(horizontal = 25.dp, vertical = 50.dp),
                singleLine = true
            )
        }

        Spacer(modifier = Modifier.height(35.dp))

        //password input
        Box() { // Align content to the start by default
            // 1. The Background Image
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
                    .width(280.dp) // Narrowed slightly to make room for the eye on the right
                    .padding(bottom = 23.dp, start = 25.dp)
                    .align(alignment = Alignment.BottomStart), // Adjust this to match where the Figma text start
                visualTransformation = if (eye) VisualTransformation.None else PasswordVisualTransformation(),
                singleLine = true
            )

            // 3. The Eye Icon
            if(!eye) {
                Icon(
                    painter = painterResource(id = R.drawable.eye_icon),
                    contentDescription = "Toggle Password Visibility",
                    // Give it a tint if it's an SVG icon, or use Color.Unspecified to keep Figma color
                    modifier = Modifier
                        .padding(
                            end = 20.dp,
                            top = 10.dp,
                            bottom = 25.dp
                        ) // Distance from the right edge
                        .size(width = 19.95.dp, height = 12.91.dp)
                        .align(Alignment.BottomEnd) // This puts it on the right side
                        .clickable { eye = !eye }
                )
            }
            else {
                Icon(
                    painter = painterResource(id = R.drawable.visibility_off),
                    contentDescription = "Toggle Password Visibility",
                    // Give it a tint if it's an SVG icon, or use Color.Unspecified to keep Figma color
                    modifier = Modifier
                        .padding(
                            end = 15.dp,
                            top = 10.dp,
                            bottom = 20.dp
                        ) // Distance from the right edge
                        .size(width = 29.95.dp, height = 22.91.dp)
                        .align(Alignment.BottomEnd) // This puts it on the right side
                        .clickable { eye = !eye }
                )
            }
        }

        Spacer(modifier = Modifier.height(45.dp))

       //login button
        Image(
            painter = painterResource(id = R.drawable.login_button),
            contentDescription = "Login_button",
            modifier = Modifier
                .size(width = 221.dp, height = 65.dp)
                .clickable {
                    onLoginClick(username, password)
                    username = ""
                    password = ""
                }
        )
        Spacer(modifier = Modifier.height(35.dp))
        //signup
        Image(
            painter = painterResource(id = R.drawable.signup),
            contentDescription = "Login_button",
            modifier = Modifier
                .size(width = 274.dp, height = 26.dp)
                .clickable {
                    onLoginClick(username, password)
                }
        )
    }
}