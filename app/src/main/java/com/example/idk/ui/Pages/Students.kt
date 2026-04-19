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
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.idk.R
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.verticalScroll

data class StudentsDetails(
    var name: String,
    var rollNumber: String,
    var branch: String,
    var batchYear: String,
    var batchType: String,
    var category: String,
)

var studentslist = listOf(
    StudentsDetails(
        name = "Monkey D. Luffy",
        rollNumber = "2024100001",
        branch = "CSE", 
        batchType = "UG",
        batchYear = "2K24",
        category = "JEE"
    ),
    StudentsDetails(
        name = "Roronoa Zoro",
        rollNumber = "2024100002",
        branch = "ECE",
        batchType = "UG",
        batchYear = "2K24",
        category = "Spec"
    ),
    StudentsDetails(
        name = "Nami",
        rollNumber = "2024100003",
        branch = "CND",
        batchType = "UG",
        batchYear = "2K24",
        category = "DASA"
    ),
    StudentsDetails(
        name = "Usopp",
        rollNumber = "2024100004",
        branch = "CGD",
        batchType = "UG",
        batchYear = "2K24",
        category = "UGEE"
    ),
    StudentsDetails(
        name = "Vinsmoke Sanji",
        rollNumber = "2024100005",
        branch = "CHD",
        batchType = "UG",
        batchYear = "2K24",
        category = "Boards"
    ),
    StudentsDetails(
        name = "Tony Tony Chopper",
        rollNumber = "2024100006",
        branch = "LCD",
        batchType = "UG",
        batchYear = "2K24",
        category = "JEE"
    ),
    StudentsDetails(
        name = "Nico Robin",
        rollNumber = "2021101099",
        branch = "CLD",
        batchType = "PG",
        batchYear = "2K21",
        category = "JEE"
    ),
    StudentsDetails(
        name = "Franky",
        rollNumber = "2022100008",
        branch = "LED",
        batchType = "UG",
        batchYear = "2K22",
        category = "JEE"
    ),
    StudentsDetails(
        name = "Brook",
        rollNumber = "1970100009",
        branch = "CHD",
        batchType = "Alumni",
        batchYear = "",
        category = "JEE"
    ),
    StudentsDetails(
        name = "Jinbe",
        rollNumber = "2023100010",
        branch = "CND",
        batchType = "UG",
        batchYear = "2K23",
        category = "JEE"
    ),
    StudentsDetails(
        name = "Trafalgar D. Water Law",
        rollNumber = "2022101011",
        branch = "LCD",
        batchType = "PG",
        batchYear = "2K22",
        category = "JEE"
    ),
    StudentsDetails(
        name = "Boa Hancock",
        rollNumber = "2023101012",
        branch = "CSE",
        batchType = "UG",
        batchYear = "2K23",
        category = "JEE"
    ),
    StudentsDetails(
        name = "Portgas D. Ace",
        rollNumber = "2021101013",
        branch = "ECE",
        batchType = "UG",
        batchYear = "2K21",
        category = "JEE"
    ),
    StudentsDetails(
        name = "Sabo",
        rollNumber = "2022101014",
        branch = "CLD",
        batchType = "UG",
        batchYear = "2K22",
        category = "JEE"
    ),
    StudentsDetails(
        name = "Shanks",
        rollNumber = "2020101015",
        branch = "CSE",
        batchType = "PG",
        batchYear = "2K20",
        category = "JEE"
    )
)

