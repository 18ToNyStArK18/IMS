package com.example.idk.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.idk.R
import androidx.compose.foundation.text.BasicTextField
import com.example.idk.ui.Pages.IDKAlert
import com.example.idk.ui.Pages.NotificationData
import com.example.idk.ui.Pages.globalNotifications
@Composable
fun NewAlert(onBack: () -> Unit) {
    var showSuccessAlert by remember { mutableStateOf(false) }
    var alertMessage by remember { mutableStateOf("") }
    var title by remember{mutableStateOf(value = "")}
    var content by remember { mutableStateOf("") }
    Column(){
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(
                painter = painterResource(id = R.drawable.back),
                contentDescription = "back",
                modifier = Modifier
                    .padding(start = 30.dp, top = 48.dp)
                    .size(45.dp)
                    .clickable { onBack()}
            )
            Spacer(modifier = Modifier.width(102.dp))
            Image(
                painter = painterResource(id = R.drawable.new_alert),
                contentDescription = "Notifications",
                modifier = Modifier
                    .padding(top = 50.dp),
                contentScale = ContentScale.FillWidth
            )
        }

        Spacer(modifier = Modifier.height(36.dp))
        Box(){
            Image(
            painter = painterResource(id = R.drawable.alerttitle),
            contentDescription = "AlertTitle",
            modifier = Modifier
                .padding(start = 40.dp),
            contentScale = ContentScale.FillWidth
            )
            BasicTextField(
                value = title,
                onValueChange = { title = it },
                modifier = Modifier
                    .width(380.dp)
                    .padding(start = 65.dp, bottom = 50.dp , top = 55.dp),
                singleLine = true
            )
        }
        Spacer(modifier = Modifier.height(10.dp))

        Box() {
            Image(
                painter = painterResource(id = R.drawable.alertbody),
                contentDescription = "AlertTitle",
                modifier = Modifier
                    .padding(start = 40.dp),
                contentScale = ContentScale.FillWidth
            )
            BasicTextField(
                value = content,
                onValueChange = { content = it },
                modifier = Modifier
                    .width(380.dp)
                    .height(150.dp)
                    .padding(start = 65.dp, bottom = 50.dp , top = 50.dp),
                maxLines = 8
            )
        }
        Spacer(modifier = Modifier.weight(1f))
        Image(
            painter = painterResource(id= R.drawable.sendalertbutton),
            contentDescription = "Send Alert Button",
            modifier = Modifier.padding(start = 25.dp, bottom = 50.dp).clickable{
                if (title.isBlank() || content.isBlank()) {
                    alertMessage = "All fields must be filled!"
                    showSuccessAlert = true
                    return@clickable
                }
                val alert = NotificationData(
                    title = title,
                    message = content,
                )
                globalNotifications.add(alert)
                alertMessage = "Alert Sent Succesfully"
                showSuccessAlert = true
            }
        )
        IDKAlert(
            showDialog = showSuccessAlert,
            message = alertMessage,
            onDismiss = {
                showSuccessAlert = false
                if (alertMessage == "Alert Sent Succesfully") {
                    onBack()
                }
            },
            title = if (alertMessage == "All fields must be filled!") "Error" else "Success!!"

        )
    }




}

