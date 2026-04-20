package com.example.idk.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.idk.R
import com.example.idk.ui.Pages.IDKAlert
import com.example.idk.ui.Pages.EmployeeDetailsClass
import com.example.idk.ui.Pages.globalEmployees
import com.example.idk.ui.Pages.paySlipList

@Composable
fun Employee(isAdminUser: Boolean = false, onBack: () -> Unit, onEmployeeClick: (String) -> Unit) {
    var searchtext by remember { mutableStateOf(value = "") }
    var isFilter by remember { mutableStateOf(value = false) }
    val employees = remember { globalEmployees.toMutableStateList() }
    val filterStatus = remember { mutableStateListOf<String>() }
    val filterDesignation = remember { mutableStateListOf<String>() }
    
    LaunchedEffect(Unit) {
        val currentDate = java.time.LocalDate.now()
        val formatter = java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy")
        
        for (i in globalEmployees.indices) {
            val emp = globalEmployees[i]
            var isInactive = false
            
            val empLeaves = com.example.idk.ui.Pages.LeaveList.filter { 
                it.empId == emp.empId && it.status == "Accepted" 
            }
            
            for (leave in empLeaves) {
                try {
                    val startDate = java.time.LocalDate.parse(leave.startDate, formatter)
                    val endDate = java.time.LocalDate.parse(leave.endDate, formatter)
                    if (!currentDate.isBefore(startDate) && !currentDate.isAfter(endDate)) {
                        isInactive = true
                        break
                    }
                } catch (e: Exception) {}
            }
            
            val newStatus = if (isInactive) "Inactive" else "Active"
            if (emp.status != newStatus) {
                globalEmployees[i] = emp.copy(status = newStatus)
                val localIndex = employees.indexOfFirst { it.empId == emp.empId }
                if (localIndex != -1) {
                    employees[localIndex] = employees[localIndex].copy(status = newStatus)
                }
            }
        }
    }
    
    val employeeFilter = employees.filter { employee ->
        val matchesSearch = employee.name.contains(searchtext, ignoreCase = true) ||
                employee.empId.contains(searchtext) || searchtext == ""
        val matchesFilterStatus = filterStatus.isEmpty() || filterStatus.contains(employee.status)
        val matchesFilterDesignation =
            filterDesignation.isEmpty() || filterDesignation.contains(employee.designation)
        matchesSearch && matchesFilterStatus && matchesFilterDesignation
    }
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
                    .clickable { onBack() }
            )
            Text(
                "Employees",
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
                    "Status", fontSize = 18.sp, fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                FilterSection(
                    title = "Status",
                    options = listOf("Active", "Inactive"),
                    selectedItems = filterStatus,
                    onToggle = { item ->
                        if (filterStatus.contains(item)) filterStatus.remove(item) else filterStatus.add(
                            item
                        )
                    }
                )
                Text(
                    "Designations", fontSize = 18.sp, fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                FilterSection(
                    title = "Designation",
                    options = listOf("Prof", "AsstProf", "TA"),
                    selectedItems = filterDesignation,
                    onToggle = { item ->
                        if (filterDesignation.contains(item)) filterDesignation.remove(item) else filterDesignation.add(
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
            items(items = employeeFilter) { Leave ->
                EmployeeCard(data = Leave, isAdminUser = isAdminUser, onDelete = { newStatus ->
                    // Find the index and update the list to trigger a redraw
                    val index = employees.indexOf(Leave)
                    if (index != -1) {
                        employees.removeAt(index)
                        val globalIndex = globalEmployees.indexOf(Leave)
                        if (globalIndex != -1) {
                            globalEmployees.removeAt(globalIndex)
                        }
                        
                        // Auto-reject their payslip(s) but keep them in the log
                        paySlipList.forEach { payslip ->
                            if (payslip.empId == Leave.empId) {
                                payslip.status = "Rejected"
                            }
                        }
                    }
                    showSuccessAlert = true
                }, onClick = { onEmployeeClick(Leave.empId) })
            }
        }
        IDKAlert(
            showDialog = showSuccessAlert,
            message = "Employee Deleted Successfully!",
            onDismiss = {
                showSuccessAlert = false
            },
            title = "Success!!"

        )
    }
}

@Composable
fun EmployeeCard(data: EmployeeDetailsClass, isAdminUser: Boolean = false, onDelete: (String) -> Unit, onClick: () -> Unit) {
    Row(modifier = Modifier
        .padding(start = 25.dp)
        .fillMaxWidth()) {
        Box(modifier = Modifier.clickable { onClick() }) {
            Image(
                painter = painterResource(id = R.drawable.employeecard),
                contentDescription = null
            )
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.width(340.dp)
            ) {
                Text(
                    data.name,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .width(100.dp)
                        .padding(top = 11.dp)
                        .horizontalScroll(rememberScrollState()),
                    textAlign = TextAlign.Center
                )
                Text(
                    data.empId,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .width(50.dp)
                        .padding(top = 11.dp)
                        .horizontalScroll(rememberScrollState()),
                    textAlign = TextAlign.Center
                )
                Text(
                    data.designation,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .width(65.dp)
                        .padding(top = 11.dp)
                        .horizontalScroll(rememberScrollState()),
                    textAlign = TextAlign.Center
                )
                Text(
                    data.status,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .width(60.dp)
                        .padding(top = 11.dp)
                        .horizontalScroll(rememberScrollState()),
                    textAlign = TextAlign.Center
                )
            }
        }
        if (isAdminUser) {
            Image(
                painter = painterResource(id = R.drawable.delete),
                contentDescription = null,
                modifier = Modifier.clickable {
                    onDelete("Delete")
                }
            )
        }

    }
}