package com.example.idk.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle

data class LeaveClass(
    val empName: String,
    val empId: String,
    val department: String,
    val designation: String,
    val startDate: String,
    val endDate: String,
    val reason: String,
    var status: String
)

val LeaveList = listOf(
    LeaveClass(
        empName = "Kakashi Hatake",
        empId = "666001",
        department = "Tactical Arts",
        designation = "Sixth Hokage",
        startDate = "01-02-2026",
        endDate = "02-02-2027",
        reason = "Extended research for the latest 'Icha Icha' novel tactics.",
        status = "Accepted"
    ),
    LeaveClass(
        empName = "Naruto Uzumaki",
        empId = "777007",
        department = "Public Relations",
        designation = "Seventh Hokage",
        startDate = "15-05-2026",
        endDate = "20-05-2026",
        reason = "Family vacation at the Hidden Leaf Hot Springs.",
        status = "Accepted"
    ),
    LeaveClass(
        empName = "Sasuke Uchiha",
        empId = "000999",
        department = "Intelligence",
        designation = "Shadow Shinobi",
        startDate = "10-06-2026",
        endDate = "10-12-2026",
        reason = "Investigating extra-dimensional threats in the Otsutsuki realm.",
        status = "Pending"
    ),
    LeaveClass(
        empName = "Sakura Haruno",
        empId = "111222",
        department = "Medical Sciences",
        designation = "Head Surgeon",
        startDate = "12-04-2026",
        endDate = "14-04-2026",
        reason = "Medical conference in the Land of Iron.",
        status = "Accepted"
    ),
    LeaveClass(
        empName = "Shikamaru Nara",
        empId = "001337",
        department = "Strategic Planning",
        designation = "Chief Advisor",
        startDate = "01-07-2026",
        endDate = "03-07-2026",
        reason = "Mandatory rest. Being a genius is such a drag.",
        status = "Accepted"
    ),
    LeaveClass(
        empName = "Might Guy",
        empId = "888888",
        department = "Physical Education",
        designation = "Lead Instructor",
        startDate = "20-08-2026",
        endDate = "25-08-2026",
        reason = "Intense youth recovery and training for a 500-lap handstand challenge.",
        status = "Pending"
    ),
    LeaveClass(
        empName = "Tsunade Senju",
        empId = "000005",
        department = "Administration",
        designation = "Professor Emeritus",
        startDate = "05-09-2026",
        endDate = "15-09-2026",
        reason = "Urgent business trip to the Tanzaku Quarters (Gambling).",
        status = "Rejected"
    ),
    LeaveClass(
        empName = "Itachi Uchiha",
        empId = "042069",
        department = "Security Systems",
        designation = "Network Analyst",
        startDate = "11-11-2026",
        endDate = "12-11-2026",
        reason = "Annual eye checkup for visual fatigue.",
        status = "Accepted"
    ),
    LeaveClass(
        empName = "Rock Lee",
        empId = "999999",
        department = "Physical Education",
        designation = "Senior Instructor",
        startDate = "10-10-2026",
        endDate = "11-10-2026",
        reason = "Joining Guy Sensei on his youthful recovery journey.",
        status = "Pending"
    ),
    LeaveClass(
        empName = "Orochimaru",
        empId = "000002",
        department = "Biological Research",
        designation = "Guest Lecturer",
        startDate = "31-10-2026",
        endDate = "01-11-2026",
        reason = "Field trip to collect rare botanical specimens.",
        status = "Pending"
    )
)

