package com.day6minibugtracker;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

import com.day6minibugtracker.dao.BugDAO;
import com.day6minibugtracker.exceptions.EmptyTitleException;
import com.day6minibugtracker.exceptions.InvalidSeverityException;
import com.day6minibugtracker.models.Bug;
import com.day6minibugtracker.models.Task;
import com.day6minibugtracker.services.IssueService;

public class App {

    public static void logError(String message) {

        try (FileWriter writer =
                     new FileWriter("error.log", true)) {

            writer.write(message + "\n");

        } catch (IOException e) {
            System.out.println("Failed to write log file.");
        }
    }

    private static int readInt(Scanner scanner, String prompt) {

        while (true) {

            System.out.print(prompt);

            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            }

            System.out.println("Please enter a valid number.");
            scanner.nextLine();
        }
    }

    private static String readLine(Scanner scanner, String prompt) {

        System.out.print(prompt);
        return scanner.nextLine();
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        IssueService issueService = new IssueService();
        BugDAO bugDAO = new BugDAO();

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try {
                scanner.close();
            } catch (Exception ignored) {
            }
            // Close DB pool if available at runtime
            try {
                Class<?> dbUtil = Class.forName("com.day6minibugtracker.util.DBUtil");
                try {
                    java.lang.reflect.Method m = dbUtil.getMethod("closePool");
                    try {
                        m.invoke(null);
                    } catch (IllegalAccessException e) {
                        // ignore
                    } catch (java.lang.reflect.InvocationTargetException e) {
                        // ignore
                    }
                } catch (NoSuchMethodException ignored) {
                    // method not present - ignore
                }
            } catch (ClassNotFoundException ignored) {
            }
            System.out.println("Application closed successfully.");
        }));

        while (true) {

            System.out.println("\n===== Bug Tracker Menu =====");
            System.out.println("1. Add Bug");
            System.out.println("2. Add Task");
            System.out.println("3. View All Issues");
            System.out.println("4. Update Bug Status");
            System.out.println("5. Delete Bug");
            System.out.println("6. Exit");

            int choice = readInt(scanner, "Enter your choice: ");

            try {

                switch (choice) {

                    case 1:

                        int bugId = readInt(scanner, "Enter Bug ID: ");
                        String bugTitle = readLine(scanner, "Enter Title: ");
                        String assignedTo = readLine(scanner, "Enter Assigned To: ");
                        String severity = readLine(scanner, "Enter Severity (Low/Medium/High): ");

                        Bug bug = new Bug(
                                bugId,
                                bugTitle,
                                assignedTo,
                                severity
                        );

                        issueService.addIssue(bug);
                        bugDAO.insertBug(bug);

                        break;

                    case 2:

                        int taskId = readInt(scanner, "Enter Task ID: ");
                        String taskTitle = readLine(scanner, "Enter Title: ");
                        String taskAssigned = readLine(scanner, "Enter Assigned To: ");
                        int estimatedHours = readInt(scanner, "Enter Estimated Hours: ");

                        Task task = new Task(
                                taskId,
                                taskTitle,
                                taskAssigned,
                                estimatedHours
                        );

                        issueService.addIssue(task);

                        break;

                    case 3:

                        issueService.displayAllIssues();
                        bugDAO.getAllBugs();

                        break;

                    case 4:

                        int updateId = readInt(scanner, "Enter Bug ID: ");
                        String status = readLine(scanner, "Enter New Status: ");

                        bugDAO.updateStatus(updateId, status);

                        break;

                    case 5:

                        int deleteId = readInt(scanner, "Enter Bug ID to Delete: ");
                        bugDAO.deleteBug(deleteId);

                        break;

                    case 6:

                        System.out.println("Exiting Application...");
                        System.exit(0);

                    default:

                        System.out.println("Invalid choice.");
                }

            } catch (InvalidSeverityException |
                     EmptyTitleException | IllegalArgumentException e) {

                System.out.println("Validation Error: " + e.getMessage());
                logError(e.getMessage());

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
                logError(e.getMessage());
            }
        }
    }
}
