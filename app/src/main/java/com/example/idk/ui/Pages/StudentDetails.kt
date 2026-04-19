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
import androidx.compose.foundation.verticalScroll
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

data class StudentDetailsClass(
    val name: String,
    val department: String,
    val category: String, // e.g., "JEE", "DASA", "UGEE"
    val cgpa: String,
    val gradYear: String,
    val bloodGroup: String,
    val contactNo: String,
    val mailId: String,
    val parentName: String,
    val parentContactNo: String,
    val homeAddress: String,
    val currentCourses: List<CourseData> // Reusing your existing Course class
)
val luffyProfile = StudentDetailsClass(
    name = "Bysani Veda Vyas",
    department = "Computer Science",
    category = "JEE",
    cgpa = "9.66", // From your academic records!
    gradYear = "2028",
    bloodGroup = "O+",
    contactNo = "9876543210",
    mailId = "vedavyas.bysani@students.iiit.ac.in",
    parentName = "B. Chandra Sekhar",
    parentContactNo = "9123456789",
    homeAddress = "IIIT Hyderabad, Gachibowli, Telangana, 500032",
    currentCourses = listOf(
        allCourses[0],
        allCourses[1]
    )
)
@Composable
fun StudentDetails(onBack: () -> Unit) {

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
                    .clickable { onBack()}
            )
            Text(
                "Student Details",
                modifier = Modifier.align(Alignment.Center),
                fontSize = 25.sp
            )
            Image(
                painter = painterResource(id = R.drawable.edit),
                contentDescription = null,
                modifier = Modifier.align(Alignment.CenterEnd).padding(end = 20.dp ).clickable{}
            )
        }
        Spacer(modifier = Modifier.height(27.dp))
        StudentsCard()
        Spacer(modifier = Modifier.height(37.dp))


        Text(
            "Courses Taken Currently",
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(start = 35.dp)
        )
        Spacer(modifier = Modifier.height(17.dp))
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(0.dp),
            horizontalArrangement = Arrangement.spacedBy(0.dp), 
        ) {
            items(drVedaVyas.currentCourses) { data ->
                CourseCard(data, onClick = {})
            }
        }
    }
}

@Composable
fun StudentsCard() {
    Box(modifier = Modifier.padding(start = 35.dp)) {
        Image(
            painter = painterResource(id = R.drawable.studentdetailscard),
            contentDescription = null
        )
        Column(verticalArrangement = Arrangement.spacedBy(0.dp)) {
            Text(
                luffyProfile.name,
                modifier = Modifier
                    .padding(start = 14.dp, top = 14.dp)
                    .width(250.dp).horizontalScroll(rememberScrollState()),
                fontSize = 25.sp,
                fontWeight = FontWeight.SemiBold,
                lineHeight = 25.sp,
                maxLines = 1,

            )
            Text(
                luffyProfile.department + " " + luffyProfile.category,
                modifier = Modifier
                    .padding(start = 18.dp)
                    .width(180.dp),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black.copy(alpha = 0.6f),
                lineHeight = 14.sp
            )
        }

        Box(modifier = Modifier.padding(start = 275.dp, top = 9.dp)) {
            Image(
                painter = painterResource(id = R.drawable.cgpa),
                contentDescription = null,

                )
            Text(
                text = luffyProfile.cgpa,
                fontSize = 30.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
                modifier = Modifier
                    .width(100.dp)
                    .padding(top = 24.dp),
                textAlign = TextAlign.Center
            )
        }
        Column(modifier = Modifier.padding(top = 70.dp), verticalArrangement = Arrangement.spacedBy(3.dp)){
            Row(horizontalArrangement = Arrangement.spacedBy(14.dp)){
                Box(modifier = Modifier.padding(start = 15.dp )){
                    Image(
                        painter = painterResource(id = R.drawable.yearofgrad),
                        contentDescription = null,
                    )
                    Text(luffyProfile.gradYear, textAlign = TextAlign.Center, modifier = Modifier.width(110.dp).padding(top = 22.dp))
                }
                Box(modifier = Modifier.padding(start = 8.dp )){
                    Image(
                        painter = painterResource(id = R.drawable.bloodgroup),
                        contentDescription = null,
                    )
                    Text(luffyProfile.bloodGroup, textAlign = TextAlign.Center, modifier = Modifier.width(110.dp).padding(top = 22.dp))
                }

            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)){
                Box(modifier = Modifier.padding(start = 15.dp )){
                    Image(
                        painter = painterResource(id = R.drawable.contactnumber),
                        contentDescription = null,
                    )
                    Text(luffyProfile.contactNo, textAlign = TextAlign.Center, fontSize = 14.sp,modifier = Modifier.width(110.dp).padding(top = 22.dp))
                }
                Box(modifier = Modifier.padding(start = 15.dp )){
                    Image(
                        painter = painterResource(id = R.drawable.mail),
                        contentDescription = null,
                    )
                    Text(luffyProfile.mailId, textAlign = TextAlign.Center, fontSize = 14.sp, modifier = Modifier.width(240.dp).padding(top = 22.dp, start = 5.dp,end = 5.dp).horizontalScroll(rememberScrollState()), maxLines = 1)
                }

            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)){
                Box(modifier = Modifier.padding(start = 15.dp )){
                    Image(
                        painter = painterResource(id = R.drawable.parentsname),
                        contentDescription = null,
                    )
                    Text(luffyProfile.parentName, fontSize = 14.sp, modifier = Modifier.width(200.dp).padding(top = 22.dp, start = 5.dp,end = 5.dp).horizontalScroll(rememberScrollState()), maxLines = 1)
                }
                Box(modifier = Modifier.padding(start = 15.dp )){
                    Image(
                        painter = painterResource(id = R.drawable.contactnumber),
                        contentDescription = null,
                    )
                    Text(luffyProfile.parentContactNo, textAlign = TextAlign.Center, fontSize = 14.sp, modifier = Modifier.width(110.dp).padding(top = 22.dp, start = 5.dp,end = 5.dp).horizontalScroll(rememberScrollState()), maxLines = 1)
                }

            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)){
                Box(modifier = Modifier.padding(start = 15.dp )){
                    Image(
                        painter = painterResource(id = R.drawable.homeaddress),
                        contentDescription = null,
                    )
                    Text(luffyProfile.homeAddress, fontSize = 14.sp, lineHeight = 20.sp, modifier = Modifier.width(350.dp).height(80.dp).padding(top = 22.dp, start = 5.dp,end = 5.dp).verticalScroll(rememberScrollState()))
                }

            }
        }
    }
}

