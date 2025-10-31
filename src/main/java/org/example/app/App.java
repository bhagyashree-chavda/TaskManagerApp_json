package org.example.app;

import org.example.service.TaskService;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String filePath = "data/tasks.json"; // JSON file path

        TaskService service = new TaskService(filePath);

        boolean exit = false;

        System.out.println("=== Welcome to Task Manager App ===");

        while (!exit) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Add Task");
            System.out.println("2. List Tasks");
            System.out.println("3. Mark Task as Done");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            String input = scanner.nextLine();

            switch (input) {
                case "1":
                    System.out.print("Enter task title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter due date (YYYY-MM-DD): ");
                    String dueDate = scanner.nextLine();
                    service.addTask(title, dueDate);
                    System.out.println("Task added successfully!");
                    break;

                case "2":
                    System.out.println("\n📄 List of Tasks:");
                    service.listTasks();
                    break;

                case "3":
                    System.out.print("Enter task ID to mark as done: ");
                    int doneId = Integer.parseInt(scanner.nextLine());
                    boolean marked = service.markAsDone(doneId);
                    if (marked) System.out.println("Task marked as completed!");
                    break;

                case "4":
                    System.out.print("Enter task ID to delete: ");
                    int delId = Integer.parseInt(scanner.nextLine());
                    boolean deleted = service.deleteTask(delId);
                    if (deleted) System.out.println("Task deleted successfully!");
                    break;

                case "5":
                    exit = true;
                    System.out.println("Exiting Task Manager. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }

        scanner.close();
    }
}
