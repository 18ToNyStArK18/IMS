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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.idk.R
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import com.example.idk.ui.Pages.IDKAlert
import com.example.idk.ui.Pages.LogisticRow
import com.example.idk.ui.Pages.CourseData
import com.example.idk.ui.Pages.allCourses


@Composable
fun AddCourse(onBack: () -> Unit) {
    val logisticsList = remember {
        mutableStateListOf<LogisticRow>()
    }
    var showSuccessAlert by remember { mutableStateOf(false) }
    var alertMessage by remember { mutableStateOf("") }
    var title by remember { mutableStateOf("") }
    var code by remember { mutableStateOf("") }
    var des by remember { mutableStateOf("") }
    var takenByRaw by remember { mutableStateOf("") } // Comma separated
    var metricsRaw by remember { mutableStateOf("") } // Format: Lec - Lab - Credits
    var type by remember { mutableStateOf("") }

    Column(modifier = Modifier
        .fillMaxWidth()
        .verticalScroll(rememberScrollState()))
    {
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
                "Add Course",
                modifier = Modifier.align(Alignment.Center),
                fontSize = 25.sp
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Box(modifier = Modifier.padding(start = 30.dp)) {
            Image(
                painter = painterResource(id = R.drawable.coursename),
                contentDescription = null
            )
            BasicTextField(
                value = title,
                onValueChange = { title = it },
                modifier = Modifier
                    .width(390.dp)
                    .padding(horizontal = 25.dp, vertical = 40.dp),
                singleLine = true
            )
        }
        Box(modifier = Modifier.padding(start = 30.dp)) {
            Image(
                painter = painterResource(id = R.drawable.coursecode),
                contentDescription = null
            )
            BasicTextField(
                value = code,
                onValueChange = { code = it },
                modifier = Modifier
                    .width(390.dp)
                    .padding(horizontal = 25.dp, vertical = 40.dp),
                singleLine = true
            )
        }
        Box(modifier = Modifier.padding(start = 30.dp)) {
            Image(
                painter = painterResource(id = R.drawable.coursetype),
                contentDescription = null
            )
            BasicTextField(
                value = type,
                onValueChange = { type = it },
                modifier = Modifier
                    .width(390.dp)
                    .padding(horizontal = 25.dp, vertical = 40.dp),
                singleLine = true
            )
        }
        Box(modifier = Modifier.padding(start = 30.dp)) {
            Image(
                painter = painterResource(id = R.drawable.takenbycommaseperaed),
                contentDescription = null
            )
            BasicTextField(
                value = takenByRaw,
                onValueChange = { takenByRaw = it },
                modifier = Modifier
                    .width(390.dp)
                    .padding(horizontal = 25.dp, vertical = 40.dp),
                singleLine = true
            )
        }
        Box(modifier = Modifier.padding(start = 30.dp)) {
            Image(
                painter = painterResource(id = R.drawable.coursedes),
                contentDescription = null
            )
            BasicTextField(
                value = des,
                onValueChange = { des = it },
                modifier = Modifier
                    .width(390.dp)
                    .height(260.dp)
                    .padding(horizontal = 25.dp, vertical = 40.dp).verticalScroll(rememberScrollState()),
            )
        }
        Box(modifier = Modifier.padding(start = 30.dp)) {
            Image(
                painter = painterResource(id = R.drawable.coursemetric),
                contentDescription = null
            )
            BasicTextField(
                value =metricsRaw,
                onValueChange = { metricsRaw = it },
                modifier = Modifier
                    .width(390.dp)
                    .padding(horizontal = 25.dp, vertical = 40.dp),
                singleLine = true
            )
        }
        Text(
            "Course Logistics:",
            modifier = Modifier.padding(start = 30.dp),
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp
        )

        Spacer(Modifier.height(10.dp))
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {

            logisticsList.forEachIndexed { index, logistic ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(modifier = Modifier.padding(start = 30.dp)) {
                        Image(
                            painter = painterResource(id = R.drawable.coursedetails),
                            contentDescription = null
                        )

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            BasicTextField(
                                value = logistic.field1,
                                onValueChange = { newValue ->
                                    logisticsList[index] = logistic.copy(field1 = newValue)
                                },
                                modifier = Modifier
                                    .width(165.dp)
                                    .padding(horizontal = 25.dp, vertical = 12.dp),
                                singleLine = true
                            )
                            BasicTextField(
                                value = logistic.field2,
                                onValueChange = { newValue ->
                                    logisticsList[index] = logistic.copy(field2 = newValue)
                                },
                                modifier = Modifier
                                    .width(166.dp)
                                    .padding(horizontal = 25.dp, vertical = 12.dp),
                                singleLine = true
                            )
                        }
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    Image(
                        painter = painterResource(id = R.drawable.delete),
                        contentDescription = "Delete Row",
                        modifier = Modifier
                            .padding(end = 25.dp)
                            .clickable {
                                logisticsList.removeAt(index)
                            }
                    )
                }
            }
        }
        Image(
            painter = painterResource(id = R.drawable.add_row),
            contentDescription = null,
            modifier = Modifier
                .padding(start = 168.dp, top = 10.dp, bottom = 10.dp)
                .clickable {
                    logisticsList.add(LogisticRow("", ""))
                }
        )
        Spacer(Modifier.weight(1f))
        Image(
            painter = painterResource(id = R.drawable.add),
            contentDescription = null,
            modifier = Modifier
                .padding(bottom = 38.dp, start = 110.dp)
                .clickable {
                    if (title.isBlank() || code.isBlank() || des.isBlank() || takenByRaw.isBlank() || metricsRaw.isBlank() || type.isBlank()) {
                        alertMessage = "All fields must be filled!"
                        showSuccessAlert = true
                        return@clickable
                    }
                    val instructorsList = takenByRaw.split(",").map { it.trim() }.filter { it.isNotEmpty() }
                    val metricParts = metricsRaw.split("-").map { it.trim() }
                    val lech = metricParts.getOrNull(0)?.toIntOrNull()?.toString() ?: "0"
                    val lab = metricParts.getOrNull(1)?.toIntOrNull()?.toString() ?: "0"
                    val creds = metricParts.getOrNull(2)?.toIntOrNull()?.toString() ?: "0"

                    val newCourse = CourseData(
                        title = title,
                        instructors = instructorsList,
                        credits = creds,
                        courseCode = code,
                        lechHours = lech,
                        labHours = lab,
                        type = type,
                        scheduleCode = metricsRaw,
                        description = des,
                        logistics = logisticsList.toMutableList()
                    )
                    allCourses.add(newCourse)
                    alertMessage = "Course Added Succesfully"
                    showSuccessAlert = true
                }
        )
        IDKAlert(
            showDialog = showSuccessAlert,
            message = alertMessage,
            onDismiss = {
                showSuccessAlert = false
                if (alertMessage == "Course Added Succesfully") {
                    onBack()
                }
            },
            title = if (alertMessage == "All fields must be filled!") "Error" else "Success!!"
        )
    }
}
