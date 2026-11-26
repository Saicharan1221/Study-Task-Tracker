package com.codegnan.app.studyTask.service;

import com.codegnan.app.studyTask.entity.CodingTask;
import com.codegnan.app.studyTask.entity.ReadingTask;
import com.codegnan.app.studyTask.entity.StudyTask;
import com.codegnan.app.studyTask.entity.TaskStatus;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FileManger {

    private static final Path dataFolder = Path.of("data");

    public static final Path taskFile =
            dataFolder.resolve("tasks.txt");

    public static final Path reportFile =
            dataFolder.resolve("report.txt");

    // Create data folder
    public void createDataFolder() throws IOException {

        if (Files.exists(dataFolder)) {
            if (!Files.isDirectory(dataFolder)) {
                throw new IOException("Data path is not a directory.");
            }
        } else {
            Files.createDirectories(dataFolder);
        }
    }

    // Save tasks using a temporary file
    public void saveTask(List<StudyTask> tasks) throws IOException {

        createDataFolder();

        Path tempFile = Files.createTempFile(
                dataFolder, "tasks-", ".tmp"
        );

        try {
            try (BufferedWriter writer = Files.newBufferedWriter(
                    tempFile, StandardCharsets.UTF_8)) {

                for (StudyTask task : tasks) {

                    writer.write(
                            task.getId() + "|" +
                                    task.getTaskType() + "|" +
                                    task.getTitle() + "|" +
                                    task.getSubject() + "|" +
                                    task.getPriority() + "|" +
                                    task.getEstimatedMinutes() + "|" +
                                    task.getStatus()
                    );

                    writer.newLine();
                }
            }

            replaceFile(tempFile, taskFile);

            System.out.println("Tasks saved successfully.");

        } finally {
            Files.deleteIfExists(tempFile);
        }
    }

    // Load tasks
    public List<StudyTask> loadTasks() throws IOException {

        List<StudyTask> tasks = new ArrayList<>();
        Set<Integer> taskIds = new HashSet<>();

        if (!Files.exists(taskFile)) {
            return tasks;
        }

        try (BufferedReader reader = Files.newBufferedReader(
                taskFile, StandardCharsets.UTF_8)) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {

                lineNumber++;

                try {
                    String[] data = line.split("\\|", -1);

                    // Validate field count
                    if (data.length != 7) {
                        throw new IOException("Expected exactly 7 fields.");
                    }

                    // Validate ID
                    int id = Integer.parseInt(data[0].trim());

                    if (id <= 0) {
                        throw new IOException("Task ID must be positive.");
                    }

                    if (!taskIds.add(id)) {
                        throw new IOException("Duplicate task ID: " + id);
                    }

                    String type = data[1].trim();
                    String title = data[2].trim();
                    String subject = data[3].trim();
                    String priority = data[4].trim();

                    // Validate title
                    if (title.isEmpty()) {
                        throw new IOException("Task title cannot be empty.");
                    }

                    // Validate subject
                    if (subject.isEmpty()) {
                        throw new IOException("Task subject cannot be empty.");
                    }

                    // Validate priority
                    if (!priority.equals("Low") &&
                            !priority.equals("Medium") &&
                            !priority.equals("High")) {

                        throw new IOException("Invalid task priority: " + priority);
                    }

                    // Validate minutes
                    int minutes = Integer.parseInt(data[5].trim());

                    if (minutes < 1 || minutes > 1440) {
                        throw new IOException(
                                "Estimated minutes must be between 1 and 1440."
                        );
                    }

                    // Validate status
                    TaskStatus status;

                    try {
                        status = TaskStatus.valueOf(data[6].trim());
                    } catch (IllegalArgumentException e) {
                        throw new IOException("Invalid task status: " + data[6]);
                    }

                    // Create task based on type
                    StudyTask task;

                    if (type.equals("Reading")) {

                        task = new ReadingTask(
                                id, title, subject, priority, minutes
                        );

                    } else if (type.equals("Coding")) {

                        task = new CodingTask(
                                id, title, subject, priority, minutes
                        );

                    } else {
                        throw new IOException("Invalid task type: " + type);
                    }

                    // Restore task status
                    if (status == TaskStatus.DONE) {
                        task.markDone();
                    }

                    tasks.add(task);

                } catch (NumberFormatException e) {
                    throw new IOException(
                            "Invalid number at line " + lineNumber, e
                    );
                } catch (IOException e) {
                    throw new IOException(
                            "Invalid task at line " + lineNumber +
                                    ": " + e.getMessage(), e
                    );
                }
            }
        }

        return tasks;
    }

    // Save progress report
    public void saveReport(String report) throws IOException {

        createDataFolder();

        Path tempFile = Files.createTempFile(
                dataFolder, "report-", ".tmp"
        );

        try {
            try (BufferedWriter writer = Files.newBufferedWriter(
                    tempFile, StandardCharsets.UTF_8)) {

                writer.write(report);
            }

            replaceFile(tempFile, reportFile);

            System.out.println("Report saved successfully.");

        } finally {
            Files.deleteIfExists(tempFile);
        }
    }

    // Replace original file safely
    private void replaceFile(Path tempFile, Path targetFile)
            throws IOException {

        try {
            Files.move(
                    tempFile,
                    targetFile,
                    StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE
            );

        } catch (AtomicMoveNotSupportedException e) {

            Files.move(
                    tempFile,
                    targetFile,
                    StandardCopyOption.REPLACE_EXISTING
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
//import java.util.HashSet;
//import java.util.Set;
//
//import java.io.*;
//import java.util.ArrayList;
//import java.util.List;
//
//public class FileManger {
//    private static final File dataFolder = new File("data");
//    //create text.txt file inside the dataFoler
//    public static final File taskFile = new File(dataFolder,"task.txt");
//    //create report.txt file inside the dataFoler
//    public  static final File reportFile=new File(dataFolder,"report.txt");
//
//    //Create dataFoler
//
//    public void createDataFolder() throws IOException{
//        if(!dataFolder.exists()){
//            if(!dataFolder.mkdir()) {
//                throw new IOException("Unable to create data folder");
//            }
//        }
//        System.out.println("Data folder is ready.");
//    }
//
//    //Save Task Method
//
//    public void saveTask(List<StudyTask> tasks)throws IOException{
//
//        createDataFolder();
//
//        try(BufferedWriter writer=new BufferedWriter(new FileWriter(taskFile))){
//            for(StudyTask task:tasks){
//                writer.write(
//                        task.getId() + "|" +
//                                task.getTaskType()+"|"+
//                                task.getTitle() + "|" +
//                                task.getSubject() + "|" +
//                                task.getPriority() + "|" +
//                                task.getEstimatedMinutes() + "|" +
//                                task.getStatus()
//
//                );
//                writer.newLine();
//            }
//
//        }
//        System.out.println("Tasks saved successfully.");
//
//    }
//
//
//    //LoadTask
//    public List<StudyTask> loadTasks() throws IOException {
//
//        List<StudyTask> tasks = new ArrayList<>();
//        Set<Integer> taskIds = new HashSet<>();
//
//        if (!taskFile.exists()) {
//            return tasks;
//        }
//
//        try (BufferedReader reader =
//                     new BufferedReader(new FileReader(taskFile))) {
//
//            String line;
//
//            while ((line = reader.readLine()) != null) {
//
//                String[] data = line.split("\\|", -1);
//
//                if (data.length != 7) {
//                    throw new IOException("Invalid task record: " + line);
//                }
//
//                int id = Integer.parseInt(data[0]);
//                if (id <= 0) {
//                    throw new IOException("Task ID must be positive.");
//                }
//
//                if (!taskIds.add(id)) {
//                    throw new IOException("Duplicate task ID: " + id);
//                }
//                String type = data[1];
//                String title = data[2];
//                String subject = data[3];
//
//                if (title.trim().isEmpty()) {
//                    throw new IOException("Task title cannot be empty.");
//                }
//
//                if (subject.trim().isEmpty()) {
//                    throw new IOException("Task subject cannot be empty.");
//                }
//
//                String priority = data[4];
//
//                if (!priority.equals("Low") &&
//                        !priority.equals("Medium") &&
//                        !priority.equals("High")) {
//
//                    throw new IOException("Invalid task priority: " + priority);
//                }
//
//                int minutes = Integer.parseInt(data[5]);
//
//                TaskStatus status = TaskStatus.valueOf(data[6]);
//
//                StudyTask task;
//
//                if (type.equals("Reading")) {
//                    task = new ReadingTask(
//                            id, title, subject, priority, minutes
//                    );
//                } else if (type.equals("Coding")) {
//                    task = new CodingTask(
//                            id, title, subject, priority, minutes
//                    );
//                } else {
//                    throw new IOException("Invalid task type");
//                }
//
//                if (status == TaskStatus.DONE) {
//                    task.markDone();
//                }
//
//                tasks.add(task);
//            }
//        }
//
//        return tasks;
//    }
//    //SaveReport
//    public void saveReport(String report) throws IOException {
//
//        createDataFolder();
//
//        try (BufferedWriter writer =
//                     new BufferedWriter(new FileWriter(reportFile))) {
//
//            writer.write(report);
//        }
//
//        System.out.println("Report saved successfully.");
//    }
//
//
//
//
//}
