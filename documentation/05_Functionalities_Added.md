# Application Features & Functionalities

This document outlines the core functional modules and capabilities of the IMS application.

## 1. Authentication & Role Management
- **Role-Based Access Control**: Differentiates between Admin and Student users.
- **Secure Login**: Verifies credentials (email, handle, or roll number) against a centralized local database (`userCredentials`).

## 2. Dashboards
- **Search bar**: Allows users to navigate between different screens from the dashbord directly.
- **HR Dashboard**: A specialized admin panel to centrally manage employees, leaves, and payrolls.
### Adaptive Dashboard
- **Student Dashboard**: Provides a quick overview of students (e.g., All courses , All employees , Personal Details, Alerts).
- **Admin Dashboard**: Offers privileged access to HR management, global alerts, student Management and course Management.

## 3. Payroll Management (`Payslips.kt`, `NewPayroll.kt`)
- **Generate Payslips**: Admins can calculate and generate new payslips for employees by entering components like Basic Pay, HRA, Travel, PF, and TDS. Net pay is calculated automatically.
- **Status Tracking**: Payslips can be filtered by their current status: Pending, Accepted, or Rejected.
- **Secure Approvals**: Approving or rejecting a payslip requires the user to input a secure Admin PIN.
- **Auto-Rejection**: If an employee is deleted from the system, their pending payslips are automatically marked as "Rejected".

## 4. Leave Management (`Leave.kt`)
- **Leave Logs & Filters**: Displays all employee leave requests, which can be filtered by Pending, Accepted, or Rejected statuses.
- **Actionable Requests**: Admins can accept or reject pending leave requests.
- **Smart Allowance Deduction**: Approving a leave automatically deducts the requested number of days from the employee's remaining leave balance.
- **Context-Aware Status Updates**: Upon leave approval, the system checks if the current date falls within the leave period. If it does, the employee's active status dynamically shifts to "Inactive".

## 5. Employee Management (`Employee.kt`, `NewEmployee.kt`, `EmployeeDetails.kt`)
- **Directory**: Lists all faculty and staff, with search and filtering capabilities by designation.
- **Detailed Profiles**: Displays comprehensive employee data, including qualifications, papers published, and courses taught.
- **Onboarding**: Admins can register new employees with strict form validation to prevent missing data.
- **Offboarding**: Admins can remove employees from the system, automatically triggering status cascades.

## 6. Student Management (`Students.kt`, `StudentDetails.kt`)
- **Student Roster**: Displays all enrolled students with search and filtering (e.g., by category/department).
- **In-Depth Profiles**: Admins can view detailed records including CGPA, graduation year, parents' contact info, home address, and current enrolled courses.

## 7. Course Management (`Courses.kt`, `AddCourse.kt`, `Course Details.kt`)
- **Course Catalog**: Lists all available university courses, viewable by both students and admins.
- **Logistics & Syllabus**: Displays in-depth course information including credits, lecture/lab splits, instructors, and grading logistics.
- **Course Creation**: Admins can create new courses, dynamically adding multiple grading logistics rows via a validated form.
- **Course Logisitics Modification**: Admins can modify the course logistics as needed.

## 8. Communications & Alerts (`Notifications.kt`, `New Alert.kt`, `detailedNotification.kt`)
- **Global Feed**: A central bulletin board for all university-wide announcements and alerts.
- **Broadcast Alerts**: Admins can create and instantly publish new alerts/notifications to the entire system.
- **Detailed View**: Users can click on notifications to read the full, extended content of the alert.

## 9. Form Validation System
- **Strict Data Integrity**: All data entry forms (`NewPayroll`, `AddCourse`, `NewEmployee`, `NewAlert`) implement checks to prevent blank submissions.
- **Universal Alerts**: If validation fails, a reusable `IDKAlert` dialogue gracefully warns the user ("All fields must be filled!") without losing their inputted data.
