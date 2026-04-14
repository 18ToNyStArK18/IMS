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
fun Dashboard(){

    var unread by remember {mutableStateOf(value = true)}
    var searchtext by remember { mutableStateOf(value = "") }
    Column() {
        Spacer(modifier = Modifier.height(66.dp))
        Row(){
            Spacer(modifier = Modifier.width(25.dp))
            Text("Hello Vedavyas!!")
            Spacer(modifier = Modifier.width(120.dp))
            if(!unread) {
                Image(
                    painter = painterResource(id = R.drawable.bell),
                    contentDescription = "Bell_Icon",
                    modifier = Modifier
                        .size(34.dp, 34.dp)
                        .clickable {}
                )
            }
            else{
                Image(
                    painter = painterResource(id = R.drawable.bell_unread),
                    contentDescription = "Bell_Icon",
                    modifier = Modifier
                        .size(34.dp, 34.dp)
                        .clickable {}
                )
            }
            Spacer(modifier = Modifier.width(15.dp))

            Image(
                painter = painterResource(id = R.drawable.settings),
                contentDescription = "settings",
                modifier = Modifier
                    .size(34.dp, 34.dp)
                    .clickable {}
            )


            Spacer(modifier = Modifier.width(15.dp))
            Image(
                painter = painterResource(id = R.drawable.logout),
                contentDescription =    "logout"
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        //TODO: search box this is kindof wrong need to chnage it later
        Box(
            modifier = Modifier.fillMaxWidth()
        )
        {
            Image(
                painter = painterResource(id = R.drawable.searchbar),
                contentDescription = "SearchBar",
                modifier = Modifier
                    .size(width = 382.dp, 41.dp)
            )
            BasicTextField(
                value = searchtext,
                onValueChange = { searchtext = it },
                modifier = Modifier
                    .padding(start = 25.dp).width(330.dp),
                singleLine = true
            )
            Icon(
                painter = painterResource(id = R.drawable.search_icon),
                contentDescription = "Search_Icon",
                modifier = Modifier.align(Alignment.CenterEnd).padding(end = 11.19.dp).size(width = 18.61.dp , height = 18.61.dp)
            )
        }
        Spacer(modifier = Modifier.height(35.dp))
        Image(
            painter = painterResource(id = R.drawable.courses),
            contentDescription = "Courses",
            modifier = Modifier.padding(start =34.dp).size(370.dp,144.dp)
        )
        Spacer(modifier = Modifier.height(26.dp))
        Image(
            painter = painterResource(id = R.drawable.hr),
            contentDescription = "Courses"
        )
        Spacer(modifier = Modifier.height(26.dp))
        Image(
            painter = painterResource(id = R.drawable.studentmanagement),
            contentDescription = "Courses"
        )
        Spacer(modifier = Modifier.height(26.dp))
        Image(
            painter = painterResource(id = R.drawable.sendalerts),
            contentDescription = "Courses"
        )
    }
}