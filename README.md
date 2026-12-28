# Study Task Tracker

A console-based standalone Java application developed to help students organize reading and coding tasks, track task completion, and monitor their study progress. This project demonstrates the practical implementation of Core Java concepts, Object-Oriented Programming principles, Collections Framework, and File Handling.

## Project Overview

The Study Task Tracker allows users to manage their study activities through a menu-driven console interface.

Users can create reading and coding tasks, view pending tasks, mark tasks as completed, and generate progress reports. The application also stores task information in text files so that previously saved tasks can be loaded when the application starts again.

## Technologies Used

- **Programming Language:** Java
- **Java Version:** Java 21
- **Application Type:** Console-Based Standalone Application
- **IDE:** IntelliJ IDEA
- **Build Tool:** Not Applicable
- **Data Storage:** Text File Handling

## Concepts Covered

- Java Fundamentals
- Object-Oriented Programming
- Abstraction
- Encapsulation
- Inheritance
- Method Overriding
- Runtime Polymorphism
- Classes and Objects
- Constructors and Methods
- Collections Framework
- ArrayList
- HashSet
- Arrays
- Enum
- Exception Handling
- File Handling
- BufferedReader and BufferedWriter

## Features

1. Add a new Reading Task.
2. Add a new Coding Task.
3. View all study tasks.
4. View only pending tasks.
5. Mark pending tasks as completed.
6. Prevent marking an already completed task again.
7. Automatically generate unique task IDs.
8. Generate progress reports.
9. Calculate total, pending, and completed tasks.
10. Track distinct subjects and estimated study time.
11. Calculate task completion percentage.
12. Save and load task information using text files.
13. Save progress reports to a text file.

## Project Structure

```text
Study Task Tracker/
│
├── src/
│   └── com/
│       └── codegnan/
│           └── app/
│               └── studyTask/
│                   │
│                   ├── entity/
│                   │   ├── StudyTask.java
│                   │   ├── ReadingTask.java
│                   │   ├── CodingTask.java
│                   │   └── TaskStatus.java
│                   │
│                   ├── service/
│                   │   ├── TaskService.java
│                   │   └── FileManager.java
│                   │
│                   └── mainProgram/
│                       └── MainProgram.java
│
├── data/
│   ├── tasks.txt
│   └── report.txt
│
└── README.md
```

## Prerequisites

Make sure the following software is installed:

- Java Development Kit (JDK) 21 or above
- IntelliJ IDEA or any Java-compatible IDE
- Git (optional, for version control)

## How to Run the Project

### Step 1: Clone the Repository

```bash
git clone https://github.com/Saicharan1221/Study-Task-Tracker.git
```

### Step 2: Navigate to the Project Directory

```bash
cd Study-Task-Tracker
```

### Step 3: Open the Project

Open the project in IntelliJ IDEA or Eclipse and configure JDK 21.

### Step 4: Execute the Application

Navigate to:

```text
src/com/codegnan/app/studyTask/mainProgram/MainProgram.java
```

Run the `main()` method to start the application.

## Sample Application Output

```text
========== STUDY TASK TRACKER ==========
1. Add Reading Task
2. Add Coding Task
3. View All Tasks
4. View Pending Tasks
5. Mark Task as Done
6. View and Save Progress Report
0. Exit
========================================

Enter your choice: 1

Enter task title: Java OOP Concepts
Enter subject: Java

1. Low
2. Medium
3. High

Select priority: 2

Enter estimated minutes (1-1440): 60

Task added successfully.
Task ID: 1

Enter your choice: 3

-----------------------------
ID: 1
Type: Reading
Title: Java OOP Concepts
Subject: Java
Priority: Medium
Estimated Minutes: 60
Status: PENDING
-----------------------------

Enter your choice: 0

Thank you for using Study Task Tracker!
```

## Learning Outcomes

After studying and implementing this project, learners will be able to:

- Understand and apply Core Java concepts.
- Implement Object-Oriented Programming principles.
- Develop applications using abstraction, inheritance, and polymorphism.
- Manage collections using ArrayList and HashSet.
- Handle runtime exceptions and invalid user input.
- Perform file-based data storage and retrieval.
- Develop menu-driven console applications.
- Implement practical task management and progress tracking functionality.

## Future Enhancements

- Integrate MySQL using JDBC.
- Implement user authentication.
- Add task update and delete functionality.
- Introduce task deadlines and reminders.
- Add sorting and filtering functionality.
- Develop a graphical user interface using Java Swing.

## Author

**Boggula Sai Charan**

- GitHub: https://github.com/Saicharan1221

## License

This project is available for educational and learning purposes.
