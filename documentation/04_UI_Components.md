# UI & Form Guidelines

All screens and partial components are located in `app/src/main/java/com/example/idk/ui/Pages/` and `app/src/main/java/com/example/idk/ui/components/`.

## Common Elements
- **`IDKAlert`**: A reusable popup component for success or error dialogues. Used universally for form submissions.
- **Forms**: Data entry forms (e.g., `NewEmployee`, `AddCourse`, `NewPayroll`) contain blank-field validation logic. Empty submissions trigger the `IDKAlert` component automatically.
- **Image Assets**: Extensive use of `painterResource` with  drawables imported from Figma as .svg files (`R.drawable.*`) for custom stylized UI elements (boxes, backgrounds, buttons).