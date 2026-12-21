# Simple Task List Application

A Java-based console application for managing daily tasks. Users can add, view, remove, and mark tasks as completed. The application uses Java Collections for in-memory task management and File I/O for persistent storage.

## 1. Project Overview

The objective of this project is to develop a simple task management application using Core Java concepts, Object-Oriented Programming, the Java Collections Framework, exception handling, and file handling.

The application separates user interaction, business logic, task data, and persistence responsibilities into different classes.

## 2. Features

- Add new tasks.
- View all existing tasks.
- Remove tasks using their IDs.
- Mark tasks as completed.
- Validate task inputs and task IDs.
- Handle tasks using Java Collections.
- Save and load task records using local file storage.
- Preserve task information between application executions.

## 3. Technologies Used

- Java 17+
- Object-Oriented Programming
- Java Collections Framework
- ArrayList and List
- Java File I/O
- Exception Handling
- Git and GitHub

## 4. Project Structure


SimpleTaskListApplication/
├── src/
│   ├── Main.java
│   ├── model/
│   │   └── Task.java
│   ├── repository/
│   │   ├── TaskRepository.java
│   │   └── FileTaskRepository.java
│   ├── service/
│   │   └── TaskService.java
│   └── exception/
│       └── TaskNotFoundException.java
│
├── data/
│   └── .gitkeep
│
├── docs/
│   └── screenshots/
│
├── .gitignore
└── README.md


## 5. Application Architecture

The application follows a layered structure.

- **Main:** Handles the console menu, user input, and application flow.
- **Model:** Defines the Task entity and its properties.
- **Service:** Implements task management operations, validation, and business logic.
- **Repository:** Defines the task persistence contract.
- **FileTaskRepository:** Implements file-based task storage and retrieval.
- **Exception:** Contains the custom TaskNotFoundException.

## 6. Data Persistence

The application stores task records in:

- data/tasks.txt

Java File I/O is used to save and load task information.

Task titles are encoded when stored so that special characters and the record delimiter do not interfere with the file format.

The task file is generated locally when the application saves its first task. Runtime task data is excluded from Git using `.gitignore`.

## 7. How to Compile and Run

### Prerequisites

- Java Development Kit (JDK) 17 or later.
- Command Prompt or PowerShell.

Verify the Java installation:

- java -version
- javac -version

### Compile

Open a terminal in the project root directory.

For Windows PowerShell:

- javac -encoding UTF-8 -d out (Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName })


### Run

- java -cp out Main

The application displays a console menu through which users can perform task operations.

## 8. Testing

Manual testing covers:

- Core task management operations.
- Input validation and invalid task IDs.
- Empty and special-character task titles.
- Task ID management.
- File creation, saving, and loading.
- Persistence across application restarts.
- File-format and error handling.


## 9. Screenshots

Add application screenshots to:

- docs/screenshots/

Included screenshots demonstrating the menu, task creation, task listing, task completion, task removal, and persistence after restarting the application.

## 10. Project Status

Core application implementation, final testing and documentation were completed before submission.