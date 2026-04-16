package com.example.idk.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.ScrollableState
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.idk.R
import androidx.compose.ui.text.style.TextAlign
data class StudentsDetails(
    var name: String,
    var rollNumber: String,
    var branch: String,
    var batchYear: String,
    var batchType: String,
)

var studentslist = listOf(
    StudentsDetails(
        name = "Monkey D. Luffy",
        rollNumber = "2024100001",
        branch = "MNG", // Management (Captain)
        batchType = "UG",
        batchYear = "2K24"
    ),
    StudentsDetails(
        name = "Roronoa Zoro",
        rollNumber = "2024100002",
        branch = "PHE", // Physical Education (Swordsman)
        batchType = "UG",
        batchYear = "2K24"
    ),
    StudentsDetails(
        name = "Nami",
        rollNumber = "2024100003",
        branch = "MET", // Meteorology/Navigation
        batchType = "UG",
        batchYear = "2K24"
    ),
    StudentsDetails(
        name = "Usopp",
        rollNumber = "2024100004",
        branch = "FNA", // Fine Arts (Sniper/Artist)
        batchType = "UG",
        batchYear = "2K24"
    ),
    StudentsDetails(
        name = "Vinsmoke Sanji",
        rollNumber = "2024100005",
        branch = "CUL", // Culinary Arts (Cook)
        batchType = "UG",
        batchYear = "2K24"
    ),
    StudentsDetails(
        name = "Tony Tony Chopper",
        rollNumber = "2024100006",
        branch = "MED", // Medicine (Doctor)
        batchType = "UG",
        batchYear = "2K24"
    ),
    StudentsDetails(
        name = "Nico Robin",
        rollNumber = "2021101099",
        branch = "ARC", // Archaeology
        batchType = "PG",
        batchYear = "2K21"
    ),
    StudentsDetails(
        name = "Franky",
        rollNumber = "2022100008",
        branch = "ME", // Mechanical Engineering (Shipwright)
        batchType = "UG",
        batchYear = "2K22"
    ),
    StudentsDetails(
        name = "Brook",
        rollNumber = "1970100009",
        branch = "MUS", // Music (Musician)
        batchType = "PhD",
        batchYear = "1K97"
    ),
    StudentsDetails(
        name = "Jinbe",
        rollNumber = "2023100010",
        branch = "MAR", // Marine Biology (Helmsman)
        batchType = "UG",
        batchYear = "2K23"
    ),
    StudentsDetails(
        name = "Trafalgar D. Water Law",
        rollNumber = "2022101011",
        branch = "SUR", // Surgery
        batchType = "PG",
        batchYear = "2K22"
    ),
    StudentsDetails(
        name = "Boa Hancock",
        rollNumber = "2023101012",
        branch = "IR", // International Relations (Empress)
        batchType = "UG",
        batchYear = "2K23"
    ),
    StudentsDetails(
        name = "Portgas D. Ace",
        rollNumber = "2021101013",
        branch = "THM", // Thermodynamics (Fire)
        batchType = "UG",
        batchYear = "2K21"
    ),
    StudentsDetails(
        name = "Sabo",
        rollNumber = "2022101014",
        branch = "POL", // Political Science (Revolutionary)
        batchType = "UG",
        batchYear = "2K22"
    ),
    StudentsDetails(
        name = "Shanks",
        rollNumber = "2020101015",
        branch = "HIS", // History (Yonko)
        batchType = "PG",
        batchYear = "2K20"
    )
)

@Composable
fun Students() {
    var searchtext by remember { mutableStateOf(value = "") }
    var isFilter by remember { mutableStateOf(value = false) }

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
                    .clickable {}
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
        Spacer(Modifier.height(20.dp))
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(items = studentslist) { student ->
                StudentCard(data = student)
            }
        }
    }
}

@Composable
fun StudentCard(data: StudentsDetails) {
    Box(modifier = Modifier.padding(start = 35.dp).clickable{}) {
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

            Box(modifier = Modifier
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
                }
            }
        }
    }
}