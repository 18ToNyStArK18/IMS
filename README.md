
# Institute Management System

## Overview
The IDK Management System is a comprehensive Android application built with Kotlin and Jetpack Compose. It serves as a centralized management dashboard with distinct interfaces and permissions for both Administrators and Students. The application handles student records, course directories, employee administration, human resources (HR) tasks, and system notifications.

## Design
Figma link containing low-fidelity and high-fidelity UI designs: 
[Figma Design Link](https://www.figma.com/design/bJFgOgoElOEd00mrr5QZjt/DASS?node-id=0-1&t=GZzzeOmVovsrVNgI-1)

## Features

### Role-Based Authorization
- **Admin Access**: Possesses full control over HR processes, employee directories, student records, and course management functionalities.
- **Student Access**: Operates with a restricted view optimized for observing personal course enrollments and accessible profiles.

### Student Management
- Comprehensive directory listing all registered students.
- Detailed view of individual student profiles and their data.

### Course Management
- Complete catalog of available educational courses.
- Functionality to create and add new courses to the system.
- Detailed breakdown of specific course information.

### Human Resources and Employees
- Dedicated HR Control Dashboard.
- Administration of employee records and individual employee profiles.
- Form inputs for onboarding new employees.
- Payroll management capabilities, including issuing new payrolls and viewing historical payslips.
- System for tracking and managing employee leave requests.

### Notifications and Alerts
- Dedicated interface for composing and broadcasting new system alerts.
- Global notification inbox for viewing system-wide announcements.
- Detailed inspection views for specific notifications.

## Technology Stack
- **Programming Language**: Kotlin
- **UI Toolkit**: Jetpack Compose
- **Navigation**: Jetpack Navigation Compose
- **Design System**: Material Design 3
- **Android SDK**: Minimum API 31, Target API 36

## Architecture and Structure
- `MainActivity.kt`: The initial entry point binding the Compose theme and Surface wrapper.
- `ui/AppNavigation.kt`: Centralized routing and navigation controller managing all screen transitions.
- `ui/Pages/`: Contains the modular UI screens and features (e.g., Dashboard, HRDashboard, Students, Settings).
- `ui/theme/`: Defines the typography, colors, and global styles for the application.
- `ui/Pages/data.kt`: Houses the global mock data structures that power the application state.

## Getting Started
1. Open the repository directory in Android Studio.
2. Wait for Gradle to complete the project synchronization and dependency resolution.
3. Build the project to ensure Compose UI and Navigation libraries are correctly linked.
4. Deploy the application to an Android Virtual Device (AVD) or a physical device running Android 12 (API level 31) or newer.
