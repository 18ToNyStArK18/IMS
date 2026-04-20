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
import com.example.idk.ui.Pages.IDKAlert
import com.example.idk.ui.Pages.CourseData
import com.example.idk.ui.Pages.LogisticRow
import com.example.idk.ui.Pages.globalStudents


@Composable
fun CourseDetiledPage(course: CourseData, onBack: () -> Unit, isAdminUser: Boolean = false, loggedInStudentRoll: String = "") {
    var showSuccessAlert by remember { mutableStateOf(false) }
    val logisticsList = remember { course.logistics.toMutableStateList() }
    Column(modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()))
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
                    .clickable { onBack()}
            )
            Text(
                course.title,
                modifier = Modifier.align(Alignment.Center),
                fontSize = 25.sp
            )
        }
        Row(modifier = Modifier.padding(top = 32.dp)) {
            Box(modifier = Modifier.padding(start = 30.dp)){
                Image(
                    painter = painterResource(id = R.drawable.takenby),
                    contentDescription = null

                )
                Column(){
                    Text("Taken by:", fontSize = 16.sp, modifier = Modifier.padding(start = 11.dp,top = 13.dp), fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(6.dp))
                    LazyColumn(
                        modifier = Modifier
                            .height(80.dp)
                            .width(244.dp)
                            .padding(end = 8.dp, start = 14.dp, bottom = 6.dp)
                    ) {
                        items(course.instructors) { instructor ->
                            Text(
                                text = "• $instructor",
                                fontSize = 14.sp,
                                color = Color.Black,
                                modifier = Modifier.padding(bottom = 2.dp)
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.weight(1f))
            Box(modifier = Modifier.padding(end = 25.dp)){
                Image(
                    painter = painterResource(id = R.drawable.courselogisticsellipse),
                    contentDescription = null
                )
                Column {
                    Text(course.courseCode, color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp,modifier = Modifier.padding(start = 25.dp,top = 35.dp))
                    Text(text = course.scheduleCode, color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 20.sp, modifier = Modifier.padding(start = 17.dp,top = 2.dp ))
                }
            }

        }
        Spacer(Modifier.height(19.dp))

        Text("Course Description:", fontSize =16.sp, fontWeight = FontWeight.SemiBold ,modifier = Modifier.padding(start = 30.dp))
        Spacer(Modifier.height(5.dp))
        Text(course.description, fontSize = 13.sp,modifier = Modifier.padding(start = 30.dp), lineHeight = 16.sp)

        Spacer(Modifier.height(19.dp))

        Text("Course Logistics:",modifier = Modifier.padding(start = 30.dp), fontWeight = FontWeight.SemiBold, fontSize = 16.sp)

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
                                    if(isAdminUser) logisticsList[index] = logistic.copy(field1 = newValue)
                                },
                                readOnly = !isAdminUser,
                                modifier = Modifier
                                    .width(165.dp)
                                    .padding(horizontal = 25.dp, vertical = 12.dp),
                                singleLine = true
                            )
                            BasicTextField(
                                value = logistic.field2,
                                onValueChange = { newValue ->
                                    if(isAdminUser) logisticsList[index] = logistic.copy(field2 = newValue)
                                },
                                readOnly = !isAdminUser,
                                modifier = Modifier
                                    .width(166.dp)
                                    .padding(horizontal = 25.dp, vertical = 12.dp),
                                singleLine = true
                            )
                        }
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    if (isAdminUser) {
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
        }
        if (isAdminUser) {
            Image(
                painter = painterResource(id = R.drawable.add_row),
                contentDescription = null,
                modifier = Modifier.padding(start =168.dp,top=10.dp, bottom = 10.dp).clickable{
                    logisticsList.add(LogisticRow("",""))
                }
            )
        }
        Spacer(Modifier.weight(1f))
        
        if (isAdminUser) {
            Image(
                painter = painterResource(id = R.drawable.savechanges),
                contentDescription = null,
                modifier = Modifier.padding(bottom = 38.dp,start= 30.dp ).clickable {
                    course.logistics.clear()
                    course.logistics.addAll(logisticsList)
                    showSuccessAlert = true
                }
            )
        } else {
            val studentIndex = globalStudents.indexOfFirst { it.rollNumber == loggedInStudentRoll }
            val student = if (studentIndex != -1) globalStudents[studentIndex] else null
            val isEnrolled = student?.currentCourses?.any { it.courseCode == course.courseCode } == true

            val buttonText = if (isEnrolled) "Drop Course" else "Add Course"
            var actionMessage by remember { mutableStateOf("") }

            Button(
                onClick = {
                    if (student != null) {
                        val updatedCourses = student.currentCourses.toMutableList()
                        if (isEnrolled) {
                            updatedCourses.removeAll { it.courseCode == course.courseCode }
                            actionMessage = "Course Dropped!"
                        } else {
                            updatedCourses.add(course)
                            actionMessage = "Course Added!"
                        }
                        globalStudents[studentIndex] = student.copy(currentCourses = updatedCourses)
                        showSuccessAlert = true
                    }
                },
                modifier = Modifier.padding(bottom = 38.dp, start = 30.dp, end = 30.dp).fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = if (isEnrolled) Color(0xFFD32F2F) else Color(0xFF388E3C)),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp)
            ) {
                Text(buttonText, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
        }
        IDKAlert(
            showDialog = showSuccessAlert,
            message = "Course Updated Successfully!" ,
            onDismiss = {
                showSuccessAlert = false
                onBack()
            },
            title = "Success!!"

        )
    }
}