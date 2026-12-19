
import model.Task;
import repository.FileTaskRepository;
import service.TaskService;
import exception.TaskNotFoundException;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            // Initialize persistence and business logic.
            FileTaskRepository repository = new FileTaskRepository();

            TaskService taskService = new TaskService(repository);

            System.out.println("====================================");
            System.out.println("       SIMPLE TASK LIST APP");
            System.out.println("====================================");
            System.out.println("Previously saved tasks loaded: "
                    + taskService.getAllTasks().size());

            boolean running = true;

            while (running) {

                displayMenu();

                Integer choice = readInteger(scanner, "Enter your choice: ");
                if (choice == null) {
                    running = false;
                    break;
                }

                try {

                    switch (choice) {

                        case 1:
                            addTask(scanner, taskService);
                            break;

                        case 2:
                            displayTasks(taskService);
                            break;

                        case 3:
                            removeTask(scanner, taskService);
                            break;

                        case 4:
                            completeTask(scanner, taskService);
                            break;

                        case 5:
                            running = false;
                            System.out.println(
                                    "Thank you for using Task List App!");
                            break;

                        default:
                            System.out.println(
                                    "Invalid choice. Please select 1 to 5.");
                    }

                } catch (IOException e) {

                    System.out.println(
                            "Storage error: " + e.getMessage());

                } catch (TaskNotFoundException e) {

                    System.out.println(e.getMessage());

                } catch (IllegalArgumentException e) {

                    System.out.println(e.getMessage());
                }
            }

        } catch (IOException e) {

            System.out.println(
                    "Unable to initialize application: " + e.getMessage());
        }
    }

    // Display menu options.
    private static void displayMenu() {

        System.out.println("\n====================================");
        System.out.println("             MAIN MENU");
        System.out.println("====================================");
        System.out.println("1. Add Task");
        System.out.println("2. View All Tasks");
        System.out.println("3. Remove Task");
        System.out.println("4. Mark Task as Completed");
        System.out.println("5. Exit");
        System.out.println("====================================");
    }

    // Read integer input safely.
    private static Integer readInteger(Scanner scanner, String message) {

        System.out.print(message);
        System.out.flush();

        if (!scanner.hasNextLine()) {
            return null;
        }

        String input = scanner.nextLine().trim();

        try {
            return Integer.parseInt(input);

        } catch (NumberFormatException e) {

            System.out.println("Please enter a valid number.");
            return -1;
        }
    }

    // Add task.
    private static void addTask(
            Scanner scanner, TaskService taskService)
            throws IOException {

        System.out.print("Enter task title: ");

        if (!scanner.hasNextLine()) {
            return;
        }

        String title = scanner.nextLine();

        taskService.addTask(title);

        System.out.println("Task added successfully!");
    }

    // Display all tasks.
    private static void displayTasks(TaskService taskService) {

        List<Task> tasks = taskService.getAllTasks();

        if (tasks.isEmpty()) {

            System.out.println("No tasks available.");
            return;
        }

        System.out.println("\n----------- YOUR TASKS -----------");

        for (Task task : tasks) {
            System.out.println(task);
        }

        System.out.println("----------------------------------");
    }

    // Remove task.
    private static void removeTask(
            Scanner scanner, TaskService taskService)
            throws TaskNotFoundException, IOException {

        Integer id = readInteger(scanner, "Enter task ID to remove: ");

        if (id == null) {
            return;
        }

        if (id < 1) {
            System.out.println("Please enter a valid positive task ID.");
            return;
        }

        taskService.removeTask(id);

        System.out.println("Task removed successfully!");
    }

    // Mark task as completed.
    private static void completeTask(
            Scanner scanner, TaskService taskService)
            throws TaskNotFoundException, IOException {

        Integer id = readInteger(
                scanner, "Enter task ID to mark as completed: ");

        if (id == null) {
            return;
        }

        if (id < 1) {
            System.out.println("Please enter a valid positive task ID.");
            return;
        }

        taskService.markTaskCompleted(id);

        System.out.println("Task marked as completed!");
    }
}
