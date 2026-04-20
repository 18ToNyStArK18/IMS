package com.example.idk.ui.Pages
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf

var globalAdminName = mutableStateOf("Admin")

const val ADMIN_PIN = "1234"

data class UserCredential(
    val email: String,
    val password: String,
    val role: String,
    val rollNumber: String = ""
)

val userCredentials = listOf(
    UserCredential(
        email = "admin",
        password = "admin123",
        role = "admin"
    ),
    UserCredential(
        email = "admin@iiit.ac.in",
        password = "admin123",
        role = "admin"
    ),

    UserCredential(
        email = "luffy.m@students.iiit.ac.in",
        password = "luffy123",
        role = "student",
        rollNumber = "2024101565"
    ),
    UserCredential(
        email = "zoro.r@students.iiit.ac.in",
        password = "zoro1234",
        role = "student",
        rollNumber = "2024101001"
    ),
    UserCredential(
        email = "nami.m@students.iiit.ac.in",
        password = "nami1234",
        role = "student",
        rollNumber = "2024101002"
    ),
    UserCredential(
        email = "sanji.v@students.iiit.ac.in",
        password = "sanji123",
        role = "student",
        rollNumber = "2024101003"
    ),
    UserCredential(
        email = "robin.n@students.iiit.ac.in",
        password = "robin123",
        role = "student",
        rollNumber = "2024101004"
    )
)

data class LogisticRow(
    var field1: String = "",
    var field2: String = ""
)

data class CourseData(
    val title: String,
    val instructors: List<String>,
    val credits: String,
    val courseCode: String,
    val lechHours: String,
    val labHours: String,
    val type: String,
    val scheduleCode: String,
    val description: String,
    val logistics: MutableList<LogisticRow>
)

data class StudentDetailsClass(
    val name: String,
    val department: String,
    val category: String,
    val cgpa: String,
    val rollNumber: String,
    val gradYear: String,
    val bloodGroup: String,
    val contactNo: String,
    val mailId: String,
    val parentName: String,
    val parentContactNo: String,
    val homeAddress: String,
    val currentCourses: List<CourseData>,
    val batchType: String,
    val batchYear: String,
    val branch: String,
)

data class EmployeeDetailsClass(
    val name: String,
    val qualifications: String,
    val designation: String,
    val salary: String,
    val employmentType: String,
    val status: String,
    val department: String,
    val papersPublished: String,
    val leavesLeft: String,
    val currentCourses: String,
    val empId: String,
    val contactEmail: String,
)

data class LeaveClass(
    val empName: String,
    val empId: String,
    val department: String,
    val designation: String,
    val startDate: String,
    val endDate: String,
    val reason: String,
    var status: String
)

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

data class NotificationData(val title: String, val message: String)

val allCourses = mutableListOf<CourseData>(
    CourseData(
        title = "Computer Graphics",
        instructors = listOf("Raghavendra GS", "Veda Vyas", "Ayush Daga"),
        credits = "2",
        courseCode = "CS7.302",
        type = "Elective",
        lechHours = "3",
        labHours = "2",
        scheduleCode = "05-03-02",
        description = "Advanced study of rendering pipelines, shaders, and 3D geometry...",
        logistics = mutableListOf(
            LogisticRow("Quiz 1", "10%"),
            LogisticRow("Midsem", "30%"),
            LogisticRow("Endsem", "60%")
        )
    ),
    CourseData(
        title = "Operating Systems",
        instructors = listOf("P. Krishna Reddy"),
        credits = "4",
        courseCode = "CS4.201",
        type = "Core",
        lechHours = "3",
        labHours = "3",
        scheduleCode = "02-01-04",
        description = "Comprehensive look at kernels, memory management, and file systems...",
        logistics = mutableListOf(LogisticRow("Project", "50%"), LogisticRow("Exam", "50%"))
    )
)

