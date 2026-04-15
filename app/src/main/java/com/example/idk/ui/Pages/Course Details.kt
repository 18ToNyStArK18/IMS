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

data class LogisticRow(
    var field1: String = "",
    var field2: String = ""
)

data class CourseDetails(
    val title: String,
    val instructors: List<String>,
    val courseCode: String,
    val scheduleCode: String,
    val description: String,
    val logistics: MutableList<LogisticRow>
)
val computerGraphicsCourse = CourseDetails(
    title = "Computer Graphics",
    instructors = listOf(
        "Raghavendra GS",
        "Veda Vyas",
        "Ayush Daga",
        "Spooder Man"
    ),
    courseCode = "CS7.302",
    scheduleCode = "05-03-02",
    description = "Lorem ipsum dolor sit amet consectetur adipiscing elit quisque faucibus ex sapien vitae pellentesque sem placerat in id cursus mi pretium tellus duis convallis tempus leo eu aenean sed diam urna tempor pulvinar vivamus fringilla lacus nec metus bibendum egestas iaculis massa nisl malesuada lacinia integer nunc posuere ut hendrerit semper vel class aptent taciti sociosqu ad litora torquent per conubia nostra inceptos himenaeos orci varius natoque penatibus et magnis dis parturient montes nascetur ridiculus mus donec rhoncus eros lobortis nulla molestie mattis scelerisque maximus eget fermentum odio phasellus non purus est efficitur laoreet mauris pharetra vestibulum fusce dictum risus.",
    logistics = mutableListOf(
        LogisticRow(field1 = "Quiz 1", field2 = "10%"),
        LogisticRow(field1 = "Quiz 2", field2 = "20%"),
        LogisticRow(field1 = "Midsem", field2 = "30%"),
        LogisticRow(field1 = "Endsem", field2 = "40%")
    )
)
@Composable
fun CourseDetiledPage(){
    val logisticsList = remember {
        computerGraphicsCourse.logistics.toMutableStateList()
    }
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
                    .clickable { }
            )
            Text(
                computerGraphicsCourse.title,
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
                        items(computerGraphicsCourse.instructors) { instructor ->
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
                    Text(computerGraphicsCourse.courseCode, color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp,modifier = Modifier.padding(start = 25.dp,top = 35.dp))
                    Text(text = computerGraphicsCourse.scheduleCode, color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 20.sp, modifier = Modifier.padding(start = 17.dp,top = 2.dp ))
                }
            }

        }
        Spacer(Modifier.height(19.dp))

        Text("Course Description:", fontSize =16.sp, fontWeight = FontWeight.SemiBold ,modifier = Modifier.padding(start = 30.dp))
        Spacer(Modifier.height(5.dp))
        Text(computerGraphicsCourse.description, fontSize = 13.sp,modifier = Modifier.padding(start = 30.dp), lineHeight = 16.sp)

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
            modifier = Modifier.padding(start =168.dp,top=10.dp, bottom = 10.dp).clickable{
                logisticsList.add(LogisticRow("",""))
            }
        )
        Spacer(Modifier.weight(1f))
        Image(
            painter = painterResource(id = R.drawable.savechanges),
            contentDescription = null,
            modifier = Modifier.padding(bottom = 38.dp,start= 30.dp ).clickable {
                computerGraphicsCourse.logistics.clear()
                computerGraphicsCourse.logistics.addAll(logisticsList)
            }
        )
    }
}