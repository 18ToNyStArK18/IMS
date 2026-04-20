# Navigation Flow

Routing is handled by `androidx.navigation.compose` in `AppNavigation.kt`.

## Roles
Navigation handles two primary roles: **Admin** and **Student**.
- **Admin**: Has access to HR dashboards, payroll, and employee management.
- **Student**: Has access to their specific details, courses, and grades.

## Key Routes
- **`login`**: Initial route (`LoginBox`). Validates against `userCredentials`.
- **`dashboard`**: Main landing page. Adapts UI depending on whether the user is an admin or a student.
- **`hr_dashboard`**: Admin-only panel for HR actions.
- **`students` / `employee` / `courses`**: Directory views for listing records.
- **`student_details/{roll}` / `employee_details/{id}`**: Parameterized routes for specific records.
- **`new_employee` / `new_payroll` / `add_course` / `new_alert`**: Form pages for data entry.
