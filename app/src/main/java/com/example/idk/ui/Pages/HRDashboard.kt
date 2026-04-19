package com.example.idk.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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

@Composable
fun HRDashboard(onBack: () -> Unit,
                onAddEmployeeClick: () -> Unit,
                onPayrollClick: () -> Unit,
                onEmployeeListClick: () -> Unit,
                onPaySlipsClick: () -> Unit,
                onLeavesClick: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(30.dp)) {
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
                    .padding(start = 30.dp)
                    .size(45.dp)
                    .align(Alignment.CenterStart)
                    .clickable { onBack()}
            )
            Text(
                "HR Dashboard",
                modifier = Modifier.align(Alignment.Center),
                fontSize = 25.sp
            )
        }
        Spacer(modifier = Modifier.height(40.dp))
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(
                painter = painterResource(id = R.drawable.addempbutton),
                contentDescription = null,
                modifier = Modifier.clickable {onAddEmployeeClick()}
            )
            Image(
                painter = painterResource(id = R.drawable.payrollbutton),
                contentDescription = null,
                modifier = Modifier.clickable {onPayrollClick()}
            )
        }
        Row(
            modifier = Modifier
                .padding(start = 41.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.employeebutton),
                contentDescription = null,
                modifier = Modifier.clickable {onEmployeeListClick()}

            )
        }
        Row(
            modifier = Modifier
                .padding(start = 41.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.allpayslipbutton),
                contentDescription = null,
                modifier = Modifier.clickable {onPaySlipsClick()}

            )
        }
        Row(
            modifier = Modifier
                .padding(start = 41.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.leavebutton),
                contentDescription = null,
                modifier = Modifier.clickable {onLeavesClick()}

            )
        }
    }

}