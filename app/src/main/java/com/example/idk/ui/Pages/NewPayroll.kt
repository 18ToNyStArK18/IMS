package com.example.idk.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.BasicTextField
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.graphics.vector.DefaultTrimPathEnd
import androidx.compose.ui.modifier.modifierLocalConsumer
import com.example.idk.ui.Pages.IDKAlert
import com.example.idk.ui.Pages.globalEmployees
import com.example.idk.ui.Pages.PaySlipClass
import com.example.idk.ui.Pages.paySlipList
@Composable
fun NewPayroll(onBack: () -> Unit){
    var Id by remember { mutableStateOf(value = "") }
    var BasicPay by remember { mutableStateOf(value = "") }
    var HRA by remember { mutableStateOf(value = "") }
    var Travel by remember { mutableStateOf(value = "") }
    var PF by remember { mutableStateOf(value = "") }
    var TDS by remember { mutableStateOf(value = "") }
    var AccountNumber by remember { mutableStateOf(value = "") }
    var IFSCCode by remember { mutableStateOf(value = "") }
    var StartDay by remember { mutableStateOf(value = "") }
    var showSuccessAlert by remember { mutableStateOf(false) }
    var successMessage by remember { mutableStateOf("") }
    Column(modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState())){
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
                "New PayRoll",
                modifier = Modifier.align(Alignment.Center),
                fontSize = 25.sp
            )
        }
        Spacer(Modifier.height(25.dp))
        //Id
        Text("Employee id",modifier = Modifier.padding(start = 40.dp))
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.padding(start = 40.dp)){
            Image(
                painter = painterResource(id = R.drawable.inputfield),
                contentDescription = null
            )
            BasicTextField(
                value = Id,
                onValueChange = { Id = it },
                modifier = Modifier
                    .width(350.dp)
                    .padding(horizontal = 25.dp, vertical = 18.dp),
                singleLine = true
            )
        }
        Spacer(Modifier.height(15.dp))
        //Basic Pay
        Text("Basic Pay",modifier = Modifier.padding(start = 40.dp))
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.padding(start = 40.dp)){
            Image(
                painter = painterResource(id = R.drawable.inputfield),
                contentDescription = null
            )
            BasicTextField(
                value = BasicPay,
                onValueChange = { BasicPay = it },
                modifier = Modifier
                    .width(350.dp)
                    .padding(horizontal = 25.dp, vertical = 18.dp),
                singleLine = true
            )
        }
        Spacer(Modifier.height(15.dp))

        //HRA
        Text("House Rent Allowance",modifier = Modifier.padding(start = 40.dp))
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.padding(start = 40.dp)){
            Image(
                painter = painterResource(id = R.drawable.inputfield),
                contentDescription = null
            )
            BasicTextField(
                value = HRA,
                onValueChange = { HRA = it },
                modifier = Modifier
                    .width(350.dp)
                    .padding(horizontal = 25.dp, vertical = 18.dp),
                singleLine = true
            )
        }
        Spacer(Modifier.height(15.dp))

        //Travel Allowance
        Text("Travel Allowance",modifier = Modifier.padding(start = 40.dp))
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.padding(start = 40.dp)){
            Image(
                painter = painterResource(id = R.drawable.inputfield),
                contentDescription = null
            )
            Box() {
                BasicTextField(
                    value = Travel,
                    onValueChange = { Travel = it },
                    modifier = Modifier
                        .width(350.dp)
                        .padding(horizontal = 25.dp, vertical = 18.dp),
                    singleLine = true
                )
            }
        }
        Spacer(Modifier.height(15.dp))

        //PF
        Text("PF deduction",modifier = Modifier.padding(start = 40.dp))
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.padding(start = 40.dp)){
            Image(
                painter = painterResource(id = R.drawable.inputfield),
                contentDescription = null
            )
            BasicTextField(
                value = PF,
                onValueChange = { PF = it },
                modifier = Modifier
                    .width(350.dp)
                    .padding(horizontal = 25.dp, vertical = 18.dp),
                singleLine = true
            )
        }
        Spacer(Modifier.height(15.dp))

        //TDS
        Text("TDS",modifier = Modifier.padding(start = 40.dp))
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.padding(start = 40.dp)){
            Image(
                painter = painterResource(id = R.drawable.inputfield),
                contentDescription = null
            )
            BasicTextField(
                value = TDS,
                onValueChange = { TDS = it },
                modifier = Modifier
                    .width(350.dp)
                    .padding(horizontal = 25.dp, vertical = 18.dp),
                singleLine = true
            )
        }
        Spacer(Modifier.height(15.dp))

        //Bank Account Number
        Text("Bank Account Number",modifier = Modifier.padding(start = 40.dp))
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.padding(start = 40.dp)){
            Image(
                painter = painterResource(id = R.drawable.inputfield),
                contentDescription = null
            )
            BasicTextField(
                value = AccountNumber,
                onValueChange = { AccountNumber = it },
                modifier = Modifier
                    .width(350.dp)
                    .padding(horizontal = 25.dp, vertical = 18.dp),
                singleLine = true
            )
        }
        Spacer(Modifier.height(15.dp))

        //IFSC code
        Text("IFSC Code",modifier = Modifier.padding(start = 40.dp))
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.padding(start = 40.dp)){
            Image(
                painter = painterResource(id = R.drawable.inputfield),
                contentDescription = null
            )
            BasicTextField(
                value = IFSCCode,
                onValueChange = { IFSCCode = it },
                modifier = Modifier
                    .width(350.dp)
                    .padding(horizontal = 25.dp, vertical = 18.dp),
                singleLine = true
            )
        }
        Spacer(Modifier.height(15.dp))
        //Start Date
        Text("Start Date(dd-mm-yyyy)",modifier = Modifier.padding(start = 40.dp))
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.padding(start = 40.dp)){
            Image(
                painter = painterResource(id = R.drawable.inputfield),
                contentDescription = null
            )
            BasicTextField(
                value = StartDay,
                onValueChange = { StartDay = it },
                modifier = Modifier
                    .width(350.dp)
                    .padding(horizontal = 25.dp, vertical = 18.dp),
                singleLine = true
            )
        }
        Spacer(Modifier.weight(1f))
        Image(
            painter = painterResource(id = R.drawable.add),
            contentDescription = "Add New Employee",
            modifier = Modifier.padding(top=30.dp,start=110.dp,bottom = 30.dp).clickable {
                if (Id.isBlank() || BasicPay.isBlank() || HRA.isBlank() || Travel.isBlank() || PF.isBlank() || TDS.isBlank() || AccountNumber.isBlank() || IFSCCode.isBlank() || StartDay.isBlank()) {
                    successMessage = "All fields must be filled!"
                    showSuccessAlert = true
                    return@clickable
                }
                val employee = globalEmployees.find { it.empId == Id }
                if (employee != null) {
                    val basic = BasicPay.toDoubleOrNull() ?: 0.0
                    val hra = HRA.toDoubleOrNull() ?: 0.0
                    val travel = Travel.toDoubleOrNull() ?: 0.0
                    val pf = PF.toDoubleOrNull() ?: 0.0
                    val tds = TDS.toDoubleOrNull() ?: 0.0

                    val totalNet = (basic + hra + travel) - (pf + tds)

                    val newPaySlip = PaySlipClass(
                        empName = employee.name,
                        department = employee.department,
                        designation = employee.designation,
                        netAmount = totalNet.toString(),
                        startDate = StartDay,
                        empId = Id,
                        status = "Pending",
                        IFSC = IFSCCode,
                        BankNumber = AccountNumber
                    )
                    val existingIndex = paySlipList.indexOfFirst { it.empId == Id }
                    if (existingIndex != -1) {
                        paySlipList[existingIndex] = newPaySlip
                        successMessage = "Payroll Updated Successfully!"
                    } else {
                        paySlipList.add(newPaySlip)
                        successMessage = "Payroll Added Successfully!"
                    }
                    showSuccessAlert = true
                } else {
                    successMessage = "Employee not found!"
                    showSuccessAlert = true
                }
            }
        )
        IDKAlert(
            showDialog = showSuccessAlert,
            message = successMessage,
            onDismiss = {
                showSuccessAlert = false
                if (successMessage != "Employee not found!" && successMessage != "All fields must be filled!") {
                    onBack() // Sends you back to the grid to see your new course
                }
            },
            title = if (successMessage == "Employee not found!" || successMessage == "All fields must be filled!") "Error" else "Success!!"
        )
    }

}
