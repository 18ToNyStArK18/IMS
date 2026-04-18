package com.example.idk.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.idk.R

data class EmployeeDetailsClass(
    val name: String,
    val qualifications: String,
    val designation: String,
    val salary: String,
    val employmentType: String,
    val status: String,
    val department: String,
    val papersPublished: String,
    val leavesLeft: String,
    val currentCourses: List<CourseDataForCard>
)

val drVedaVyas = EmployeeDetailsClass(
    name = "Dr. Veda Vyas",
    qualifications = "B.Tech, M.Tech, PhD",
    designation = "Professor",
    salary = "30 LPA",
    employmentType = "Permanent",
    status = "Active",
    department = "Department of Maths",
    papersPublished = "35",
    leavesLeft = "17",
    currentCourses = listOf(
        coursesList[0],
        coursesList[2],
        coursesList[4],
        coursesList[6],
        coursesList[8]
    )
)

@Composable
fun EmployeeDetails() {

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
                    .padding(start = 35.dp)
                    .size(45.dp)
                    .align(Alignment.CenterStart)
                    .clickable { }
            )
            Text(
                "Employee Details",
                modifier = Modifier.align(Alignment.Center),
                fontSize = 25.sp
            )
        }
        Spacer(modifier = Modifier.height(27.dp))
        EmpdetailsCard()
        Spacer(modifier = Modifier.height(37.dp))


        Text(
            "Courses Taken Currently",
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(start = 35.dp)
        )
        Spacer(modifier = Modifier.height(17.dp))
        LazyVerticalGrid(
            columns = GridCells.Fixed(2), // This forces the 2-column n*2 grid!
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(0.dp), // Spacing between rows
            horizontalArrangement = Arrangement.spacedBy(0.dp), // Spacing between rows
        ) {
            items(drVedaVyas.currentCourses) { data ->
                CourseCard(data)
            }
        }
    }
}

@Composable
fun EmpdetailsCard() {
    Box(modifier = Modifier.padding(start = 35.dp)) {
        Image(
            painter = painterResource(id = R.drawable.empdetailscard),
            contentDescription = null
        )
        Column(verticalArrangement = Arrangement.spacedBy(0.dp)) {
            Text(
                drVedaVyas.name,
                modifier = Modifier
                    .padding(start = 14.dp, top = 14.dp)
                    .width(180.dp),
                fontSize = 25.sp,
                fontWeight = FontWeight.SemiBold,
                lineHeight = 25.sp
            )
            Text(
                drVedaVyas.qualifications,
                modifier = Modifier
                    .padding(start = 18.dp)
                    .width(180.dp),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black.copy(alpha = 0.6f),
                lineHeight = 14.sp
            )
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 15.dp, top = 91.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
            ) {
                DetailBox(text = drVedaVyas.designation)
                DetailBox(text = drVedaVyas.salary)
            }

            Row(
            ) {
                DetailBox(text = drVedaVyas.employmentType)
                DetailBox(text = drVedaVyas.status)
            }

            DetailBox(
                text = drVedaVyas.department,
                isWide = true
            )
        }
        Box(modifier = Modifier.padding(start = 275.dp, top = 9.dp)) {
            Image(
                painter = painterResource(id = R.drawable.papers),
                contentDescription = null,

                )
            Text(
                text = drVedaVyas.papersPublished,
                fontSize = 35.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
                modifier = Modifier
                    .width(100.dp)
                    .padding(top = 14.dp),
                textAlign = TextAlign.Center
            )
        }
        Box(modifier = Modifier.padding(start = 290.dp, top = 143.dp)) {

            Image(
                painter = painterResource(id = R.drawable.leaves),
                contentDescription = null,

                )
            Text(
                text = drVedaVyas.leavesLeft,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .width(76.dp)
                    .padding(top = 14.dp),
                textAlign = TextAlign.Center
            )
        }
    }
}


@Composable
fun DetailBox(
    text: String,
    isWide: Boolean = false,
) {
    Box(
        modifier = Modifier
            .height(33.dp)
            .then(if (isWide) Modifier.width(231.dp) else Modifier.width(110.dp)),
    ) {
        Image(
            painter = painterResource(
                id = if (isWide) R.drawable.department else R.drawable.smallcardemp
            ),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
        )

        val scrollState = rememberScrollState()
        Text(
            text = text,
            fontSize = 14.sp,
            color = Color.Black,
            textAlign = TextAlign.Center,
            maxLines = 1,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 2.dp)
                .horizontalScroll(scrollState)
        )
    }
}