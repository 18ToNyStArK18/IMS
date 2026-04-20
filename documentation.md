## App Overview
- [REAL] The app delivers core academic ERP workflows through three implemented modules: Dashboard, Student Details, and Human Resources.
- [REAL] It is built with Jetpack Compose and provides operational UI flows for navigation, search/filtering, and HR actions.
- [STUB] Remaining modules and external integrations are currently simulated with temporary/local implementations.

## Key Screens & Features
- [REAL] Dashboard: iconic landing screen with quick-access cards, a search-first navigation pattern, and latest-info oriented layout.
- [REAL] Settings: supports language/basic configuration flow and general setup controls used by non-technical users.
- [REAL] Academic management: supports course, batch, subject/elective handling, batch movement flow, and category/graduation related management paths.
- [REAL] Communication controls: includes admission-form customization flow and alert sending flow (group/single mode at UI level).
- [REAL] Student Details: batch-oriented student view with normal search for current/former students and advanced filtering.
- [REAL] Human Resources: employee lifecycle handling (admission to exit), customizable employee/payroll forms, payroll approval/rejection actions, leave processing, and advanced employee search.
- [STUB] Features outside these modules are implemented as placeholders, mock flows, or temporary UI/data logic.

## Core Components
- [REAL] Activity layer: single launcher activity in [app/src/main/java/com/example/idk/MainActivity.kt](app/src/main/java/com/example/idk/MainActivity.kt) hosting Compose screens.
- [REAL] Fragment layer: no fragments are used in the current architecture.
- [REAL] ViewModel layer: no ViewModels are currently defined; screen state is managed inside composables.

## Local Database & Stubs
- [REAL] Persistent local storage (Room/SharedPrefs/DataStore) is not wired as a production data layer in the current codebase.
- [STUB] Most business data is currently fed from in-file mock lists/objects and in-memory Compose state.
- [STUB] External modules like SMS/backend sync are represented via temporary local flows rather than real service integration.
- [STUB] Role switching is not implemented as a strict runtime auth-gated toggle; role-oriented behavior is represented through module/screen flows.

## Data Flow
- [REAL] User input from dashboard/student/hr screens updates Compose state and drives search, filters, approvals, and form workflows immediately.
- [STUB] Writes are primarily in-memory and mock-backed, so cross-session persistence and backend synchronization are temporary.
- [REAL] UI behavior for implemented modules is complete at interaction level, while non-core modules remain simulated.

## Navigation Structure
- [REAL] Primary navigation is organized around module entry points from Dashboard into Student Details and Human Resources workflows.
- [REAL] Student flow branches by batch and filter criteria for current/former student retrieval.
- [STUB] Role-restricted routing and fully dynamic end-to-end navigation for all modules are still temporary outside the implemented core modules.
