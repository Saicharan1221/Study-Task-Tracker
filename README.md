# Study Task Tracker

## Project Description

Study Task Tracker is a console-based Java application used to manage reading and coding tasks. It allows students to organize study activities, track pending and completed tasks, and view their study progress.

## Features

1. Add Reading Tasks
2. Add Coding Tasks
3. View All Tasks
4. View Pending Tasks
5. Mark Tasks as Completed
6. View Progress Report
7. Save and Load Tasks Using File Handling
8. Save Progress Reports

## Technologies Used

- Java 21
- Object-Oriented Programming
- ArrayList
- HashSet
- Arrays
- Enum
- Exception Handling
- File Handling
- BufferedReader and BufferedWriter

## Project Structure

```text
Study Task Tracker
│
├── src
│   └── com.codegnan.app.studyTask
│       ├── entity
│       │   ├── StudyTask.java
│       │   ├── ReadingTask.java
│       │   ├── CodingTask.java
│       │   └── TaskStatus.java
│       │
│       ├── service
│       │   ├── TaskService.java
│       │   └── FileManager.java
│       │
│       └── mainProgram
│           └── MainProgram.java
│
├── data
│   ├── tasks.txt
│   └── report.txt
│
└── README.md
```

## Main Modules

**1. Task Entry**

- Add reading and coding tasks.
- Enter task title, subject, priority, and estimated study time.
- Automatically generate task IDs.

**2. Task Lists**

- View all tasks.
- View only pending tasks.
- Display task details and status.

**3. Task Completion**

- Mark pending tasks as completed.
- Prevent completing an already completed task.
- Maintain completed task history.

**4. Progress Reports**

- Display total, pending, and completed tasks.
- Count distinct subjects.
- Calculate pending and completed study minutes.
- Calculate task completion percentage.
- Save the progress report.

## File Storage

The application stores task details in `data/tasks.txt`.

Progress reports are stored in `data/report.txt`.

Task information is maintained using file handling so that saved tasks can be loaded when the application starts again.

## How to Run

1. Install JDK 21.
2. Open the project in IntelliJ IDEA or Eclipse.
3. Configure the Java JDK.
4. Open `MainProgram.java`.
5. Run the main method.
6. Use the console menu to manage study tasks.

## Author

Boggula Sai Charan