@Composable
fun Students(onBack: () -> Unit) {
    var searchtext by remember { mutableStateOf(value = "") }
    var isFilter by remember { mutableStateOf(value = false) }
    val batch = remember { mutableStateListOf<String>() }
    val branch = remember { mutableStateListOf<String>() }
    val category = remember { mutableStateListOf<String>() }

    val filteredStudents = studentslist.filter { student ->
        val matchesSearch = student.name.contains(searchtext, ignoreCase = true) ||
                student.rollNumber.contains(searchtext) || searchtext == ""
        val matchesBranch = branch.isEmpty() || branch.contains(student.branch)
        val matchesCategory = category.isEmpty() || category.contains(student.category)
        val combinedBatch = student.batchType + student.batchYear
        val matchesBatch = batch.isEmpty() || batch.contains(combinedBatch)
        matchesSearch && matchesBranch && matchesCategory && matchesBatch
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
                "Students",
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
                            text = "Enter Roll Number / Name",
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
            Spacer(modifier = Modifier.height(12.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 35.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Filter By", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Image(
                        painter = painterResource(id = R.drawable.close),
                        contentDescription = "Close",
                        modifier = Modifier
                            .size(24.dp)
                            .clickable { isFilter = false }
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // BATCHES SECTION
                Text(
                    "Batches", fontSize = 18.sp, fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                FilterSection(
                    title = "Batches",
                    options = listOf("UG2K25", "UG2K24", "UG2K23", "UG2K22"),
                    selectedItems = batch,
                    onToggle = { item ->
                        if (batch.contains(item)) batch.remove(item) else batch.add(
                            item
                        )
                    }
                )

                FilterSection(
                    title = "Batches",
                    options = listOf("PG2K25", "PG2K24", "Alumni"),
                    selectedItems = batch,
                    onToggle = { item ->
                        if (batch.contains(item)) batch.remove(item) else batch.add(
                            item
                        )
                    }
                )

                // BRANCH SECTION
                Text(
                    "Branch", fontSize = 18.sp, fontWeight = FontWeight.Bold
                )
                FilterSection(
                    title = "Branch",
                    options = listOf("CSE", "CGD", "CHD", "CLD"),
                    selectedItems = branch,
                    onToggle = { item ->
                        if (branch.contains(item)) branch.remove(item) else branch.add(
                            item
                        )
                    }
                )

                FilterSection(
                    title = "Branch",
                    options = listOf("ECE", "LED", "LCD", "CND"),
                    selectedItems = branch,
                    onToggle = { item ->
                        if (branch.contains(item)) branch.remove(item) else branch.add(
                            item
                        )
                    }
                )

                // CATEGORIES SECTION
                Text(
                    "Category", fontSize = 18.sp, fontWeight = FontWeight.Bold
                )
                FilterSection(
                    title = "Categories",
                    options = listOf("JEE", "Spec", "DASA", "UGEE"),
                    selectedItems = category,
                    onToggle = { item ->
                        if (category.contains(item)) category.remove(item) else category.add(
                            item
                        )
                    }
                )
                FilterSection(
                    title = "Categories",
                    options = listOf("Boards"),
                    selectedItems = category,
                    onToggle = { item ->
                        if (category.contains(item)) category.remove(item) else category.add(
                            item
                        )
                    }
                )
            }
        }
        Spacer(Modifier.height(20.dp))
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(items = filteredStudents) { student ->
                StudentCard(data = student)
            }
        }
    }
}

@Composable
fun StudentCard(data: StudentsDetails) {
    Box(
        modifier = Modifier
            .padding(start = 35.dp)
            .clickable {}) {
        Image(
            painterResource(id = R.drawable.studentcard),
            contentDescription = null
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(18.dp),
            modifier = Modifier.height(54.dp)
        ) {
            val scrollState = rememberScrollState()
            Text(
                data.name,
                modifier = Modifier
                    .padding(start = 21.dp)
                    .align(Alignment.CenterVertically)
                    .width(107.dp)
                    .horizontalScroll(scrollState),
                maxLines = 1,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                data.rollNumber,
                modifier = Modifier
                    .align(Alignment.CenterVertically)
                    .width(100.dp),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                data.branch,
                modifier = Modifier
                    .align(Alignment.CenterVertically)
                    .width(40.dp),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )

            Box(
                modifier = Modifier
                    .align(Alignment.CenterVertically)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.batchcard),
                    contentDescription = null
                )
                Column(
                    verticalArrangement = Arrangement.spacedBy(0.dp),
                    modifier = Modifier.width(45.dp)
                ) {
                    if (data.batchYear != "") {
                        Text(
                            text = data.batchType,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .padding(top = 7.8.dp)
                                .fillMaxWidth(),
                            lineHeight = 10.sp,

                            )
                        Text(
                            text = data.batchYear,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth(),

                            lineHeight = 10.sp

                        )
                    } else {
                        Text(
                            text = data.batchType,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .padding(top = 12.8.dp)
                                .fillMaxWidth(),
                            lineHeight = 10.sp
                        )
                    }
                }
            }
        }
    }
}


@Composable
fun FilterChip(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .padding(end = 8.dp, bottom = 8.dp)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(
                id = if (isSelected) R.drawable.filtercardselected else R.drawable.filtercard
            ),
            contentDescription = null,
            modifier = Modifier.height(35.dp),
            contentScale = ContentScale.FillHeight
        )
        Text(
            text = text,
            fontSize = 12.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = if (isSelected) Color.White else Color.Black,
            modifier = Modifier.padding(horizontal = 12.dp)
        )
    }
}

@Composable
fun FilterSection(
    title: String,
    options: List<String>,
    selectedItems: MutableList<String>,
    onToggle: (String) -> Unit
) {
    Column(modifier = Modifier.padding(vertical = 2.dp)) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        ) {
            options.forEach { option ->
                FilterChip(
                    text = option,
                    isSelected = selectedItems.contains(option),
                    onClick = { onToggle(option) }
                )
            }
        }
    }
}