val globalStudents = mutableStateListOf(
    StudentDetailsClass(
        name = "Monkey D. Luffy",
        branch = "CSE",
        department = "Computer Science",
        category = "DASA",
        cgpa = "5.60",
        gradYear = "2028",
        bloodGroup = "F",
        contactNo = "5656565656",
        mailId = "luffy.m@students.iiit.ac.in",
        parentName = "Monkey D. Dragon",
        parentContactNo = "0000000000",
        homeAddress = "Foosha Village, East Blue",
        currentCourses = listOf(allCourses[0], allCourses[1]),
        batchType = "UG",
        rollNumber = "2024101565",
        batchYear = "2K24"
    ),

    StudentDetailsClass(
        name = "Roronoa Zoro",
        branch = "CSE",
        department = "Computer Science",
        category = "JEE",
        cgpa = "7.20",
        gradYear = "2028",
        bloodGroup = "XF",
        contactNo = "1111111111",
        mailId = "zoro.r@students.iiit.ac.in",
        parentName = "Shimotsuki Kozaburo",
        parentContactNo = "1122334455",
        homeAddress = "Shimotsuki Village, East Blue",
        currentCourses = listOf(allCourses[0], allCourses[1]),
        batchType = "UG",
        rollNumber = "2024101001",
        batchYear = "2K24"
    ),

    StudentDetailsClass(
        name = "Nami",
        branch = "ECE",
        department = "Electronics",
        category = "UGEE",
        cgpa = "9.95",
        gradYear = "2028",
        bloodGroup = "X",
        contactNo = "8888888888",
        mailId = "nami.m@students.iiit.ac.in",
        parentName = "Bell-mere",
        parentContactNo = "9988776655",
        homeAddress = "Cocoyasi Village, East Blue",
        currentCourses = listOf(allCourses[0], allCourses[1]),
        batchType = "UG",
        rollNumber = "2024101002",
        batchYear = "2K24"
    ),

    StudentDetailsClass(
        name = "Vinsmoke Sanji",
        branch = "ECE",
        department = "Electronics",
        category = "JEE",
        cgpa = "8.80",
        gradYear = "2028",
        bloodGroup = "S (RH-)",
        contactNo = "3333333333",
        mailId = "sanji.v@students.iiit.ac.in",
        parentName = "Vinsmoke Judge",
        parentContactNo = "6666666666",
        homeAddress = "Baratie, North Blue",
        currentCourses = listOf(allCourses[0], allCourses[1]),
        batchType = "UG",
        rollNumber = "2024101003",
        batchYear = "2K24"
    ),

    StudentDetailsClass(
        name = "Nico Robin",
        branch = "CSE",
        department = "Computer Science",
        category = "Spec",
        cgpa = "10.00",
        gradYear = "2028",
        bloodGroup = "S",
        contactNo = "7777777777",
        mailId = "robin.n@students.iiit.ac.in",
        parentName = "Nico Olvia",
        parentContactNo = "0000000001",
        homeAddress = "Ohara, West Blue",
        currentCourses = listOf(allCourses[0], allCourses[1]),
        batchType = "UG",
        rollNumber = "2024101004",
        batchYear = "2K24"
    )
)

val globalEmployees = mutableListOf<EmployeeDetailsClass>(
    EmployeeDetailsClass(
        name = "Erwin Smith",
        qualifications = "PhD in Political Strategy",
        designation = "Prof",
        salary = "5,00,000",
        employmentType = "Permanent",
        status = "Active",
        department = "Administration",
        papersPublished = "15",
        leavesLeft = "5",
        currentCourses = "CS4.201",
        empId = "1",
        contactEmail = "abc@gmail.com"
    ),

    EmployeeDetailsClass(
        name = "Hange Zoë",
        qualifications = "PhD in Experimental Biology",
        designation = "Prof",
        salary = "4,50,000",
        employmentType = "Permanent",
        status = "Active",
        department = "Science & Research",
        papersPublished = "42",
        leavesLeft = "2",
        currentCourses = "CS4.201",
        empId = "2",
        contactEmail = "abc@gmail.com"
    ),

    EmployeeDetailsClass(
        name = "Levi Ackerman",
        qualifications = "Special Operations Certification",
        designation = "TA",
        salary = "4,00,000",
        employmentType = "Contract",
        status = "Active",
        department = "Security",
        papersPublished = "0",
        leavesLeft = "30",
        currentCourses = "CS7.302 , CS4.201",
        empId = "3",
        contactEmail = "abc@gmail.com"
    ),

    EmployeeDetailsClass(
        name = "Armin Arlert",
        qualifications = "MS in Strategic Studies",
        designation = "AsstProf",
        salary = "3,00,000",
        employmentType = "Permanent",
        status = "Active",
        department = "Library & Information",
        papersPublished = "12",
        leavesLeft = "15",
        currentCourses = "CS7.302",
        empId = "4",
        contactEmail = "abc@gmail.com"
    ),

    EmployeeDetailsClass(
        name = "Dot Pyxis",
        qualifications = "Honorary Doctorate in Military Science",
        designation = "AsstProf",
        salary = "3,50,000",
        employmentType = "Part-time",
        status = "Active",
        department = "Management",
        papersPublished = "5",
        leavesLeft = "20",
        currentCourses = "CS7.302",
        empId = "5",
        contactEmail = "abc@gmail.com"
    )
)

