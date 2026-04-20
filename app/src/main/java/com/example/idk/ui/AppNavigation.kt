package com.example.idk.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.idk.ui.components.*
import androidx.navigation.navArgument
import androidx.navigation.NavType
import androidx.compose.runtime.*
import kotlin.math.log
import com.example.idk.ui.Pages.globalStudents
import com.example.idk.ui.Pages.allCourses
import com.example.idk.ui.Pages.globalEmployees
import com.example.idk.ui.Pages.globalNotifications

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Dashboard : Screen("dashboard")
    object HRDashboard : Screen("hr_dashboard")

    object Students : Screen("students")
    object Employee : Screen("employee")
    object Courses : Screen("courses")
    object Notifications : Screen("notifications")
    object Leaves : Screen("leaves")
    object PaySlips : Screen("payslips")

    object StudentDetails : Screen("student_details/{roll}") {
        fun createRoute(code: String) = "student_details/$code"
    }

    object EmployeeDetails : Screen("employee_details/{id}") {
        fun createRoute(id: String) = "employee_details/$id"
    }

    object CourseDetails : Screen("course_details/{courseCode}") {
        fun createRoute(code: String) = "course_details/$code"
    }

    object DetailedNotification : Screen("detailed_notification/{notifIndex}") {
        fun createRoute(index: Int) = "detailed_notification/$index"
    }

    object NewEmployeeForm : Screen("new_employee")
    object NewPayroll : Screen("new_payroll")
    object NewAlert : Screen("new_alert")
    object AddCourse : Screen("add_course")
    object Settings : Screen("settings")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    var isAdminUser by remember { mutableStateOf(false) }
    var loggedInStudentRoll by remember { mutableStateOf("") }

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {

        composable(Screen.Login.route) {
            LoginBox(onLoginClick = { user, pass ->
                if (user.equals("admin", ignoreCase = true)) {
                    isAdminUser = true
                    loggedInStudentRoll = ""
                } else {
                    isAdminUser = false
                    val matchedStudent = globalStudents.find { it.rollNumber == user }
                    loggedInStudentRoll = matchedStudent?.rollNumber ?: globalStudents[0].rollNumber
                }
                navController.navigate(Screen.Dashboard.route)
            })
        }

        composable(Screen.Dashboard.route) {
            Dashboard(
                isAdminUser = isAdminUser,
                loggedInStudentRoll = loggedInStudentRoll,
                onNotificationClick = { navController.navigate(Screen.Notifications.route) },
                onSettingsClick = { navController.navigate(Screen.Settings.route) },
                onLogoutClick = {
                    isAdminUser = false
                    loggedInStudentRoll = ""
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Dashboard.route) { inclusive = true }
                    }
                },
                onCoursesClick = { navController.navigate(Screen.Courses.route) },
                onHrClick = { navController.navigate(Screen.HRDashboard.route) },
                onStudentManagementClick = { navController.navigate(Screen.Students.route) },
                onSendAlertsClick = { navController.navigate(Screen.NewAlert.route) },
                onEmployeeClick = { navController.navigate(Screen.Employee.route) },
                onPayslipsClick = { navController.navigate(Screen.PaySlips.route) },
                onLeavesClick = { navController.navigate(Screen.Leaves.route) },
                onAddPayrollClick = { navController.navigate(Screen.NewPayroll.route) },
                onAddEmployeeClick = { navController.navigate(Screen.NewEmployeeForm.route) },
                onDetailNotificationClick = { index ->
                    navController.navigate(Screen.DetailedNotification.createRoute(index))
                },
                onStudentSelect = {roll ->
                    navController.navigate(Screen.StudentDetails.createRoute(roll))}
            )
        }

        composable(Screen.Students.route) {
            Students(
                onBack = { navController.popBackStack() },
                onStudentSelect = { roll ->
                    navController.navigate(Screen.StudentDetails.createRoute(roll))
                }
            )
        }
        composable(
            route = Screen.StudentDetails.route,
            arguments = listOf(navArgument("roll") { type = NavType.StringType })
        ) { backStackEntry ->
            val roll = backStackEntry.arguments?.getString("roll")

            val SelectedUser = globalStudents.find { it.rollNumber == roll }

            if (SelectedUser != null) {
                StudentDetails(
                    isAdminUser = isAdminUser,
                    data = SelectedUser,
                    onBack = { navController.popBackStack() },
                    onCourseClick = { code ->
                        navController.navigate(Screen.CourseDetails.createRoute(code))
                    })
            }
        }


        composable(Screen.Employee.route) {
            Employee(
                isAdminUser = isAdminUser,
                onBack = { navController.popBackStack() },
                onEmployeeClick = { id ->
                    navController.navigate(Screen.EmployeeDetails.createRoute(id))
                }
            )
        }
        composable(
            route = Screen.EmployeeDetails.route,
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")

            val selectedEmp = globalEmployees.find { it.empId == id }

            if (selectedEmp != null) {
                EmployeeDetails(
                    data = selectedEmp,
                    isAdminUser = isAdminUser,
                    onCourseClick = { code ->
                        navController.navigate(Screen.CourseDetails.createRoute(code))
                    },
                    onBack = { navController.popBackStack() }
                )
            }
        }
        composable(Screen.Courses.route) {
            Courses(
                isAdminUser = isAdminUser,
                onBack = { navController.popBackStack() },
                onCourseClick = { code ->
                    navController.navigate(Screen.CourseDetails.createRoute(code))
                },
                addCourseClick = { navController.navigate(Screen.AddCourse.route) }
            )
        }
        composable(
            route = Screen.CourseDetails.route,
            arguments = listOf(navArgument("courseCode") { type = NavType.StringType })
        ) { backStackEntry ->
            val code = backStackEntry.arguments?.getString("courseCode")

            val selectedCourse = allCourses.find { it.courseCode == code }

            if (selectedCourse != null) {
                CourseDetiledPage(
                    isAdminUser = isAdminUser,
                    loggedInStudentRoll = loggedInStudentRoll,
                    course = selectedCourse,
                    onBack = { navController.popBackStack() }
                )
            }
        }
        composable(Screen.Notifications.route) {
            Notification(
                onBack = { navController.popBackStack() },
                onNotificationClick = { index ->
                    navController.navigate(Screen.DetailedNotification.createRoute(index))
                }
            )
        }
        composable(
            route = Screen.DetailedNotification.route,
            arguments = listOf(navArgument("notifIndex") { type = NavType.IntType })
        ) { backStackEntry ->
            val index = backStackEntry.arguments?.getInt("notifIndex") ?: 0

            val selectedNotification = globalNotifications[index]
            DetailedNotification(
                notification = selectedNotification,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.HRDashboard.route) {
            HRDashboard(
                onBack = { navController.popBackStack() },
                onAddEmployeeClick = { navController.navigate(Screen.NewEmployeeForm.route) },
                onPayrollClick = { navController.navigate(Screen.NewPayroll.route) },
                onEmployeeListClick = { navController.navigate(Screen.Employee.route) },
                onPaySlipsClick = { navController.navigate(Screen.PaySlips.route) },
                onLeavesClick = { navController.navigate(Screen.Leaves.route) }
            )
        }
        composable(Screen.Leaves.route) { Leaves(onBack = { navController.popBackStack() }) }
        composable(Screen.PaySlips.route) { PaySlips(onBack = { navController.popBackStack() }) }


        composable(Screen.NewEmployeeForm.route) { NewEmployeeForm(onBack = { navController.popBackStack() }) }
        composable(Screen.NewPayroll.route) { NewPayroll(onBack = { navController.popBackStack() }) }
        composable(Screen.NewAlert.route) { NewAlert(onBack = { navController.popBackStack() }) }
        composable(Screen.AddCourse.route) { AddCourse(onBack = { navController.popBackStack() }) }
        composable(Screen.Settings.route) { 
            Settings(
                isAdminUser = isAdminUser,
                loggedInStudentRoll = loggedInStudentRoll,
                onBack = { navController.popBackStack() }
            ) 
        }
    }
}