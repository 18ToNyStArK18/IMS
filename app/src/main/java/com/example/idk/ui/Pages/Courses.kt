package com.example.idk.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.idk.R
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.Alignment
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.ui.layout.ContentScale

data class LogisticRow(
    var field1: String = "",
    var field2: String = ""
)
data class CourseData(
    val title: String,
    val instructors: List<String>,
    val credits: String,
    val courseCode: String,
    val lechHours: String,
    val labHours: String,
    val type: String,
    val scheduleCode: String,
    val description: String,
    val logistics: MutableList<LogisticRow>
)

val allCourses = mutableListOf<CourseData>(
    CourseData(
        title = "Computer Graphics",
        instructors = listOf("Raghavendra GS", "Veda Vyas", "Ayush Daga"),
        credits = "4",
        courseCode = "CS7.302",
        type = "Elective",
        lechHours = "3",
        labHours = "2",
        scheduleCode = "05-03-02",
        description = "Advanced study of rendering pipelines, shaders, and 3D geometry...",
        logistics = mutableListOf(
            LogisticRow("Quiz 1", "10%"),
            LogisticRow("Midsem", "30%"),
            LogisticRow("Endsem", "60%")
        )
    ),
    CourseData(
        title = "Operating Systems",
        instructors = listOf("P. Krishna Reddy"),
        credits = "4",
        courseCode = "CS4.201",
        type = "Core",
        lechHours = "3",
        labHours = "3",
        scheduleCode = "02-01-04",
        description = "Comprehensive look at kernels, memory management, and file systems...",
        logistics = mutableListOf(LogisticRow("Project", "50%"), LogisticRow("Exam", "50%"))
    )
)

@Composable
fun Courses(isAdminUser: Boolean = false, onBack: () -> Unit, onCourseClick: (String) -> Unit, addCourseClick: () -> Unit) {
    var searchtext by remember { mutableStateOf(value = "") }
    val filteredCourses = remember(searchtext) {
        if (searchtext.isEmpty()) {
            allCourses
        } else {
            allCourses.filter { course ->
                course.title.contains(searchtext, ignoreCase = true) ||
                        course.courseCode.contains(searchtext, ignoreCase = true)
            }
        }
    }
    Column() {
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
                "Courses",
                modifier = Modifier.align(Alignment.Center),
                fontSize = 25.sp
            )
            if (isAdminUser) {
                Image(
                    painter = painterResource(id = R.drawable.plus),
                    contentDescription = null,
                    modifier = Modifier
                        .align(alignment = Alignment.CenterEnd)
                        .padding(end = 28.dp)
                        .clickable {addCourseClick()}
                )
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
        //search bar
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
                    .padding(start = 54.dp, top = 9.dp)
                    .width(320.dp),
                singleLine = true,
                decorationBox = { innerTextField ->
                    if (searchtext.isEmpty()) {
                        Text(
                            text = "Enter Course Name or code",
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
                    .clickable {}
            )
        }
        Spacer(modifier = Modifier.height(20.dp))
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(0.dp),
            horizontalArrangement = Arrangement.spacedBy(0.dp),
        ) {
            itemsIndexed(filteredCourses) { index,data ->
                CourseCard(data,onClick = { onCourseClick(data.courseCode) })
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun CourseCard(data: CourseData ,onClick: () -> Unit ) {
    Box(modifier = Modifier.fillMaxWidth().clickable{onClick()}.padding(start = 30.dp,bottom = 20.dp)) {
        Image(
            painter = painterResource(id = R.drawable.coursecard),
            contentDescription = null,
            contentScale = ContentScale.FillWidth
        )
        Column(verticalArrangement = Arrangement.spacedBy(0.dp)) {
            //Name + Credits
            Box(
                modifier = Modifier
                    .width(175.dp)
                    .padding(top = 11.dp)
            ) {
                Box(modifier = Modifier.height(50.dp)) {
                    val scrollState = rememberScrollState()
                    Text(
                        data.title,
                        modifier = Modifier
                            .width(126.dp)
                            .verticalScroll(scrollState)
                            .padding(start = 13.dp),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 13.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.creditscircle),
                        contentDescription = null
                    )
                    Text(
                        data.credits,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier.padding(start = 15.dp, top = 5.dp)
                    )
                    Text(
                        "Credits",
                        fontSize = 6.sp,
                        fontWeight = FontWeight.Light,
                        color = Color.White,
                        modifier = Modifier.padding(start = 8.dp, top = 18.dp)
                    )
                }
            }

            Text(
                data.instructors[0],
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.Black.copy(alpha = 0.8f),
                lineHeight = 16.sp,
                modifier = Modifier.padding(start = 13.dp)
            )
            //lech hours
            Text(
                "• ${data.lechHours} Lec Hours",
                lineHeight = 16.sp,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                modifier = Modifier.padding(start = 13.dp, bottom = 0.dp)
            )
            Text(
                "• ${data.labHours} Lab Hours",
                lineHeight = 16.sp,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                modifier = Modifier.padding(start = 13.dp)
            )
            Text(
                "• Type:  ${data.type}",
                lineHeight = 16.sp,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                modifier = Modifier.padding(start = 13.dp)
            )

            Text(
                data.courseCode,
                fontSize = 14.sp,
                fontWeight = FontWeight.Black,
                modifier = Modifier
                    .align(
                        Alignment.End
                    )
                    .padding(end = 11.dp, bottom = 8.dp)
            )
        }
    }
}
