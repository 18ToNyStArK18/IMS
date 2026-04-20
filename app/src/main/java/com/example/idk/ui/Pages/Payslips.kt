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
import com.example.idk.ui.Pages.IDKAlert
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle

const val ADMIN_PIN = "1234"

data class PaySlipClass(
    val empName: String,
    val department: String,
    val designation: String,
    val netAmount: String,
    val startDate: String,
    val empId: String,
    var status: String,
    var IFSC: String,
    var BankNumber: String,
)

val paySlipList = mutableListOf<PaySlipClass>(
    PaySlipClass(
        empName = "Erwin Smith",
        department = "Administration",
        designation = "Prof",
        netAmount = "400000.00",
        startDate = "01-04-2026",
        empId = "1",
        status = "Processed",
        IFSC = "SCBK0000001",
        BankNumber = "1234567"
    ),

    PaySlipClass(
        empName = "Hange Zoë",
        department = "Science & Research",
        designation = "Prof",
        netAmount = "350000.00",
        startDate = "01-04-2026",
        empId = "2",
        status = "Pending",
        IFSC = "SCBK0000002",
        BankNumber = "1234567"
    ),

    PaySlipClass(
        empName = "Levi Ackerman",
        department = "Security",
        designation = "TA",
        netAmount = "300000.00",
        startDate = "01-04-2026",
        empId = "3",
        status = "Processed",
        IFSC = "SCBK0000003",
        BankNumber = "1234567"
    ),

    PaySlipClass(
        empName = "Armin Arlert",
        department = "Library & Information",
        designation = "AsstProf",
        netAmount = "250000.00",
        startDate = "01-04-2026",
        empId = "4",
        status = "Pending",
        IFSC = "SCBK0000004",
        BankNumber = "1234567"
    )
)

@Composable
fun PaySlips(onBack: () -> Unit) {
    var showSuccessAlert by remember { mutableStateOf(false) }
    var msg by remember { mutableStateOf(value = "") }
    var alertTitle by remember { mutableStateOf(value = "Success") }
    var searchtext by remember { mutableStateOf(value = "") }
    var isFilter by remember { mutableStateOf(value = false) }
    var showPinDialog by remember { mutableStateOf(false) }
    var enteredPin by remember { mutableStateOf("") }
    var targetStatus by remember { mutableStateOf("") }
    var targetPayslip by remember { mutableStateOf<PaySlipClass?>(null) }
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
                    .clickable { onBack() }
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
                    targetStatus = newStatus
                    targetPayslip = payslip
                    enteredPin = ""
                    showPinDialog = true
                })
            }
        }
        IDKAlert(
            showDialog = showSuccessAlert,
            title = alertTitle,
            message = msg,
            onDismiss = {
                showSuccessAlert = false
            }
        )

        if (showPinDialog) {
            AuthPopup(
                onDismiss = { 
                    showPinDialog = false 
                    alertTitle = "Rejected"
                    msg = "Action Rejected (Timeout/Cancelled)"
                    showSuccessAlert = true
                },
                onOtpSubmit = { pin ->
                    showPinDialog = false
                    if (pin == ADMIN_PIN) {
                        val index = paySlipList.indexOf(targetPayslip)
                        if (index != -1) {
                            paySlipList[index] = targetPayslip!!.copy(status = targetStatus)
                            val slipindex = slips.indexOf(targetPayslip)
                            slips[slipindex] = targetPayslip!!.copy(status = targetStatus)
                        }
                        alertTitle = "Success"
                        showSuccessAlert = true
                        msg = "Payslip $targetStatus Successfully"
                    } else {
                        alertTitle = "Error"
                        showSuccessAlert = true
                        msg = "Incorrect PIN"
                    }
                }
            )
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