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
import com.example.idk.ui.Pages.IDKAlert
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

val LeaveList = mutableListOf<LeaveClass>(
    LeaveClass(
        empName = "Erwin Smith",
        empId = "1",
        department = "Administration",
        designation = "Prof",
        startDate = "25-04-2026",
        endDate = "30-04-2026",
        reason = "Diplomatic meeting with the Royal Government regarding campus funding.",
        status = "Accepted"
    ),

    LeaveClass(
        empName = "Hange Zoë",
        empId = "2",
        department = "Science & Research",
        designation = "Prof",
        startDate = "22-04-2026",
        endDate = "24-04-2026",
        reason = "Off-site field research on 'Abnormal' biological specimens.",
        status = "Pending"
    ),

    LeaveClass(
        empName = "Levi Ackerman",
        empId = "3",
        department = "Security",
        designation = "TA",
        startDate = "21-04-2026",
        endDate = "21-04-2026",
        reason = "Complete sanitization of the South Wing. Deep cleaning required.",
        status = "Accepted"
    ),

    LeaveClass(
        empName = "Armin Arlert",
        empId = "4",
        department = "Library & Information",
        designation = "AsstProf",
        startDate = "01-05-2026",
        endDate = "05-05-2026",
        reason = "Archival research at the coastal outpost library.",
        status = "Pending"
    ),

    LeaveClass(
        empName = "Dot Pyxis",
        empId = "5",
        department = "Management",
        designation = "AsstProf",
        startDate = "28-04-2026",
        endDate = "29-04-2026",
        reason = "Regional Chess Tournament and Strategic Consultation.",
        status = "Rejected"
    )
)

@Composable
fun Leaves(onBack: () -> Unit) {

    var showSuccessAlert by remember { mutableStateOf(false) }
    var msg by remember { mutableStateOf(value = "") }
    var alertTitle by remember { mutableStateOf(value = "Success!!") }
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
                    if (newStatus == "Accepted") {
                        val empIndex = globalEmployees.indexOfFirst { it.empId == Leave.empId }
                        if (empIndex != -1) {
                            val leavesLeftInt = globalEmployees[empIndex].leavesLeft.toIntOrNull() ?: 0
                            
                            val requestedDays = try {
                                val formatter = java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy")
                                val startDate = java.time.LocalDate.parse(Leave.startDate, formatter)
                                val endDate = java.time.LocalDate.parse(Leave.endDate, formatter)
                                val days = java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate).toInt()
                                if (days < 0) 0 else days + 1
                            } catch (e: Exception) { 1 }

                            if (leavesLeftInt >= requestedDays) {
                                globalEmployees[empIndex] = globalEmployees[empIndex].copy(
                                    status = "Inactive",
                                    leavesLeft = (leavesLeftInt - requestedDays).toString()
                                )
                                val index = slips.indexOf(Leave)
                                if (index != -1) {
                                    slips[index] = Leave.copy(status = newStatus)
                                    val globalIndex = LeaveList.indexOf(Leave)
                                    LeaveList[globalIndex] = Leave.copy(status = newStatus)
                                }
                                showSuccessAlert = true
                                msg = "Leave Accepted Successfully"
                                alertTitle = "Success!!"
                            } else {
                                showSuccessAlert = true
                                msg = "Insufficient leaves ($requestedDays requested, $leavesLeftInt left)"
                                alertTitle = "Error"
                            }
                        }
                    } else {
                        val index = slips.indexOf(Leave)
                        if (index != -1) {
                            slips[index] = Leave.copy(status = newStatus)
                            val globalIndex = LeaveList.indexOf(Leave)
                            LeaveList[globalIndex] = Leave.copy(status = newStatus)
                        }
                        val empIndex = globalEmployees.indexOfFirst { it.empId == Leave.empId }
                        if (empIndex != -1) {
                            globalEmployees[empIndex] = globalEmployees[empIndex].copy(status = "Active")
                        }
                        showSuccessAlert = true
                        msg = "Leave $newStatus Successfully"
                        alertTitle = "Success!!"
                    }
                })
            }
        }
        IDKAlert(
            showDialog = showSuccessAlert,
            message = msg,
            onDismiss = {
                showSuccessAlert = false
            },
            title = alertTitle

        )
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
        if (data.status == "Pending") {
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