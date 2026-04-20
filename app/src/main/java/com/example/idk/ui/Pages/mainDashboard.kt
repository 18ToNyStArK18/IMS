package com.example.idk.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.PopupProperties
// IMPORTANT: This import connects your code to your 'res' folder
import com.example.idk.R
import androidx.compose.ui.unit.sp
import com.example.idk.ui.Screen
import com.example.idk.ui.Pages.globalNotifications
import com.example.idk.ui.Pages.globalStudents

@Composable
fun Dashboard(
    isAdminUser: Boolean = false,
    loggedInStudentRoll: String = "",
    onNotificationClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onLogoutClick: () -> Unit,
    onCoursesClick: () -> Unit,
    onHrClick: () -> Unit,
    onStudentManagementClick: () -> Unit,
    onSendAlertsClick: () -> Unit,
    onEmployeeClick: () -> Unit,
    onPayslipsClick: () -> Unit,
    onLeavesClick: () -> Unit,
    onAddPayrollClick: () -> Unit,
    onAddEmployeeClick: () -> Unit,
    onDetailNotificationClick: (Int) -> Unit,
    onStudentSelect: (String) -> Unit
){

    var unread by remember {mutableStateOf(value = true)}
    var searchtext by remember { mutableStateOf(value = "") }
    Column() {
        val greetingName = if (isAdminUser) {
            com.example.idk.ui.Pages.globalAdminName.value
        } else {
            val studentIndex = com.example.idk.ui.Pages.globalStudents.indexOfFirst { it.rollNumber == loggedInStudentRoll }
            if (studentIndex != -1) com.example.idk.ui.Pages.globalStudents[studentIndex].name.split(" ")[0] else "Student"
        }

        Spacer(modifier = Modifier.height(66.dp))
        Row(){
            Spacer(modifier = Modifier.width(25.dp))
            Column() {
                Text("Hi, $greetingName", modifier = Modifier.padding(start = 15.dp ),fontWeight = FontWeight.Bold, fontSize = 22.sp)
                Text("Welcome Back!!",modifier = Modifier.padding(start = 15.dp ), fontSize = 15.sp, color = Color(red = 102, green = 102,blue=102))
            }
            Spacer(modifier = Modifier.width(120.dp))
            if (isAdminUser) {
                if(!unread) {
                    Image(
                        painter = painterResource(id = R.drawable.bell),
                        contentDescription = "Bell_Icon",
                        modifier = Modifier
                            .size(34.dp, 34.dp)
                            .clickable {onNotificationClick()}
                    )
                }
                else{
                    Image(
                        painter = painterResource(id = R.drawable.bell_unread),
                        contentDescription = "Bell_Icon",
                        modifier = Modifier
                            .size(34.dp, 34.dp)
                            .clickable {onNotificationClick()}
                    )
                }
            }
            else {
                Image(
                    painter = painterResource(id = R.drawable.userprofile),
                    contentDescription = "User_Profile",
                    modifier = Modifier
                        .size(34.dp, 34.dp)
                        .clickable {onStudentSelect(loggedInStudentRoll)}
                )
            }
            Spacer(modifier = Modifier.width(15.dp))

            Image(
                painter = painterResource(id = R.drawable.settingsicon),
                contentDescription = "settings",
                modifier = Modifier
                    .size(34.dp, 34.dp)
                    .clickable {onSettingsClick()}
            )


            Spacer(modifier = Modifier.width(15.dp))
            Image(
                painter = painterResource(id = R.drawable.logout),
                contentDescription =    "logout",
                modifier = Modifier.clickable{onLogoutClick()}
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        val destinations = mutableListOf(
            "Courses" to onCoursesClick,
            "Student Management" to onStudentManagementClick,
            "Students" to onStudentManagementClick,
            "Settings" to onSettingsClick,
            "Notifications" to onNotificationClick,
            "Employees" to onEmployeeClick
        )

        if (isAdminUser) {
            destinations.addAll(listOf(
                "HR Dashboard" to onHrClick,
                "Send Alerts" to onSendAlertsClick,
                "Payslips" to onPayslipsClick,
                "Leaves" to onLeavesClick,
                "Add Payroll" to onAddPayrollClick,
                "Add Employee" to onAddEmployeeClick
            ))
        }

        val searchResults = if (searchtext.isNotBlank()) {
            destinations.filter { it.first.contains(searchtext, ignoreCase = true) }
        } else emptyList()

        Box(
            modifier = Modifier.fillMaxWidth()
        )
        {
            Image(
                painter = painterResource(id = R.drawable.searchbar),
                contentDescription = "SearchBar",
                modifier = Modifier
                    .fillMaxWidth()
            )
            BasicTextField(
                value = searchtext,
                onValueChange = { searchtext = it },
                modifier = Modifier
                    .padding(start = 54.dp, top = 13.dp).width(330.dp),
                singleLine = true,
                decorationBox = { innerTextField ->
                    if (searchtext.isEmpty()) {
                        Text(
                            text = "Enter where do you what to navigate to...",
                            color = Color.Gray,
                            fontSize = 13.sp,
                        )
                    }
                    innerTextField()
                }
            )
            Icon(
                painter = painterResource(id = R.drawable.search_icon),
                contentDescription = "Search_Icon",
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 56.19.dp)
                    .size(width = 18.61.dp, height = 18.61.dp)
                    .clickable {
                        searchResults.firstOrNull()?.let {
                            searchtext = ""
                            it.second()
                        }
                    }
            )

            Box(
                modifier = Modifier
                    .padding(top = 40.dp)
            ) {
                DropdownMenu(
                    expanded = searchResults.isNotEmpty(),
                    onDismissRequest = { },
                    offset = DpOffset(35.dp,0.dp),
                    modifier = Modifier.width(390.dp),
                    properties = PopupProperties(focusable = false)
                ) {
                    searchResults.distinctBy { it.second }.forEach { result ->
                        DropdownMenuItem(
                            text = { Text(result.first) },
                            onClick = {
                                searchtext = ""
                                result.second()
                            }
                        )
                    }
                }
            }
        }

        if (!isAdminUser) {
            Box(modifier = Modifier.padding(start = 45.dp) ){
                Image(
                    painter = painterResource(id=R.drawable.studentalerts),
                    contentDescription = null,
                )
                
                if (globalNotifications.isNotEmpty()) {
                    Box(modifier = Modifier.padding(top = 66.dp).width(360.dp).height(170.dp)) {
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            itemsIndexed(globalNotifications.reversed()) { index, notification ->
                                NotificationCard(
                                    data = notification,
                                    onClick = {onDetailNotificationClick(globalNotifications.size - index - 1)}
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(35.dp))
        Image(
            painter = painterResource(id = R.drawable.courses),
            contentDescription = "Courses",
            modifier = Modifier.fillMaxWidth().clickable{onCoursesClick()}
        )
        
        if (isAdminUser) {
            Spacer(modifier = Modifier.height(26.dp))
            Image(
                painter = painterResource(id = R.drawable.hr),
                contentDescription = "HR Dashboard",
                modifier = Modifier.fillMaxWidth().clickable{onHrClick()}
            )
        }

        if (isAdminUser) {
            Spacer(modifier = Modifier.height(26.dp))
            Image(
                painter = painterResource(id = R.drawable.studentmanagement),
                contentDescription = "Student Management",
                modifier = Modifier.fillMaxWidth().clickable { onStudentManagementClick() }
            )
        }

        if (isAdminUser) {
            Spacer(modifier = Modifier.height(26.dp))
            Image(
                painter = painterResource(id = R.drawable.sendalerts),
                contentDescription = "Send Alerts",
                modifier = Modifier.fillMaxWidth().clickable{onSendAlertsClick()}
            )
        } else {
            Spacer(modifier = Modifier.height(26.dp))
            Image(
                painter = painterResource(id = R.drawable.employeebutton),
                contentDescription = "Employees",
                modifier = Modifier.fillMaxWidth().clickable{onEmployeeClick()}
            )
        }
    }
}