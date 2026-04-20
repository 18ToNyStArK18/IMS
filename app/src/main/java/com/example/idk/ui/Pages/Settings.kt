package com.example.idk.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.idk.R
import com.example.idk.ui.Pages.globalStudents
@Composable
fun Settings(isAdminUser: Boolean, loggedInStudentRoll: String, onBack: () -> Unit){
    //need to add multiple languages
    //need to add multiple list
    var name by remember { 
        mutableStateOf(
            if (isAdminUser) com.example.idk.ui.Pages.globalAdminName.value
            else {
                val student = globalStudents.find { it.rollNumber == loggedInStudentRoll }
                student?.name?.split(" ")?.get(0) ?: "Student"
            }
        ) 
    }
    var notificationOn by remember { mutableStateOf(value=false) }
    var LocationOn by remember { mutableStateOf(value=false) }
    var LanguageOn by remember { mutableStateOf(value=false) }
    var DisplayNameOn by remember { mutableStateOf(value=false) }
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
                    .clickable {onBack() }
            )
            Spacer(modifier = Modifier.width(84.dp))
            Image(
                painter = painterResource(id = R.drawable.settings),
                contentDescription = "Notifications",
                modifier = Modifier
                    .padding(top = 50.dp)
                    .width(width = 139.dp),
                contentScale = ContentScale.FillWidth
            )
        }
        Box(modifier = Modifier.padding(start = 30.dp,top = 24.dp)){
            Image(
                painter = painterResource(id=R.drawable.settingbox),
                contentDescription = "Box"
            )
            Text("Language" , fontSize = 16.sp , modifier = Modifier.padding(start = 19.dp , top=8.dp))
            if(!LanguageOn) {
                Image(
                    painter = painterResource(id = R.drawable.dropdown),
                    contentDescription = "dropdown",
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 20.dp)
                        .clickable {
                            LanguageOn = !LanguageOn
                        }
                )
            }
            else{
                Image(
                    painter = painterResource(id = R.drawable.collapse),
                    contentDescription = "dropdown",
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 20.dp)
                        .clickable {
                            LanguageOn = !LanguageOn
                        }
                )
            }
        }
        if(LanguageOn){
            Box(modifier = Modifier.padding(start = 33.dp)) {
                Image(
                    painter = painterResource(id = R.drawable.dropdownoptions),
                    contentDescription = null,
                    )
                Column() {
                    Text(
                    "Language 1",
                    fontSize = 16.sp,
                    modifier = Modifier
                        .width(360.dp)
                        .padding(start = 19.dp, top = 5.dp)
                        .clickable {
                            LanguageOn = !LanguageOn
                        }
                    )
                    Text(
                        "Language 2",
                        fontSize = 16.sp,
                        modifier = Modifier
                            .width(360.dp)
                            .padding(start = 19.dp, top = 5.dp)
                            .clickable {
                                LanguageOn = !LanguageOn
                            }
                    )
                    Text(
                        "Language 3",
                        fontSize = 16.sp,
                        modifier = Modifier
                            .width(360.dp)
                            .padding(start = 19.dp, top = 5.dp)
                            .clickable {
                                LanguageOn = !LanguageOn
                            }
                    )
                    Text(
                        "Language 4",
                        fontSize = 16.sp,
                        modifier = Modifier
                            .width(360.dp)
                            .padding(start = 19.dp, top = 5.dp)
                            .clickable {
                                LanguageOn = !LanguageOn
                            }
                    )
                }

            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Box(modifier = Modifier.padding(start = 30.dp,top = 24.dp)){
            Image(
                painter = painterResource(id=R.drawable.settingbox),
                contentDescription = "Box"
            )
            Text("Location" , fontSize = 16.sp , modifier = Modifier.padding(start = 19.dp , top=8.dp))
            if(!LocationOn) {
                Image(
                    painter = painterResource(id = R.drawable.dropdown),
                    contentDescription = "dropdown",
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 20.dp)
                        .clickable {
                            LocationOn = !LocationOn
                        }
                )
            }
            else{
                Image(
                    painter = painterResource(id = R.drawable.collapse),
                    contentDescription = "dropdown",
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 20.dp)
                        .clickable {
                            LocationOn = !LocationOn
                        }
                )
            }
        }
        if(LocationOn){
            Box(modifier = Modifier.padding(start = 33.dp)) {
                Image(
                    painter = painterResource(id = R.drawable.dropdownoptions),
                    contentDescription = null,
                )
                Column() {
                    Text(
                        "Location 1",
                        fontSize = 16.sp,
                        modifier = Modifier
                            .width(360.dp)
                            .padding(start = 19.dp, top = 5.dp)
                            .clickable {
                                LocationOn = !LocationOn
                            }
                    )
                    Text(
                        "Location 2",
                        fontSize = 16.sp,
                        modifier = Modifier
                            .width(360.dp)
                            .padding(start = 19.dp, top = 5.dp)
                            .clickable {
                                LocationOn = !LocationOn
                            }
                    )
                    Text(
                        "Location 3",
                        fontSize = 16.sp,
                        modifier = Modifier
                            .width(360.dp)
                            .padding(start = 19.dp, top = 5.dp)
                            .clickable {
                                LocationOn = !LocationOn
                            }
                    )
                    Text(
                        "Location 4",
                        fontSize = 16.sp,
                        modifier = Modifier
                            .width(360.dp)
                            .padding(start = 19.dp, top = 5.dp)
                            .clickable {
                                LocationOn = !LocationOn
                            }
                    )
                }

            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Box(modifier = Modifier
            .padding(start = 30.dp, top = 24.dp)
            .clickable { DisplayNameOn = !DisplayNameOn }){
            Image(
                painter = painterResource(id=R.drawable.settingbox),
                contentDescription = "Box",
            )
            Text("Display Name" , fontSize = 16.sp , modifier = Modifier.padding(start = 19.dp , top=8.dp))
        }
        if(DisplayNameOn){
            Row(){
                Box(modifier = Modifier.padding(start = 44.dp , top=3.dp))
                {
                    Image(
                        painter = painterResource(id = R.drawable.displayname),
                        contentDescription = null,
                    )
                    BasicTextField(
                        value = name,
                        onValueChange = { name = it },
                        modifier = Modifier
                            .width(300.dp)
                            .padding(horizontal = 25.dp, vertical = 3.dp),
                        singleLine = true
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                Image(
                    painter = painterResource(id = R.drawable.confirm),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(end = 61.dp, top = 3.dp)
                        .clickable { 
                            DisplayNameOn = false
                            if (isAdminUser) {
                                com.example.idk.ui.Pages.globalAdminName.value = name
                            } else {
                                val studentIndex = globalStudents.indexOfFirst { it.rollNumber == loggedInStudentRoll }
                                if (studentIndex != -1) {
                                    val oldName = globalStudents[studentIndex].name
                                    val parts = oldName.split(" ", limit = 2)
                                    val newFullName = if (parts.size > 1) {
                                        name + " " + parts[1]
                                    } else {
                                        name
                                    }
                                    globalStudents[studentIndex] = globalStudents[studentIndex].copy(name = newFullName)
                                }
                            }
                        }
                )
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Box(modifier = Modifier.padding(start = 30.dp,top = 24.dp)){
            Image(
                painter = painterResource(id=R.drawable.settingbox),
                contentDescription = "Box"
            )
            Text("Notification Sound" , fontSize = 16.sp , modifier = Modifier.padding(start = 19.dp , top=8.dp))
            if(notificationOn) {
                Icon(
                    painter = painterResource(id = R.drawable.on),
                    contentDescription = "dropdown",
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 20.dp)
                        .size(width = 35.dp, height = 28.dp)
                        .clickable {
                            notificationOn = !notificationOn
                        }
                )
            }
            else {
                Icon(
                    painter = painterResource(id = R.drawable.off),
                    contentDescription = "dropdown",
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 20.dp)
                        .size(width = 35.dp, height = 28.dp)
                        .clickable {
                            notificationOn = !notificationOn
                        }
                )
            }
        }
    }
}