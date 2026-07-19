# Student Management System

A console-based Java application to manage student records, with data automatically saved to disk so it persists between runs.

## Features
- Add a new student (name, roll number, grade, email)
- Edit an existing student's details
- Search for a student by roll number (case-insensitive)
- Display all students in a formatted table-style list
- Remove a student by roll number
- Prevents duplicate roll numbers
- Validates required fields aren't left empty
- Validates basic email format
- Data persists automatically between runs (saved to `students_data.ser`)

## Architecture
- `Student` — data model, implements `Serializable` for storage
- `StudentManagementSystem` — handles CRUD operations and file persistence
- `Main` — runs the console menu and input validation

## Concepts Used
- Object-Oriented Programming (model / logic / UI separation)
- `ArrayList<Student>` for in-memory storage
- File I/O via `ObjectOutputStream` / `ObjectInputStream` (Java serialization)
- Regex-based input validation
- `Scanner` with a String-based menu (avoids input-type exceptions entirely)

## How to Run
```bash
javac Main.java Student.java StudentManagementSystem.java
java Main
```

Running the program creates/updates a `students_data.ser` file in the same folder — that's where the saved records live.