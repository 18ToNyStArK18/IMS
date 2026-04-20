# Data Models and State (`data.kt`)

All application state is centralized in `com.example.idk.ui.Pages.data.kt`.

## Core Data Classes
- **`UserCredential`**: Used for authentication (Email, Password, Role, RollNumber).
- **`CourseData`**: Represents university courses, including logistics and scheduling.
- **`StudentDetailsClass`**: Holds all student information, including academic details and contact info.
- **`EmployeeDetailsClass`**: Holds employee records, roles, qualifications, and active status.
- **`LeaveClass` / `PaySlipClass`**: Manages HR-related processes like leaves and payroll.
- **`NotificationData`**: Represents global system notifications/alerts.

## Global Lists (In-Memory Database)
- `userCredentials`: Immutable list of valid logins.
- `globalStudents` / `globalEmployees`: Mutable state lists representing the user base.
- `allCourses`: Mutable list of all available subjects.
- `LeaveList` / `paySlipList`: Track active requests and records.
- `globalNotifications`: App-wide alerts.
