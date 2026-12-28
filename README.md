# Mapping Design to Code (Student Class Diagram)

This repository contains a simple Java implementation mapped from a **Student UML Class Diagram**, along with JUnit test cases.

## UML Class Diagram

```text
+-----------------------------------+
|              Student              |
+-----------------------------------+
| - studentId: String               |
| - firstName: String               |
| - lastName: String                |
| - email: String                   |
| - major: String                   |
| - gpa: double                     |
+-----------------------------------+
| + Student(id, first, last, ...)   |
| + getFullName(): String           |
| + getGpa(): double                |
| + updateGpa(newGpa: double): void |
| + displayInfo(): void             |
+-----------------------------------+
```
