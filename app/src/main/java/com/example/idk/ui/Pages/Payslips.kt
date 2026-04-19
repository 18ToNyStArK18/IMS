package com.example.idk.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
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

data class PaySlipClass(
    val empName: String,
    val department: String,
    val designation: String,
    val netAmount: String,
    val startDate: String,
    val empId: String,
    var status: String
)

val paySlipList = listOf(
    PaySlipClass(
        empName = "Kakashi Hatake",
        department = "Tactical Arts",
        designation = "Sixth Hokage",
        netAmount = "15,50,000",
        startDate = "01-10-2025",
        empId = "666001",
        status = "Accepted"
    ),
    PaySlipClass(
        empName = "Naruto Uzumaki",
        department = "Public Relations",
        designation = "Seventh Hokage",
        netAmount = "20,00,000",
        startDate = "10-10-2025",
        empId = "777007",
        status = "Accepted"
    ),
    PaySlipClass(
        empName = "Sasuke Uchiha",
        department = "Intelligence",
        designation = "Shadow Shinobi",
        netAmount = "12,00,000",
        startDate = "23-07-2025",
        empId = "000999",
        status = "Pending"
    ),
    PaySlipClass(
        empName = "Sakura Haruno",
        department = "Medical Sciences",
        designation = "Head Surgeon",
        netAmount = "14,00,000",
        startDate = "28-03-2025",
        empId = "111222",
        status = "Accepted"
    ),
    PaySlipClass(
        empName = "Shikamaru Nara",
        department = "Strategic Planning",
        designation = "Chief Advisor",
        netAmount = "18,00,000",
        startDate = "22-09-2025",
        empId = "001337",
        status = "Accepted"
    ),
    PaySlipClass(
        empName = "Jiraiya",
        department = "Literature & Arts",
        designation = "Senior Researcher",
        netAmount = "08,50,000",
        startDate = "11-11-2024",
        empId = "000003",
        status = "Rejected" // Probably too busy traveling!
    ),
    PaySlipClass(
        empName = "Tsunade Senju",
        department = "Administration",
        designation = "Professor Emeritus",
        netAmount = "19,00,000",
        startDate = "02-08-2024",
        empId = "000005",
        status = "Accepted"
    ),
    PaySlipClass(
        empName = "Itachi Uchiha",
        department = "Security Systems",
        designation = "Network Analyst",
        netAmount = "13,00,000",
        startDate = "09-06-2025",
        empId = "042069",
        status = "Accepted"
    ),
    PaySlipClass(
        empName = "Might Guy",
        department = "Physical Education",
        designation = "Lead Instructor",
        netAmount = "11,00,000",
        startDate = "01-01-2026",
        empId = "888888",
        status = "Accepted"
    ),
    PaySlipClass(
        empName = "Minato Namikaze",
        department = "Applied Physics",
        designation = "Hokage Professor",
        netAmount = "25,00,000",
        startDate = "25-01-2025",
        empId = "000004",
        status = "Accepted"
    )
)

@Composable
fun PaySlips(onBack: () -> Unit) {
    var searchtext by remember { mutableStateOf(value = "") }
    var isFilter by remember { mutableStateOf(value = false) }
    val slips = remember { paySlipList.toMutableStateList() }
    val filter = remember { mutableStateListOf<String>() }
    val slipsFiter = slips.filter { payslip ->
        val matchesSearch = payslip.empName.contains(searchtext, ignoreCase = true) ||
               payslip.empId.contains(searchtext) || searchtext == ""
        val matchesFilter = filter.isEmpty() || filter.contains(payslip.status)
        matchesSearch && matchesFilter
    }.sortedBy { payslip ->
        if (payslip.status == "Pending") 0 else 1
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
                "PaySlips",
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
            items(items = slipsFiter) { payslip ->
                PayslipCard(data = payslip, onStatusChange = { newStatus ->
                    // Find the index and update the list to trigger a redraw
                    val index = slips.indexOf(payslip)
                    if (index != -1) {
                        slips[index] = payslip.copy(status = newStatus)
                    }
                })
            }
        }
    }
}

@Composable
fun PayslipCard(data: PaySlipClass, onStatusChange: (String) -> Unit) {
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
                    append("Net Amt:")
                }
                append(" ${data.netAmount}")
            }, fontSize = 14.sp, lineHeight = 17.sp)
            Text(buildAnnotatedString {
                append("• ")
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                    append("Start Date:")
                }
                append(" ${data.startDate}")
            }, fontSize = 14.sp, lineHeight = 17.sp)
        }
        Text(
            text = "EMP ID: ${data.empId}",
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            modifier = Modifier.padding(top = 100.dp, start = 236.dp)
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