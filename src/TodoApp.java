import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class TodoApp {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(System.in);
        //  arraylist to store our data
        ArrayList<String> tasks = getTasks();
        boolean running = true;
        //loop to keep our program running
        while(running) {
            System.out.println("\n === TODO APP ===");
            System.out.println("1. Add Task");
            System.out.println("2. View Task");
            System.out.println("3. Delete Task");
            System.out.println("4. Mark Task as complete");
            System.out.println("5. Edit Task");
            System.out.println("6. Exit");
            System.out.println("Choose an option: ");
            // option selection
            int choice = scanner.nextInt();
            scanner.nextLine();
            // condition to manipulate the app based on choice
            switch (choice) {
                case 1 -> {
                    System.out.println("Enter task: ");
                    String task = scanner.nextLine();
                    tasks.add(task);
                    System.out.println("task added!");
                }
                case 2 -> {
                    System.out.println("\n Your Tasks: ");
                    if (tasks.isEmpty()) {
                        System.out.println("No task Yet!");
                    } else {
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.println((i + 1) + ". " + tasks.get(i));
                        }
                    }
                }
                case 3 -> {
                    System.out.println("Enter Task number to delete: ");
                    int delIndex = scanner.nextInt() - 1;
                    if (delIndex > 0 && delIndex < tasks.size()) {
                        tasks.remove(delIndex);
                        System.out.println("Task deleted!");
                    } else {
                        System.out.println("Invalid task number");
                    }
                }
                case 4 -> {
                    System.out.println("Enter task number to mark as complete: ");
                    int compIndex = scanner.nextInt() - 1;
                    if (compIndex >= 0 && compIndex < tasks.size()) {
                        String updated = tasks.get(compIndex) + "(completed)";

                        tasks.set(compIndex, updated);

                        System.out.println("Task completed");
                    } else {
                        System.out.println("Invalid task number!");
                    }
                }
                case 6 -> {
                    running = false;
                    // gonna call the save task method here
                    saveTasks(tasks);
                    System.out.println("Goodbye!");
                }
                case 5 -> {
                    System.out.println("Enter task number to edit: ");
                    int editIndex = scanner.nextInt() - 1;
                    scanner.nextLine();
                    if (editIndex >= 0 && editIndex < tasks.size()) {
                        System.out.println("Enter new task");
                        String newTask = scanner.nextLine();

                        tasks.set(editIndex, newTask);
                        System.out.println("Task edited successfully!");
                    } else {
                        System.out.println("Invalid task number!");
                    }
                }
                default -> System.out.println("Invalid option, try again!");
            }
        }
        scanner.close();
    }

    //    the save task method --- this method enables us to save our tasks in a file
    private static void saveTasks(ArrayList<String> tasks) {
        try {
            FileWriter writer = new FileWriter("tasks.txt");
            for (String task : tasks) {
                writer.write(task + "\n");
            }
            System.out.print("Task saved");
            writer.close();
        }catch (Exception error) {
            System.out.println("Error saving tasks: " + error.getMessage());
        }

    }

    // get tasks method -- this method will get us our saved tasks from the file
    private static ArrayList<String> getTasks() throws FileNotFoundException {
        ArrayList<String> tasks = new ArrayList<>();
        File file = new File("tasks.txt");

        if (file.exists()) {
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                tasks.add(fileScanner.nextLine());
            }
            fileScanner.close();
        }

        return tasks;
    }
}
