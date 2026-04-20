# Simple Documentation

## Overview
This is a Jetpack Compose Android app for basic academic and HR workflows.
It includes UI screens for login, dashboards, students, courses, employees, payroll, leaves, notifications, and settings.

## Tech Stack
- Kotlin
- Android Jetpack Compose (Material 3)
- Min SDK: 31
- Target/Compile SDK: 36
- Single-activity app (`MainActivity`)

## Current App Behavior
- App entry point: `MainActivity`
- Currently rendered screen: `HRDashboard()`
- Other screens exist as composables but are not connected through `NavHost` navigation yet.

## Main Screen Groups
- Auth: Login, OTP/Auth popup
- Dashboards: Main Dashboard, HR Dashboard
- Students: Student list, Student details
- Courses: Course list, Course details, Add course
- Employees/HR: Employee list, Employee details, New employee, New payroll, Leaves, Payslips
- Alerts: Notifications, Detailed notification, New alert
- Settings: Profile and app preference controls

## Data and Logic Status
- Most data is hardcoded sample data.
- Many click handlers are placeholders.
- Forms/screens are mostly UI-focused and prototype-level.

## Run the App
1. Open the project in Android Studio.
2. Sync Gradle.
3. Run on emulator/device using the `app` module.

## Notes
- Package name: `com.example.idk`
- App appears to be aligned with the provided Figma design reference.