@Composable
fun Leaves(onBack: () -> Unit) {
    var searchtext by remember { mutableStateOf(value = "") }
    var isFilter by remember { mutableStateOf(value = false) }
    val slips = remember { LeaveList.toMutableStateList() }
    val filter = remember { mutableStateListOf<String>() }
    val slipsFiter = slips.filter { leave ->
        val matchesSearch = leave.empName.contains(searchtext, ignoreCase = true) ||
                leave.empId.contains(searchtext) || searchtext == ""
        val matchesFilter = filter.isEmpty() || filter.contains(leave.status)
        matchesSearch && matchesFilter
    }.sortedBy { leave ->
        if (leave.status == "Pending") 0 else 1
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
                    .padding(start = 35.dp)
                    .size(45.dp)
                    .align(Alignment.CenterStart)
                    .clickable { onBack()}
            )
            Text(
                "Leaves",
                modifier = Modifier.align(Alignment.Center),
                fontSize = 25.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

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
                    .width(280.dp),
                singleLine = true,
                decorationBox = { innerTextField ->
                    if (searchtext.isEmpty()) {
                        Text(
                            text = "Enter Employee ID / Name",
                            color = Color.Gray,
                            fontSize = 13.sp,
                        )
                    }
                    innerTextField()
                }
            )
            Icon(
                painterResource(id = R.drawable.filter),
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 90.dp)
                    .clickable { isFilter = !isFilter }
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
        if (isFilter) {
            Spacer(modifier = Modifier.height(16.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 40.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Image(
                        painter = painterResource(id = R.drawable.close),
                        contentDescription = "Close",
                        modifier = Modifier
                            .size(24.dp)
                            .clickable { isFilter = false }
                    )
                }
                // FILTER SECTION
                Text(
                    "Batches", fontSize = 18.sp, fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                FilterSection(
                    title = "Batches",
                    options = listOf("Pending", "Accepted", "Rejected"),
                    selectedItems = filter,
                    onToggle = { item ->
                        if (filter.contains(item)) filter.remove(item) else filter.add(
                            item
                        )
                    }
                )
            }
        }
        Spacer(Modifier.height(20.dp))
        LazyColumn(
            modifier = Modifier
                .padding(start = 10.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(bottom = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(items = slipsFiter) { Leave ->
                LeaveCard(data = Leave, onStatusChange = { newStatus ->
                    // Find the index and update the list to trigger a redraw
                    val index = slips.indexOf(Leave)
                    if (index != -1) {
                        slips[index] = Leave.copy(status = newStatus)
                    }
                })
            }
        }
    }
}

@Composable
fun LeaveCard(data: LeaveClass, onStatusChange: (String) -> Unit) {
    Box(modifier = Modifier.padding(start = 26.dp)) {
        Image(
            painter = painterResource(id = R.drawable.payslipcard),
            contentDescription = null,
        )
        Column(
            modifier = Modifier.padding(top = 18.dp, start = 16.dp),
            verticalArrangement = Arrangement.spacedBy(0.dp)
        ) {
            Text(
                text = data.empName,
                fontSize = 21.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(bottom = 11.dp)
            )
            Text(text = "• ${data.department}", fontSize = 14.sp, lineHeight = 17.sp)
            Text(text = "• ${data.designation}", fontSize = 14.sp, lineHeight = 17.sp)
            Text(text = buildAnnotatedString {
                append("• ")
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                    append("${data.startDate}")
                }
                append(" to ")
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                    append("${data.endDate}")
                }
            }, fontSize = 14.sp, lineHeight = 17.sp)
            Text(buildAnnotatedString {
                append("• ")
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                    append("Reason:")
                }
                append(" ${data.reason}")
            }, fontSize = 14.sp, lineHeight = 17.sp , maxLines = 1 , modifier = Modifier.width(318.dp).horizontalScroll(rememberScrollState()))
        }
        Text(
            text = "${data.empId}",
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            modifier = Modifier.padding(top = 19.dp, start = 213.dp)
        )
        Row(
            modifier = Modifier
                .padding(top = 145.dp, end = 50.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        )
        {
            Image(
                painter = painterResource(id = R.drawable.acceptbutton),
                contentDescription = null,
                modifier = Modifier.clickable { onStatusChange("Accepted") }
            )
            Image(
                painter = painterResource(id = R.drawable.rejectbutton),
                contentDescription = null,
                modifier = Modifier.clickable { onStatusChange("Rejected") }

            )
        }
        if (data.status == "Pending") {
            Image(
                painter = painterResource(id = R.drawable.pendingstate),
                contentDescription = null,
                modifier = Modifier.padding(start = 301.dp, top = 8.dp)
            )
        } else if (data.status == "Accepted") {
            Image(
                painter = painterResource(id = R.drawable.acceptedstate),
                contentDescription = null,
                modifier = Modifier.padding(start = 301.dp, top = 8.dp)
            )
        } else {
            Image(
                painter = painterResource(id = R.drawable.rejectedstate),
                contentDescription = null,
                modifier = Modifier.padding(start = 301.dp, top = 8.dp)
            )
        }
    }
}