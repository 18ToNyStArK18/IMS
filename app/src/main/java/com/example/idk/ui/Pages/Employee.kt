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
data class EmployeeClass(
    val empName: String,
    val empId: String,
    val designation: String,
    var status: String
)
val employeeList = listOf(
    EmployeeClass("Eren Yeager", "SC-001", "TA", "Active"),
    EmployeeClass("Mikasa Ackerman", "SC-002", "TA", "Active"),
    EmployeeClass("Armin Arlert", "SC-003", "AsstProf", "Active"),
    EmployeeClass("Levi Ackerman", "SC-004", "AsstProf", "Active"),
    EmployeeClass("Erwin Smith", "SC-005", "Prof", "Inactive"),
    EmployeeClass("Hange Zoë", "SC-006", "Prof", "Inactive"),
    EmployeeClass("Jean Kirstein", "SC-007", "TA", "Active"),
    EmployeeClass("Sasha Blouse", "SC-008", "TA", "Inactive"),
    EmployeeClass("Connie Springer", "SC-009", "TA", "Active"),
    EmployeeClass("Reiner Braun", "MA-101", "AsstProf", "Inactive")
)
@Composable
fun Employee(onBack: () -> Unit){
    var searchtext by remember { mutableStateOf(value = "") }
    var isFilter by remember { mutableStateOf(value = false) }
    val employees = remember { employeeList.toMutableStateList() }
    val filterStatus = remember { mutableStateListOf<String>() }
    val filterDesignation = remember { mutableStateListOf<String>() }
    val employeeFilter = employees.filter { employee ->
        val matchesSearch = employee.empName.contains(searchtext, ignoreCase = true) ||
                employee.empId.contains(searchtext) || searchtext == ""
        val matchesFilterStatus = filterStatus.isEmpty() || filterStatus.contains(employee.status)
        val matchesFilterDesignation = filterDesignation.isEmpty() || filterDesignation.contains(employee.designation)
        matchesSearch && matchesFilterStatus && matchesFilterDesignation
    }

    Column(){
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
                    .clickable {onBack() }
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
                    options = listOf("Prof" , "AsstProf" , "TA"),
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
                EmployeeCard(data = Leave, onDelete = { newStatus ->
                    // Find the index and update the list to trigger a redraw
                    val index = employees.indexOf(Leave)
                    if (index != -1) {
                        employees.removeAt(index)
                    }
                })
            }
        }
    }
}
@Composable
fun EmployeeCard(data: EmployeeClass, onDelete: (String) -> Unit) {
    Row(modifier = Modifier.padding(start = 25.dp).fillMaxWidth()){
        Box(){
            Image(
                painter = painterResource(id = R.drawable.employeecard),
                contentDescription = null
            )
            Row(horizontalArrangement = Arrangement.SpaceEvenly, modifier = Modifier.width(340.dp)){
                Text(data.empName, fontSize = 12.sp, fontWeight = FontWeight.Bold,modifier = Modifier.width(100.dp).padding( top =11.dp).horizontalScroll(rememberScrollState()), textAlign = TextAlign.Center)
                Text(data.empId, fontSize = 11.sp, fontWeight = FontWeight.Bold,modifier = Modifier.width(50.dp).padding( top =11.dp).horizontalScroll(rememberScrollState()), textAlign = TextAlign.Center)
                Text(data.designation, fontSize = 11.sp, fontWeight = FontWeight.Bold,modifier = Modifier.width(65.dp).padding(top =11.dp).horizontalScroll(rememberScrollState()), textAlign = TextAlign.Center)
                Text(data.status, fontSize = 11.sp, fontWeight = FontWeight.Bold,modifier = Modifier.width(60.dp).padding( top =11.dp).horizontalScroll(rememberScrollState()), textAlign = TextAlign.Center)
            }
        }
        Image(
            painter = painterResource(id = R.drawable.delete),
            contentDescription = null,
            modifier = Modifier.clickable{
                onDelete("Delete")
            }
        )
    }
}