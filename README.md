# Student Management System (Console-Based Java)

A menu-driven Java application that manages student records and stores them permanently in a local text file.

## Features

- Add a student with ID, name, age, department, email and subject marks
- View all student records
- Search students by part of their name
- Update student details
- Delete a student record with confirmation
- Add or update subject marks
- Calculate and display the average mark
- Sort students alphabetically by name
- Validate IDs, ages, marks and email addresses
- Save data automatically to `data/students.txt`

## Requirements

- Java JDK 8 or later
- VS Code (optional) with the Java Extension Pack, or any Java IDE

## Project structure

```text
StudentManagementSystem/
├── src/
│   ├── Main.java
│   ├── Student.java
│   └── StudentManager.java
├── data/
│   └── students.txt       # Created automatically when records are saved
├── sample-output.txt
└── README.md
```

## Run using Command Prompt / Terminal

Open a terminal in the `StudentManagementSystem` folder and run:

### Windows

```bat
javac -d out src\Student.java src\StudentManager.java src\Main.java
java -cp out Main
```

### macOS / Linux

```bash
javac -d out src/Student.java src/StudentManager.java src/Main.java
java -cp out Main
```

You can also open the folder in VS Code and run `Main.java` after installing the Java Extension Pack.

## Data storage

The application creates the `data` folder and `students.txt` file automatically in the current working directory when a record is saved. Do not delete this file if you want to keep your records. The file uses a simple pipe-separated format and can be opened with a text editor.

## Notes

- Student IDs must be unique and greater than zero.
- Age must be between 15 and 100.
- Marks must be between 0 and 100.
- A student can have zero to ten subject marks.
- The average is shown as `0.00` if no marks have been entered.
- Run the program from the project root so the `data` folder remains in this project.
