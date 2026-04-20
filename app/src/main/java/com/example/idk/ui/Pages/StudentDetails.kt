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
import com.example.idk.ui.Pages.IDKAlert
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
    val rollNumber: String,
    val gradYear: String,
    val bloodGroup: String,
    val contactNo: String,
    val mailId: String,
    val parentName: String,
    val parentContactNo: String,
    val homeAddress: String,
    val currentCourses: List<CourseData>,
    val batchType: String,
    val batchYear: String,
    val branch: String,
)

@Composable
fun StudentDetails(isAdminUser: Boolean, data: StudentDetailsClass ,  onBack: () -> Unit , onCourseClick: (String)-> Unit) {
    var showDialog by remember { mutableStateOf(false) }
    var showSuccessAlert by remember { mutableStateOf(false) }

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
            if (isAdminUser) {
                Image(
                    painter = painterResource(id = R.drawable.edit),
                    contentDescription = "edit",
                    modifier = Modifier
                        .padding(end = 35.dp)
                        .size(45.dp)
                        .align(Alignment.CenterEnd)
                        .clickable { showDialog = true }
                )
            }

        }
        Spacer(modifier = Modifier.height(27.dp))
        StudentsCard(data)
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
            items(data.currentCourses) { data ->
                CourseCard(data, onClick = {onCourseClick(data.courseCode)})
            }
        }
    }

    if (showDialog) {
        EditBatchDialog(
            data = data,
            onDismissRequest = { showDialog = false },
            onSaveRequest = { selected ->
                if (selected.isNotEmpty()) {
                    val newType = when {
                        selected.startsWith("UG") -> "UG"
                        selected.startsWith("PG") -> "PG"
                        else -> "Alumni"
                    }
                    val newYear = if (selected.contains("2K")) "2K" + selected.substringAfter("2K") else ""

                    val prevYearInt = data.batchYear.replace("2K", "20").toIntOrNull()
                    val prevGradYearInt = data.gradYear.toIntOrNull()
                    val newYearInt = newYear.replace("2K", "20").toIntOrNull()

                    val newGradYear = if (newType == "Alumni") {
                        "N/A"
                    } else if (prevYearInt != null && prevGradYearInt != null && newYearInt != null) {
                        val diff = newYearInt - prevYearInt
                        (prevGradYearInt + diff).toString()
                    } else if (newYearInt != null) {
                        (newYearInt + if (newType == "UG") 4 else 2).toString()
                    } else {
                        data.gradYear
                    }

                    val index = globalStudents.indexOfFirst { it.rollNumber == data.rollNumber }
                    if (index != -1) {
                        globalStudents[index] = data.copy(
                            batchType = newType, 
                            batchYear = newYear,
                            gradYear = newGradYear
                        )
                        showSuccessAlert = true
                    }
                }
                showDialog = false
            }
        )
    }

    IDKAlert(
        showDialog = showSuccessAlert,
        title = "Success",
        message = "Batch successfully updated!",
        onDismiss = { showSuccessAlert = false }
    )
}

@Composable
fun SingleSelectFilterSection(
    options: List<String>,
    selectedItem: String,
    onSelect: (String) -> Unit
) {
    Column(modifier = Modifier.padding(vertical = 2.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        ) {
            options.forEach { option ->
                FilterChip(
                    text = option,
                    isSelected = selectedItem == option,
                    onClick = { onSelect(option) }
                )
            }
        }
    }
}

@Composable
fun EditBatchDialog(
    data: StudentDetailsClass,
    onDismissRequest: () -> Unit,
    onSaveRequest: (String) -> Unit
) {
    var selectedBatch by remember { mutableStateOf(
        if (data.batchYear.isNotEmpty()) data.batchType + data.batchYear else data.batchType
    ) }

    AlertDialog(
        onDismissRequest = onDismissRequest,
        title = {
            Text(text = "Change Batch", fontWeight = FontWeight.Bold)
        },
        text = {
            Column {
                Text(
                    "Batches", fontSize = 18.sp, fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                SingleSelectFilterSection(
                    options = listOf("UG2K25", "UG2K24", "UG2K23"),
                    selectedItem = selectedBatch,
                    onSelect = { selectedBatch = it }
                )

                SingleSelectFilterSection(
                    options = listOf("PG2K25", "PG2K24", "Alumni"),
                    selectedItem = selectedBatch,
                    onSelect = { selectedBatch = it }
                )
            }
        },
        confirmButton = {
            TextButton(onClick = { onSaveRequest(selectedBatch) }) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismissRequest) {
                Text("Cancel")
            }
        }
    )
}

