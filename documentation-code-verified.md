## App Overview
- [REAL] This is a single-activity Jetpack Compose app with UI modules for dashboard, students, HR, courses, notifications, settings, and forms, launched from [app/src/main/java/com/example/idk/MainActivity.kt](app/src/main/java/com/example/idk/MainActivity.kt).
- [REAL] The current runtime entry in MainActivity directly renders HRDashboard, while other screens are present as separate composables.
- [STUB] Most business data and interactions are local/mock-driven, with no production persistence or backend integration in code.

## Key Screens & Features
- [REAL] Login: username/password fields with password visibility toggle and callback trigger in [app/src/main/java/com/example/idk/ui/Pages/loginPage.kt](app/src/main/java/com/example/idk/ui/Pages/loginPage.kt).
- [REAL] Dashboard: greeting, search bar UI, and module shortcut cards in [app/src/main/java/com/example/idk/ui/Pages/mainDashboard.kt](app/src/main/java/com/example/idk/ui/Pages/mainDashboard.kt).
- [REAL] HR Dashboard: quick actions for employee, payroll, payslip, and leave modules in [app/src/main/java/com/example/idk/ui/Pages/HRDashboard.kt](app/src/main/java/com/example/idk/ui/Pages/HRDashboard.kt).
- [REAL] Students: search plus multi-filter chips (batch/branch/category) over local list data in [app/src/main/java/com/example/idk/ui/Pages/Students.kt](app/src/main/java/com/example/idk/ui/Pages/Students.kt).
- [REAL] Student Details: static student profile view with fields and current-courses grid in [app/src/main/java/com/example/idk/ui/Pages/StudentDetails.kt](app/src/main/java/com/example/idk/ui/Pages/StudentDetails.kt).
- [REAL] Employees: searchable/filterable employee list with local delete action in [app/src/main/java/com/example/idk/ui/Pages/Employee.kt](app/src/main/java/com/example/idk/ui/Pages/Employee.kt).
- [REAL] Employee Details: static employee profile and current-courses grid in [app/src/main/java/com/example/idk/ui/Pages/EmployeeDetails.kt](app/src/main/java/com/example/idk/ui/Pages/EmployeeDetails.kt).
- [REAL] Payslips: searchable/filterable cards with local accept/reject status updates in [app/src/main/java/com/example/idk/ui/Pages/Payslips.kt](app/src/main/java/com/example/idk/ui/Pages/Payslips.kt).
- [REAL] Leaves: searchable/filterable cards with local accept/reject status updates in [app/src/main/java/com/example/idk/ui/Pages/Leave.kt](app/src/main/java/com/example/idk/ui/Pages/Leave.kt).
- [REAL] Courses: searchable grid of predefined course cards in [app/src/main/java/com/example/idk/ui/Pages/Courses.kt](app/src/main/java/com/example/idk/ui/Pages/Courses.kt).
- [REAL] Course Details/Add Course: editable logistics rows and form fields backed by local mutable state in [app/src/main/java/com/example/idk/ui/Pages/Course Details.kt](app/src/main/java/com/example/idk/ui/Pages/Course%20Details.kt) and [app/src/main/java/com/example/idk/ui/Pages/AddCourse.kt](app/src/main/java/com/example/idk/ui/Pages/AddCourse.kt).
- [REAL] Settings/New Alert/New Employee/New Payroll/OTP dialog: implemented as local UI/state flows in [app/src/main/java/com/example/idk/ui/Pages/Settings.kt](app/src/main/java/com/example/idk/ui/Pages/Settings.kt), [app/src/main/java/com/example/idk/ui/Pages/New Alert.kt](app/src/main/java/com/example/idk/ui/Pages/New%20Alert.kt), [app/src/main/java/com/example/idk/ui/Pages/NewEmployee.kt](app/src/main/java/com/example/idk/ui/Pages/NewEmployee.kt), [app/src/main/java/com/example/idk/ui/Pages/NewPayroll.kt](app/src/main/java/com/example/idk/ui/Pages/NewPayroll.kt), and [app/src/main/java/com/example/idk/ui/Pages/OTP.kt](app/src/main/java/com/example/idk/ui/Pages/OTP.kt).
- [STUB] Several click targets are placeholders with empty handlers, so some end-to-end actions are not wired.

## Core Components
- [REAL] Activities: one launcher activity defined in [app/src/main/AndroidManifest.xml](app/src/main/AndroidManifest.xml) and implemented in [app/src/main/java/com/example/idk/MainActivity.kt](app/src/main/java/com/example/idk/MainActivity.kt).
- [REAL] Fragments: none found in source.
- [REAL] ViewModels: none found in source; state is held directly in composables via remember/mutableState APIs.

## Local Database & Stubs
- [REAL] No Room, SharedPreferences, DataStore, SQLite layer, DAO, or entity classes are present in [app/src/main/java](app/src/main/java) and [app/build.gradle.kts](app/build.gradle.kts).
- [STUB] Data is hardcoded in top-level lists/objects inside screen files, including courses, students, employees, payslips, leaves, notifications, and profile details.
- [STUB] Runtime changes are local to in-memory state lists and do not persist across app restarts.
- [STUB] Role switching (Admin/Employee/Student) is not implemented as an app-level auth/routing toggle; only a Role text input appears in new employee form.

## Data Flow
- [REAL] UI renders from hardcoded lists and local remember state, then applies client-side search/filter/sort before display.
- [REAL] Approve/reject/delete/edit interactions mutate local mutable state collections and immediately recompose UI.
- [STUB] There is no repository/network/persistence write-back path, so data resets to defaults on relaunch.

## Navigation Structure
- [STUB] The app does not use NavHost/NavController, and routing is not centralized in a navigation graph.
- [STUB] Screen transitions are mostly implied through clickable UI elements, but many handlers are currently empty.
- [STUB] Alternate screens are toggled manually in MainActivity by commenting/uncommenting composable calls rather than role-based runtime navigation.
