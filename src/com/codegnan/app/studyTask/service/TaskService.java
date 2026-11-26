
package com.codegnan.app.studyTask.service;

import com.codegnan.app.studyTask.entity.CodingTask;
import com.codegnan.app.studyTask.entity.ReadingTask;
import com.codegnan.app.studyTask.entity.StudyTask;
import com.codegnan.app.studyTask.entity.TaskStatus;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

public class TaskService {

    private ArrayList<StudyTask> tasks = new ArrayList<>();
    private HashSet<String> subjects = new HashSet<>();

    private FileManger fileManager = new FileManger();

    private int nextId = 1;

    private String[] priorities = {"Low", "Medium", "High"};

    // Constructor: Load previously saved tasks
    public TaskService() throws IOException {

        tasks = new ArrayList<>(fileManager.loadTasks());

        for (StudyTask task : tasks) {

            subjects.add(
                    task.getSubject().trim().toUpperCase(Locale.ROOT)
            );

            if (task.getId() >= nextId) {
                nextId = task.getId() + 1;
            }
        }

        System.out.println("Tasks loaded successfully.");
    }

    // Add Reading or Coding task
    public void addTask(String type, String title, String subject,
                        String priority, int estimatedMinutes) {

        StudyTask task;

        if (type.equalsIgnoreCase("Reading")) {

            task = new ReadingTask(
                    nextId, title, subject, priority, estimatedMinutes
            );

        } else if (type.equalsIgnoreCase("Coding")) {

            task = new CodingTask(
                    nextId, title, subject, priority, estimatedMinutes
            );

        } else {
            System.out.println("Invalid task type.");
            return;
        }

        tasks.add(task);

        try {
            fileManager.saveTask(tasks);

            subjects.add(subject.trim().toUpperCase(Locale.ROOT));

            System.out.println("Task added successfully.");
            System.out.println("Task ID: " + nextId);

            nextId++;

        } catch (IOException e) {

            tasks.remove(task);

            System.out.println("Unable to save task: " + e.getMessage());
        }
    }

    // View all tasks
    public void viewAllTasks() {

        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }

        for (StudyTask task : tasks) {
            displayTask(task);
        }
    }

    // View pending tasks
    public void viewPending() {

        boolean found = false;

        for (StudyTask task : tasks) {

            if (task.getStatus() == TaskStatus.PENDING) {

                displayTask(task);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No pending tasks found.");
        }
    }

    // Mark task as completed
    public void markDone(int id) {

        for (StudyTask task : tasks) {

            if (task.getId() == id) {

                if (task.getStatus() == TaskStatus.DONE) {
                    System.out.println("Task is already completed.");
                    return;
                }

                task.markDone();

                try {
                    fileManager.saveTask(tasks);

                    System.out.println("Task marked as DONE.");

                } catch (IOException e) {

                    // Restore original status if saving fails
                    task.markPending();

                    System.out.println(
                            "Unable to save task: " + e.getMessage()
                    );
                }

                return;
            }
        }

        System.out.println("Task ID not found.");
    }

    // Display individual task
    private void displayTask(StudyTask task) {

        System.out.println("-----------------------------");
        System.out.println("ID: " + task.getId());
        System.out.println("Type: " + task.getTaskType());
        System.out.println("Title: " + task.getTitle());
        System.out.println("Subject: " + task.getSubject());
        System.out.println("Priority: " + task.getPriority());
        System.out.println("Estimated Minutes: " + task.getEstimatedMinutes());
        System.out.println("Status: " + task.getStatus());
        System.out.println("-----------------------------");
    }

    // Generate progress report
    public String showProgress() {

        int totalTasks = tasks.size();

        int[] counts = new int[2];

        long pendingMinutes = 0;
        long doneMinutes = 0;

        subjects.clear();

        for (StudyTask task : tasks) {

            subjects.add(
                    task.getSubject().trim().toUpperCase(Locale.ROOT)
            );

            if (task.getStatus() == TaskStatus.PENDING) {

                counts[0]++;
                pendingMinutes += task.getEstimatedMinutes();

            } else if (task.getStatus() == TaskStatus.DONE) {

                counts[1]++;
                doneMinutes += task.getEstimatedMinutes();
            }
        }

        StringBuilder report = new StringBuilder();

        report.append("\n========== PROGRESS REPORT ==========\n");
        report.append("Total Tasks: ").append(totalTasks).append("\n");
        report.append("Pending Tasks: ").append(counts[0]).append("\n");
        report.append("Completed Tasks: ").append(counts[1]).append("\n");
        report.append("Distinct Subjects: ").append(subjects.size()).append("\n");
        report.append("Pending Minutes: ").append(pendingMinutes).append("\n");
        report.append("Completed Minutes: ").append(doneMinutes).append("\n");

        if (totalTasks > 0) {

            double percentage = counts[1] * 100.0 / totalTasks;

            report.append("Completion Percentage: ")
                    .append(String.format(Locale.ROOT, "%.2f%%", percentage))
                    .append("\n");
        }

        report.append("=====================================\n");

        System.out.println(report);

        return report.toString();
    }

    // Save progress report
    public void saveProgressReport(String report) {

        try {
            fileManager.saveReport(report);

        } catch (IOException e) {

            System.out.println(
                    "Unable to save report: " + e.getMessage()
            );
        }
    }
}


