@Composable
fun StudentsCard(data: StudentDetailsClass) {
    Box(modifier = Modifier.padding(start = 35.dp)) {
        Image(
            painter = painterResource(id = R.drawable.studentdetailscard),
            contentDescription = null
        )
        Column(verticalArrangement = Arrangement.spacedBy(0.dp)) {
            Text(
                data.name,
                modifier = Modifier
                    .padding(start = 14.dp, top = 14.dp)
                    .width(250.dp).horizontalScroll(rememberScrollState()),
                fontSize = 25.sp,
                fontWeight = FontWeight.SemiBold,
                lineHeight = 25.sp,
                maxLines = 1,

            )
            Text(
                data.department + " " + data.category,
                modifier = Modifier
                    .padding(start = 18.dp)
                    .width(180.dp).horizontalScroll(rememberScrollState()),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black.copy(alpha = 0.6f),
                lineHeight = 14.sp,
                maxLines = 1
            )
        }

        Box(modifier = Modifier.padding(start = 275.dp, top = 9.dp)) {
            Image(
                painter = painterResource(id = R.drawable.cgpa),
                contentDescription = null,

                )
            Text(
                text = data.cgpa,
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
                    Text(data.gradYear, textAlign = TextAlign.Center, modifier = Modifier.width(110.dp).padding(top = 22.dp))
                }
                Box(modifier = Modifier.padding(start = 8.dp )){
                    Image(
                        painter = painterResource(id = R.drawable.bloodgroup),
                        contentDescription = null,
                    )
                    Text(data.bloodGroup, textAlign = TextAlign.Center, modifier = Modifier.width(110.dp).padding(top = 22.dp))
                }

            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)){
                Box(modifier = Modifier.padding(start = 15.dp )){
                    Image(
                        painter = painterResource(id = R.drawable.contactnumber),
                        contentDescription = null,
                    )
                    Text(data.contactNo, textAlign = TextAlign.Center, fontSize = 14.sp,modifier = Modifier.width(110.dp).padding(top = 22.dp))
                }
                Box(modifier = Modifier.padding(start = 15.dp )){
                    Image(
                        painter = painterResource(id = R.drawable.mail),
                        contentDescription = null,
                    )
                    Text(data.mailId, textAlign = TextAlign.Center, fontSize = 14.sp, modifier = Modifier.width(240.dp).padding(top = 22.dp, start = 5.dp,end = 5.dp).horizontalScroll(rememberScrollState()), maxLines = 1)
                }

            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)){
                Box(modifier = Modifier.padding(start = 15.dp )){
                    Image(
                        painter = painterResource(id = R.drawable.parentsname),
                        contentDescription = null,
                    )
                    Text(data.parentName, fontSize = 14.sp, modifier = Modifier.width(200.dp).padding(top = 22.dp, start = 5.dp,end = 5.dp).horizontalScroll(rememberScrollState()), maxLines = 1)
                }
                Box(modifier = Modifier.padding(start = 15.dp )){
                    Image(
                        painter = painterResource(id = R.drawable.contactnumber),
                        contentDescription = null,
                    )
                    Text(data.parentContactNo, textAlign = TextAlign.Center, fontSize = 14.sp, modifier = Modifier.width(110.dp).padding(top = 22.dp, start = 5.dp,end = 5.dp).horizontalScroll(rememberScrollState()), maxLines = 1)
                }

            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)){
                Box(modifier = Modifier.padding(start = 15.dp )){
                    Image(
                        painter = painterResource(id = R.drawable.homeaddress),
                        contentDescription = null,
                    )
                    Text(data.homeAddress, fontSize = 14.sp, lineHeight = 20.sp, modifier = Modifier.width(350.dp).height(80.dp).padding(top = 22.dp, start = 5.dp,end = 5.dp).verticalScroll(rememberScrollState()))
                }

            }
        }
    }
}

