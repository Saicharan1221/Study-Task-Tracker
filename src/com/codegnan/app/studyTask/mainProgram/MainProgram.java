
package com.codegnan.app.studyTask.mainProgram;

import com.codegnan.app.studyTask.service.TaskService;

import java.io.IOException;
import java.util.Scanner;

public class MainProgram {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            TaskService taskService;

            try {
                taskService = new TaskService();

            } catch (IOException e) {
                System.out.println("Unable to load tasks: " + e.getMessage());
                return;
            }

            int choice;

            do {
                showMenu();

                System.out.print("Enter your choice: ");

                try {
                    choice = Integer.parseInt(sc.nextLine());

                    switch (choice) {

                        case 1:
                            addTask(sc, taskService, "Reading");
                            break;

                        case 2:
                            addTask(sc, taskService, "Coding");
                            break;

                        case 3:
                            taskService.viewAllTasks();
                            break;

                        case 4:
                            taskService.viewPending();
                            break;

                        case 5:
                            markTaskDone(sc, taskService);
                            break;

                        case 6:
                            String report = taskService.showProgress();

                            System.out.print("Do you want to save this report? (yes/no): ");

                            String answer = sc.nextLine();

                            if (answer.equalsIgnoreCase("yes")) {
                                taskService.saveProgressReport(report);
                            } else {
                                System.out.println("Report not saved.");
                            }
                            break;

                        case 0:
                            System.out.println(
                                    "Thank you for using Study Task Tracker!"
                            );
                            break;

                        default:
                            System.out.println("Invalid choice.");
                    }

                } catch (NumberFormatException e) {
                    choice = -1;
                    System.out.println("Please enter a valid number.");
                }

            } while (choice != 0);
        }
    }

    // Display menu
    public static void showMenu() {

        System.out.println("\n========== STUDY TASK TRACKER ==========");
        System.out.println("1. Add Reading Task");
        System.out.println("2. Add Coding Task");
        System.out.println("3. View All Tasks");
        System.out.println("4. View Pending Tasks");
        System.out.println("5. Mark Task as Done");
        System.out.println("6. View and Save Progress Report");
        System.out.println("0. Exit");
        System.out.println("========================================");
    }

    // Add Reading or Coding task
    public static void addTask(Scanner sc, TaskService taskService,
                               String type) {

        System.out.print("Enter task title: ");
        String title = sc.nextLine().trim();

        if (title.isEmpty() || title.contains("|")) {
            System.out.println("Invalid title. Title cannot be empty or contain |.");
            return;
        }

        System.out.print("Enter subject: ");
        String subject = sc.nextLine().trim();

        if (subject.isEmpty() || subject.contains("|")) {
            System.out.println("Invalid subject. Subject cannot be empty or contain |.");
            return;
        }

        System.out.println("1. Low");
        System.out.println("2. Medium");
        System.out.println("3. High");

        System.out.print("Select priority: ");

        int priorityChoice;

        try {
            priorityChoice = Integer.parseInt(sc.nextLine());

        } catch (NumberFormatException e) {
            System.out.println("Invalid priority.");
            return;
        }

        String priority;

        switch (priorityChoice) {

            case 1:
                priority = "Low";
                break;

            case 2:
                priority = "Medium";
                break;

            case 3:
                priority = "High";
                break;

            default:
                System.out.println("Invalid priority.");
                return;
        }

        System.out.print("Enter estimated minutes (1-1440): ");

        int minutes;

        try {
            minutes = Integer.parseInt(sc.nextLine());

        } catch (NumberFormatException e) {
            System.out.println("Invalid minutes.");
            return;
        }

        if (minutes < 1 || minutes > 1440) {
            System.out.println("Minutes must be between 1 and 1440.");
            return;
        }

        taskService.addTask(type, title, subject, priority, minutes);
    }

    // Mark task as completed
    public static void markTaskDone(Scanner sc,
                                    TaskService taskService) {

        System.out.print("Enter task ID: ");

        try {
            int id = Integer.parseInt(sc.nextLine());

            taskService.markDone(id);

        } catch (NumberFormatException e) {
            System.out.println("Invalid task ID.");
        }
    }
}






















/*package com.codegnan.app.studyTask.mainProgram;

import com.codegnan.app.studyTask.service.FileManger;
import com.codegnan.app.studyTask.service.TaskService;

import java.io.IOException;
import java.util.Scanner;

public class MainProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        TaskService taskService = new TaskService();

        int choice;

        do {
            showMenu();

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addTask(sc, taskService, "Reading");
                        break;

                    case 2:
                        addTask(sc, taskService, "Coding");
                        break;

                    case 3:
                        taskService.viewAllTasks();
                        break;

                    case 4:
                        taskService.viewPending();
                        break;

                    case 5:
                        markTaskDone(sc, taskService);
                        break;

                    case 6:
                        taskService.saveProgressReport();
                        break;

                    case 0:
                        System.out.println("Thank you for using Study Task Tracker!");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (NumberFormatException e) {
                choice = -1;
                System.out.println("Please enter a valid number.");
            }

        } while (choice != 0);

        sc.close();
    }

    public static void showMenu() {

        System.out.println("\n========== STUDY TASK TRACKER ==========");
        System.out.println("1. Add Reading Task");
        System.out.println("2. Add Coding Task");
        System.out.println("3. View All Tasks");
        System.out.println("4. View Pending Tasks");
        System.out.println("5. Mark Task as Done");
        System.out.println("6. View and Save Progress Report");
        System.out.println("0. Exit");
        System.out.println("========================================");
    }

    public static void addTask(Scanner sc, TaskService taskService,
                               String type) {

        System.out.print("Enter task title: ");
        String title = sc.nextLine().trim();

        if (title.isEmpty()) {
            System.out.println("Title cannot be empty.");
            return;
        }

        System.out.print("Enter subject: ");
        String subject = sc.nextLine().trim();

        if (subject.isEmpty()) {
            System.out.println("Subject cannot be empty.");
            return;
        }

        System.out.println("1. Low");
        System.out.println("2. Medium");
        System.out.println("3. High");

        System.out.print("Select priority: ");

        int priorityChoice;

        try {
            priorityChoice = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid priority.");
            return;
        }

        String priority;

        switch (priorityChoice) {
            case 1:
                priority = "Low";
                break;
            case 2:
                priority = "Medium";
                break;
            case 3:
                priority = "High";
                break;
            default:
                System.out.println("Invalid priority.");
                return;
        }

        System.out.print("Enter estimated minutes (1-1440): ");

        int minutes;

        try {
            minutes = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid minutes.");
            return;
        }

        if (minutes < 1 || minutes > 1440) {
            System.out.println("Minutes must be between 1 and 1440.");
            return;
        }

        taskService.addTask(type, title, subject, priority, minutes);
    }

    public static void markTaskDone(Scanner sc,
                                    TaskService taskService) {

        System.out.print("Enter task ID: ");

        try {
            int id = Integer.parseInt(sc.nextLine());
            taskService.markDone(id);

        } catch (NumberFormatException e) {
            System.out.println("Invalid task ID.");
        }
    }



}*/