val LeaveList = mutableListOf<LeaveClass>(
    LeaveClass(
        empName = "Erwin Smith",
        empId = "1",
        department = "Administration",
        designation = "Prof",
        startDate = "25-04-2026",
        endDate = "30-04-2026",
        reason = "Diplomatic meeting with the Royal Government regarding campus funding.",
        status = "Accepted"
    ),

    LeaveClass(
        empName = "Hange Zoë",
        empId = "2",
        department = "Science & Research",
        designation = "Prof",
        startDate = "22-04-2026",
        endDate = "24-04-2026",
        reason = "Off-site field research on 'Abnormal' biological specimens.",
        status = "Pending"
    ),

    LeaveClass(
        empName = "Levi Ackerman",
        empId = "3",
        department = "Security",
        designation = "TA",
        startDate = "21-04-2026",
        endDate = "21-04-2026",
        reason = "Complete sanitization of the South Wing. Deep cleaning required.",
        status = "Accepted"
    ),

    LeaveClass(
        empName = "Armin Arlert",
        empId = "4",
        department = "Library & Information",
        designation = "AsstProf",
        startDate = "01-05-2026",
        endDate = "05-05-2026",
        reason = "Archival research at the coastal outpost library.",
        status = "Pending"
    ),

    LeaveClass(
        empName = "Dot Pyxis",
        empId = "5",
        department = "Management",
        designation = "AsstProf",
        startDate = "28-04-2026",
        endDate = "29-04-2026",
        reason = "Regional Chess Tournament and Strategic Consultation.",
        status = "Rejected"
    )
)

val paySlipList = mutableListOf<PaySlipClass>(
    PaySlipClass(
        empName = "Erwin Smith",
        department = "Administration",
        designation = "Prof",
        netAmount = "400000.00",
        startDate = "01-04-2026",
        empId = "1",
        status = "Accepted",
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
        status = "Accepted",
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

val globalNotifications = mutableListOf<NotificationData>(
    NotificationData(
        title = "Academic Alert",
        message = "Mid-semester results for Numerical Algorithms (H1) have been uploaded. Please check the portal."
    ),
    NotificationData(
        title = "Scout Expedition",
        message = "Commander Erwin has called for a mandatory briefing in the Admin block. Shinzou wo Sasageyo!"
    ),
    NotificationData(
        title = "Mess Update",
        message = "Sanji has prepared a special 'Meat Feast' for the UG2K24 batch tonight. Don't be late or Luffy will eat it all."
    ),
    NotificationData(
        title = "Payroll Processed",
        message = "Your payslip for April 2026 has been generated. You can view the details in the PaySlips section."
    ),
    NotificationData(
        title = "Security Emergency",
        message = "Captain Levi has declared a 'Cleaning Emergency' in the library. Access is restricted until the floor is spotless."
    ),
    NotificationData(
        title = "Hostel Notice",
        message = "Maintenance work in the Nilgiri block is scheduled for tomorrow. Water supply may be interrupted from 10 AM to 2 PM."
    )
)
