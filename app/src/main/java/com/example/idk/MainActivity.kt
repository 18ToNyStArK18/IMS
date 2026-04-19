package com.example.idk

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import com.example.idk.ui.theme.IDKTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.idk.ui.components.AddCourse
import com.example.idk.ui.components.AuthPopup
import com.example.idk.ui.components.LoginBox
import com.example.idk.ui.components.Dashboard
import com.example.idk.ui.components.Notification
import com.example.idk.ui.components.DetailedNotification
import com.example.idk.ui.components.NewAlert
import com.example.idk.ui.components.Settings
import com.example.idk.ui.components.CourseDetiledPage
import com.example.idk.ui.components.Courses
import com.example.idk.ui.components.Employee
import com.example.idk.ui.components.EmployeeDetails
import com.example.idk.ui.components.HRDashboard
import com.example.idk.ui.components.Leaves
import com.example.idk.ui.components.NewEmployeeForm
import com.example.idk.ui.components.NewPayroll
import com.example.idk.ui.components.PaySlips
import com.example.idk.ui.components.StudentDetails
import com.example.idk.ui.components.Students
import com.example.idk.ui.AppNavigation
import com.example.idk.ui.theme.Pink40

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Using the exact case from your import
            IDKTheme {
                // Restored the Surface wrapper!
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = androidx.compose.ui.graphics.Color.White

                ) {
//                    LoginBox(
//                        onLoginClick = { enteredUser, enteredPass ->
//                            Log.d("LoginTest", "User: $enteredUser, Pass: $enteredPass")
//                        }
//                    )
//                    Dashboard()
//                    Notification()
//                    DetailedNotification()
//                    NewAlert()
//                    Settings()
//                    CourseDetiledPage()
//                    NewEmployeeForm()
//                    NewPayroll()
//                    Courses()
//                    Students()
//                    PaySlips()
//                    Leaves()
//                    Employee()
//                    EmployeeDetails()
//                    StudentDetails()
//                    AuthPopup (onDismiss = {
//                    } )
//                    AddCourse()
//                    HRDashboard()
                    AppNavigation()
                }
            }
        }
    }
}