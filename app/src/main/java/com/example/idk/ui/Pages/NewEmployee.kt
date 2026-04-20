package com.example.idk.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.idk.R
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.graphics.vector.DefaultTrimPathEnd
import androidx.compose.ui.modifier.modifierLocalConsumer
import com.example.idk.ui.Pages.IDKAlert
import com.example.idk.ui.Pages.EmployeeDetailsClass
import com.example.idk.ui.Pages.globalEmployees
@Composable
fun NewEmployeeForm(onBack: () -> Unit){
    var showSuccessAlert by remember { mutableStateOf(false) }
    var alertMessage by remember { mutableStateOf("") }
    var FirstName by remember { mutableStateOf(value = "") }
    var LastName by remember { mutableStateOf(value = "") }
    var ContactEmail by remember { mutableStateOf(value = "") }
    var ContactNumber by remember { mutableStateOf(value = "") }
    var Role by remember { mutableStateOf(value = "") }
    var Department by remember { mutableStateOf(value = "") }
    var Salary by remember { mutableStateOf(value = "") }
    var papersPublished by remember { mutableStateOf(value = "") }
    var courses by remember { mutableStateOf(value = "") }
    var type by remember { mutableStateOf(value = "") }
    var qualifications by remember { mutableStateOf(value = "") }
    Column(modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState())){
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 48.dp)
                .height(45.dp)
        )
        {
            Image(
                painter = painterResource(id = R.drawable.back),
                contentDescription = "back",
                modifier = Modifier
                    .padding(start = 30.dp)
                    .size(45.dp)
                    .align(Alignment.CenterStart)
                    .clickable {onBack() }
            )
            Text(
                "New Employee",
                modifier = Modifier.align(Alignment.Center),
                fontSize = 25.sp
            )
        }
        Spacer(Modifier.height(25.dp))
        //First name
        Text("First Name",modifier = Modifier.padding(start = 40.dp))
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.padding(start = 40.dp)){
            Image(
                painter = painterResource(id = R.drawable.inputfield),
                contentDescription = null
            )
            BasicTextField(
                value = FirstName,
                onValueChange = { FirstName = it },
                modifier = Modifier
                    .width(350.dp)
                    .padding(horizontal = 25.dp, vertical = 18.dp),
                singleLine = true
            )
        }
        Spacer(Modifier.height(15.dp))
        //Last Name
        Text("Last Name",modifier = Modifier.padding(start = 40.dp))
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.padding(start = 40.dp)){
            Image(
                painter = painterResource(id = R.drawable.inputfield),
                contentDescription = null
            )
            BasicTextField(
                value = LastName,
                onValueChange = { LastName = it },
                modifier = Modifier
                    .width(350.dp)
                    .padding(horizontal = 25.dp, vertical = 18.dp),
                singleLine = true
            )
        }
        Spacer(Modifier.height(15.dp))

        //Contact mail
        Text("Contact Mail",modifier = Modifier.padding(start = 40.dp))
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.padding(start = 40.dp)){
            Image(
                painter = painterResource(id = R.drawable.inputfield),
                contentDescription = null
            )
            BasicTextField(
                value = ContactEmail,
                onValueChange = { ContactEmail = it },
                modifier = Modifier
                    .width(350.dp)
                    .padding(horizontal = 25.dp, vertical = 18.dp),
                singleLine = true
            )
        }
        Spacer(Modifier.height(15.dp))

        //Qualifications
        Text("Qualifications",modifier = Modifier.padding(start = 40.dp))
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.padding(start = 40.dp)){
            Image(
                painter = painterResource(id = R.drawable.inputfield),
                contentDescription = null
            )
            BasicTextField(
                value =qualifications,
                onValueChange = { qualifications = it },
                modifier = Modifier
                    .width(350.dp)
                    .padding(horizontal = 25.dp, vertical = 18.dp),
                singleLine = true
            )
        }
        Spacer(Modifier.height(15.dp))

        //Role
        Text("Role",modifier = Modifier.padding(start = 40.dp))
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.padding(start = 40.dp)){
            Image(
                painter = painterResource(id = R.drawable.inputfield),
                contentDescription = null
            )
            BasicTextField(
                value = Role,
                onValueChange = { Role = it },
                modifier = Modifier
                    .width(350.dp)
                    .padding(horizontal = 25.dp, vertical = 18.dp),
                singleLine = true
            )
        }
        Spacer(Modifier.height(15.dp))

        //Department
        Text("Department",modifier = Modifier.padding(start = 40.dp))
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.padding(start = 40.dp)){
            Image(
                painter = painterResource(id = R.drawable.inputfield),
                contentDescription = null
            )
            BasicTextField(
                value = Department,
                onValueChange = { Department = it },
                modifier = Modifier
                    .width(350.dp)
                    .padding(horizontal = 25.dp, vertical = 18.dp),
                singleLine = true
            )
        }
        Spacer(Modifier.height(15.dp))

        //Salary
        Text("Salary",modifier = Modifier.padding(start = 40.dp))
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.padding(start = 40.dp)){
            Image(
                painter = painterResource(id = R.drawable.inputfield),
                contentDescription = null
            )
            BasicTextField(
                value = Salary,
                onValueChange = { Salary = it },
                modifier = Modifier
                    .width(350.dp)
                    .padding(horizontal = 25.dp, vertical = 18.dp),
                singleLine = true
            )
        }
        Spacer(Modifier.height(15.dp))

        //Papers Publised
        Text("Papers published",modifier = Modifier.padding(start = 40.dp))
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.padding(start = 40.dp)){
            Image(
                painter = painterResource(id = R.drawable.inputfield),
                contentDescription = null
            )
            BasicTextField(
                value = papersPublished,
                onValueChange = { papersPublished = it },
                modifier = Modifier
                    .width(350.dp)
                    .padding(horizontal = 25.dp, vertical = 18.dp),
                singleLine = true
            )
        }
        Spacer(Modifier.height(15.dp))

        //Courses
        Text("Courses Taken(comma seperated)",modifier = Modifier.padding(start = 40.dp))
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.padding(start = 40.dp)){
            Image(
                painter = painterResource(id = R.drawable.inputfield),
                contentDescription = null
            )
            BasicTextField(
                value = courses,
                onValueChange = { courses = it },
                modifier = Modifier
                    .width(350.dp)
                    .padding(horizontal = 25.dp, vertical = 18.dp),
                singleLine = true
            )
        }
        Spacer(Modifier.height(15.dp))

        //Type
        Text("Type ",modifier = Modifier.padding(start = 40.dp))
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.padding(start = 40.dp)){
            Image(
                painter = painterResource(id = R.drawable.inputfield),
                contentDescription = null
            )
            BasicTextField(
                value =type,
                onValueChange = { type = it },
                modifier = Modifier
                    .width(350.dp)
                    .padding(horizontal = 25.dp, vertical = 18.dp),
                singleLine = true
            )
        }
        Spacer(Modifier.weight(1f))
        Image(
            painter = painterResource(id = R.drawable.add),
            contentDescription = "Add New Employee",
            modifier = Modifier.padding(top=30.dp,start=110.dp,bottom = 30.dp).clickable{
                if (FirstName.isBlank() || LastName.isBlank() || ContactEmail.isBlank() || ContactNumber.isBlank() || Role.isBlank() || Department.isBlank() || Salary.isBlank() || papersPublished.isBlank() || courses.isBlank() || type.isBlank() || qualifications.isBlank()) {
                    alertMessage = "All fields must be filled!"
                    showSuccessAlert = true
                    return@clickable
                }
                val emp = EmployeeDetailsClass(
                    name = FirstName + LastName,
                    qualifications = qualifications,
                    designation = Role,
                    salary = Salary,
                    employmentType = type,
                    status = "Active",
                    department = Department,
                    papersPublished = papersPublished,
                    leavesLeft = "30",
                    currentCourses = courses,
                    empId = (globalEmployees.size+ 1).toString(),
                    contactEmail = ContactEmail
                )
                globalEmployees.add(emp)
                alertMessage = "Employee Added Successfully!"
                showSuccessAlert = true
            }
        )
        IDKAlert(
            showDialog = showSuccessAlert,
            message = alertMessage,
            onDismiss = {
                showSuccessAlert = false
                if (alertMessage == "Employee Added Successfully!") {
                    onBack()
                }
            },
            title = if (alertMessage == "All fields must be filled!") "Error" else "Success!!"

        )
    }

}
