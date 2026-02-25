# Student Course Registration System (Java Console-Based Project)

## Overview
This project is a **Console-Based Student Course Registration System** implemented in **Java**.  
It simulates how a university manages students, courses, registrations, and grades.

The system demonstrates **Java fundamentals**, **Object-Oriented Programming (OOP)**, and **file handling**.

---

## Features
- Add students
- View all students
- Search a student by ID (recursive search)
- Add courses
- Register students to courses
- Assign grades to students
- View registrations
- Calculate average grades for students
- Display pass/fail status per course
- View courses registered by a student
- Save the report to a file (`report.txt`)

---

## Technical Details
- **Programming Language:** Java
- **Project Type:** Console-based
- **Java Concepts Used:**
    - Variables, data types, operators
    - Conditional statements (`if/else`) and loops (`for`, `while`)
    - Arrays to store students, courses, and registrations
    - Methods, including overloading
    - **OOP Principles:** Encapsulation, Inheritance, Polymorphism, Interfaces
    - Enum for grade status (`PASS` / `FAIL`)
    - Exception handling and custom exception (`StudentNotFoundException`)
    - Java **LocalDate API** for registration date
    - File I/O using `FileWriter` and try-with-resources

---

## Package Structure
university/
├── model/        # Student, Course, Registration, Gradable interface, Enums
├── service/      # StudentService, CourseService, RegistrationService
├── exception/    # Custom exceptions
└── main/         # UniversityApp.java (Main program)

---

## How to Run
1. Open the project in **IntelliJ IDEA**.
2. Compile the project.
3. Run `UniversityApp.java`.
4. Use the console menu to interact:
    - Enter numbers corresponding to menu options.
    - Add students and courses first, then register students and assign grades.
    - Option 8 saves a **report.txt** file in the project root folder.
    - Option 9 calculates a student’s average grade.
    - Option 10 lists all courses a student is registered in.

---

## Sample Console Interaction
— University System Menu —
1.	Add Student
2.	View Students
3.	Add Course
4.	Search Student by ID
5.	Register student to course
6.	Assign grade
7.	View registrations
8. Calculate student’s average grade 
9. View courses registered by student
10. Save Report to File 
0. Exit
Choose: 1
Enter student ID: 101
Enter student name: Alice
Student added.

---

## Design Decisions
- **Registration class** stores both student, course, and grade.
- **Gradable interface** implemented by `RegistrationService` to calculate average grades.
- **Pass/Fail** determined via enum based on grade thresholds.
- **Encapsulation**: All arrays are private, accessed via getters in service classes.
- **Polymorphism**: Interface usage demonstrates polymorphic behavior.

---

## Output File
- `report.txt` is generated in the **project root folder**.
- Contains students, courses, grades, pass/fail status, and average grades.

---

## Author
**Shahd Ayman Galal**  
B.Sc. Computer Science, Pharos University, Alexandria  
GitHub: [https://github.com/shahdayman52](https://github.com/shahdayman52)  
LinkedIn: [https://www.linkedin.com/in/shahd-ayman-466125221](https://www.linkedin.com/in/shahd-ayman-466125221)