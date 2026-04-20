# Project Architecture

This project is an Android application built using **Jetpack Compose** and **Kotlin**. It follows a simple single-activity architecture where all screens are implemented as Compose functions.

## Key Components
- **`MainActivity.kt`**: The entry point of the app. It sets up the theme and hosts `AppNavigation`.
- **`AppNavigation.kt`**: Contains the `NavHost` and manages all routing between different UI pages (Dashboard, Settings, specific lists, etc.).
- **`data.kt`**: A centralized local, in-memory "database" that holds all the hardcoded states (`globalStudents`, `globalEmployees`, `allCourses`, etc.) as well as the data classes.

## State Management
State is managed using Compose's `mutableStateListOf` and `mutableStateOf` within `data.kt`. Updates to these global lists automatically trigger recomposition in the UI.
