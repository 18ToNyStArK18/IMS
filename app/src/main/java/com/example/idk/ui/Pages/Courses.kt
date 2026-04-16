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
import androidx.compose.ui.layout.ContentScale

data class CourseDataForCard(
    val title: String,
    val instructors: String,
    val credits: String,
    val courseCode: String,
    val lechHours: String,
    val labHours: String,
    val type: String,
)

val coursesList = listOf(
    CourseDataForCard(
        title = "Computer Graphics",
        instructors = "Raghavendra GS",
        credits = "4",
        courseCode = "CS7.302",
        type = "Elective",
        lechHours = "3",
        labHours = "2",
    ),
    CourseDataForCard(
        title = "Operating Systems",
        instructors = "P. Krishna Reddy",
        credits = "4",
        courseCode = "CS4.201",
        type = "Core",
        lechHours = "3",
        labHours = "3",
    ),
    CourseDataForCard(
        title = "Machine Learning",
        instructors = "C.V. Jawahar",
        credits = "4",
        courseCode = "CS7.403",
        type = "Elective",
        lechHours = "3",
        labHours = "1.5",
    ),
    CourseDataForCard(
        title = "Convex Optimization",
        instructors = "P. Balaraman",
        credits = "2",
        courseCode = "MA5.101",
        type = "Math",
        lechHours = "3",
        labHours = "0",
    ),
    CourseDataForCard(
        title = "Full Stack Web Development",
        instructors = "Ramesh Loganathan",
        credits = "4",
        courseCode = "CS6.102",
        type = "Elective",
        lechHours = "2",
        labHours = "4",
    ),
    CourseDataForCard(
        title = "Distributed Systems",
        instructors = "Kishore Kothapalli",
        credits = "4",
        courseCode = "CS8.201",
        type = "Core",
        lechHours = "3",
        labHours = "1.5",
    ),
    CourseDataForCard(
        title = "3D Game Development",
        instructors = "Subba Reddy",
        credits = "2",
        courseCode = "CS7.315",
        type = "Elective",
        lechHours = "2",
        labHours = "3",
    ),
    CourseDataForCard(
        title = "Computer Networks",
        instructors = "Shatrunjay Rawat",
        credits = "4",
        courseCode = "CS5.204",
        type = "Core",
        lechHours = "3",
        labHours = "2",
    ),
    CourseDataForCard(
        title = "Database Management Systems",
        instructors = "Kamal Karlapalem",
        credits = "4",
        courseCode = "CS4.301",
        type = "Core",
        lechHours = "3",
        labHours = "2",
    ),
    CourseDataForCard(
        title = "Intro to Special Relativity",
        instructors = "V.V. Srinivasan",
        credits = "2",
        courseCode = "SC3.101",
        type = "Science",
        lechHours = "2",
        labHours = "0",
    )
)

@Composable
fun Courses() {
    var searchtext by remember { mutableStateOf(value = "") }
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
                    .clickable { }
            )
            Text(
                "Courses",
                modifier = Modifier.align(Alignment.Center),
                fontSize = 25.sp
            )
            Image(
                painter = painterResource(id = R.drawable.plus),
                contentDescription = null,
                modifier = Modifier
                    .align(alignment = Alignment.CenterEnd)
                    .padding(end = 28.dp)
                    .clickable {}
            )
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
                    .clickable {}
            )
        }
        Spacer(modifier = Modifier.height(20.dp))
        //all the course cards
        LazyVerticalGrid(
            columns = GridCells.Fixed(2), // This forces the 2-column n*2 grid!
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(0.dp), // Spacing between rows
            horizontalArrangement = Arrangement.spacedBy(0.dp), // Spacing between rows
        ) {
            items(coursesList) { data ->
                CourseCard(data)
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun CourseCard(data: CourseDataForCard) {
    Box(modifier = Modifier.fillMaxWidth().clickable{}.padding(start = 20.dp,bottom = 20.dp)) {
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

            //Main instructor name
            Text(
                data.instructors,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.Black.copy(alpha = 0.8f),
                lineHeight = 16.sp,
                modifier = Modifier.padding(start = 13.dp)
            )
//            Spacer(modifier = Modifier.height(7.dp))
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