//package com.codegnan.app.studyTask.service;
//
//import com.codegnan.app.studyTask.entity.CodingTask;
//import com.codegnan.app.studyTask.entity.ReadingTask;
//import com.codegnan.app.studyTask.entity.StudyTask;
//import com.codegnan.app.studyTask.entity.TaskStatus;
//
//import java.io.IOException;
//import java.util.ArrayList;
//import java.util.HashSet;
//import java.util.Locale;
//
//public class TaskService {
//    private ArrayList<StudyTask> tasks = new ArrayList<>();
//
//    private HashSet<String> subjects = new HashSet<>();
//
//    private FileManger fileManager = new FileManger();
//
//    private int nextId = 1;
//
//    private String[] priorities = {"Low", "Medium", "High"};
//
//    // Constructor: Load previously saved tasks
//    public TaskService() {
//
//        try {
//            tasks = new ArrayList<>(fileManager.loadTasks());
//
//            for (StudyTask task : tasks) {
//
//                subjects.add(
//                        task.getSubject().trim().toUpperCase(Locale.ROOT)
//                );
//
//                if (task.getId() >= nextId) {
//                    nextId = task.getId() + 1;
//                }
//            }
//
//            System.out.println("Tasks loaded successfully.");
//
//        } catch (IOException e) {
//            System.out.println("Error loading tasks: " + e.getMessage());
//        }
//    }
//
//    // Add Reading or Coding task
//    public void addTask(String type, String title, String subject,
//                        String priority, int estimatedMinutes) {
//
//        StudyTask task;
//
//        if (type.equalsIgnoreCase("Reading")) {
//
//            task = new ReadingTask(
//                    nextId, title, subject, priority, estimatedMinutes
//            );
//
//        } else if (type.equalsIgnoreCase("Coding")) {
//
//            task = new CodingTask(
//                    nextId, title, subject, priority, estimatedMinutes
//            );
//
//        } else {
//            System.out.println("Invalid task type.");
//            return;
//        }
//
//        tasks.add(task);
//
//        try {
//            fileManager.saveTask(tasks);
//
//            subjects.add(subject.trim().toUpperCase(Locale.ROOT));
//
//            System.out.println("Task added successfully.");
//            System.out.println("Task ID: " + nextId);
//
//            nextId++;
//
//        } catch (IOException e) {
//
//            tasks.remove(task);
//
//            System.out.println("Unable to save task: " + e.getMessage());
//        }
//    }
//
//    // View all tasks
//    public void viewAllTasks() {
//
//        if (tasks.isEmpty()) {
//            System.out.println("No tasks yet.");
//            return;
//        }
//
//        for (StudyTask task : tasks) {
//            displayTask(task);
//        }
//    }
//
//    // View pending tasks
//    public void viewPending() {
//
//        boolean found = false;
//
//        for (StudyTask task : tasks) {
//
//            if (task.getStatus() == TaskStatus.PENDING) {
//
//                displayTask(task);
//                found = true;
//            }
//        }
//
//        if (!found) {
//            System.out.println("No pending tasks found.");
//        }
//    }
//
//    // Mark task as completed
//    public void markDone(int id) {
//
//        for (StudyTask task : tasks) {
//
//            if (task.getId() == id) {
//
//                if (task.getStatus() == TaskStatus.DONE) {
//                    System.out.println("Task is already completed.");
//                    return;
//                }
//
//                task.markDone();
//
//                try {
//                    fileManager.saveTask(tasks);
//                    System.out.println("Task marked as DONE.");
//
//                } catch (IOException e) {
//
//                    // Restore pending status if saving fails
//                    // This method is added to the entity in a later
//                    // improvement if rollback support is required.
//                    System.out.println("Unable to save task: " + e.getMessage());
//                }
//
//                return;
//            }
//        }
//
//        System.out.println("Task ID not found.");
//    }
//
//    // Display individual task
//    private void displayTask(StudyTask task) {
//
//        System.out.println("-----------------------------");
//        System.out.println("ID: " + task.getId());
//        System.out.println("Type: " + task.getTaskType());
//        System.out.println("Title: " + task.getTitle());
//        System.out.println("Subject: " + task.getSubject());
//        System.out.println("Priority: " + task.getPriority());
//        System.out.println("Estimated Minutes: " + task.getEstimatedMinutes());
//        System.out.println("Status: " + task.getStatus());
//        System.out.println("-----------------------------");
//    }
//
//    // Generate progress report
//    public String showProgress() {
//
//        int totalTasks = tasks.size();
//
//        int[] counts = new int[2];
//
//        long pendingMinutes = 0;
//        long doneMinutes = 0;
//
//        subjects.clear();
//
//        for (StudyTask task : tasks) {
//
//            subjects.add(
//                    task.getSubject().trim().toUpperCase(Locale.ROOT)
//            );
//
//            if (task.getStatus() == TaskStatus.PENDING) {
//
//                counts[0]++;
//                pendingMinutes += task.getEstimatedMinutes();
//
//            } else if (task.getStatus() == TaskStatus.DONE) {
//
//                counts[1]++;
//                doneMinutes += task.getEstimatedMinutes();
//            }
//        }
//
//        StringBuilder report = new StringBuilder();
//
//        report.append("\n========== PROGRESS REPORT ==========\n");
//        report.append("Total Tasks: ").append(totalTasks).append("\n");
//        report.append("Pending Tasks: ").append(counts[0]).append("\n");
//        report.append("Completed Tasks: ").append(counts[1]).append("\n");
//        report.append("Distinct Subjects: ").append(subjects.size()).append("\n");
//        report.append("Pending Minutes: ").append(pendingMinutes).append("\n");
//        report.append("Completed Minutes: ").append(doneMinutes).append("\n");
//
//        if (totalTasks > 0) {
//
//            double percentage =
//                    counts[1] * 100.0 / totalTasks;
//
//            report.append("Completion Percentage: ")
//                    .append(String.format("%.2f%%", percentage))
//                    .append("\n");
//        }
//
//        report.append("=====================================\n");
//
//        System.out.println(report);
//
//        return report.toString();
//    }
//
//    // Save progress report
//    public void saveProgressReport() {
//
//        String report = showProgress();
//
//        try {
//            fileManager.saveReport(report);
//        } catch (IOException e) {
//            System.out.println("Unable to save report: " + e.getMessage());
//        }
//    }
//}
