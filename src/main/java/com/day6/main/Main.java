package com.day6.main;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

import com.day6.dao.BugDAO;
import com.day6.exceptions.EmptyTitleException;
import com.day6.exceptions.InvalidSeverityException;
import com.day6.models.Bug;
import com.day6.models.Task;
import com.day6.models.User;
import com.day6.services.IssueService;

public class Main {

    // Error Logger
    public static void logError(Exception e) {

        try (
                FileWriter fw =
                        new FileWriter("error.log", true)
        ) {

            fw.write(e.getMessage() + "\n");

        } catch (IOException ex) {

            System.out.println("Log file error.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        IssueService service = new IssueService();

        BugDAO dao = new BugDAO();

        int choice;

        do {

            System.out.println("\n===== Bug Tracker Menu =====");

            System.out.println("1. Add Bug");
            System.out.println("2. Add Task");
            System.out.println("3. View All Issues");
            System.out.println("4. Update Bug Status");
            System.out.println("5. Delete Bug");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1:

                        System.out.print("Enter Bug ID: ");
                        int bugId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Severity (LOW/MEDIUM/HIGH): ");
                        String sev = sc.nextLine();

                        System.out.print("Enter User ID: ");
                        int uid = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Username: ");
                        String uname = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        User user =
                                new User(uid, uname, email);

                        Bug bug =
                                new Bug(
                                        bugId,
                                        title,
                                        user,
                                        sev
                                );

                        service.addIssue(bug);

                        dao.insertBug(bug);

                        break;

                    case 2:

                        System.out.print("Enter Task ID: ");
                        int taskId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Task Title: ");
                        String taskTitle = sc.nextLine();

                        System.out.print("Enter Estimated Hours: ");
                        int hours = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter User ID: ");
                        int tUid = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Username: ");
                        String tUname = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String tEmail = sc.nextLine();

                        User taskUser =
                                new User(
                                        tUid,
                                        tUname,
                                        tEmail
                                );

                        Task task =
                                new Task(
                                        taskId,
                                        taskTitle,
                                        taskUser,
                                        hours
                                );

                        service.addIssue(task);

                        System.out.println("Task Added.");

                        break;

                    case 3:

                        service.displayAllIssues();

                        System.out.println(
                                "\nDatabase Bugs:"
                        );

                        List<String> bugs =
                                dao.getAllBugs();

                        for (String b : bugs) {

                            System.out.println(b);
                        }

                        break;

                    case 4:

                        System.out.print("Enter Bug ID: ");

                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print(
                                "Enter New Status: "
                        );

                        String status = sc.nextLine();

                        dao.updateStatus(updateId, status);

                        break;

                    case 5:

                        System.out.print(
                                "Enter Bug ID to Delete: "
                        );

                        int deleteId = sc.nextInt();

                        dao.deleteBug(deleteId);

                        break;

                    case 6:

                        System.out.println("Exiting...");

                        break;

                    default:

                        System.out.println(
                                "Invalid Choice"
                        );
                }

            } catch (
                    InvalidSeverityException |
                    EmptyTitleException e
            ) {

                System.out.println(
                        "Custom Exception: "
                                + e.getMessage()
                );

                logError(e);

            } catch (IllegalArgumentException e) {

                System.out.println(
                        "Invalid severity entered."
                );

                logError(e);

            } catch (Exception e) {

                System.out.println(
                        "Unexpected Error: "
                                + e.getMessage()
                );

                logError(e);
            }

        } while (choice != 6);

        sc.close();
    }
}