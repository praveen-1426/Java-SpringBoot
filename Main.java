
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Load previous data
        TaskList taskList = new TaskList(
            FileStorage.loadTasks("tasks.txt")
        );

        HabitTracker habitTracker = new HabitTracker(
            FileStorage.loadHabits("habits.txt")
        );

        System.out.println("Welcome to TaskForge!");

        while (true) {

            System.out.println("\n===== TASKFORGE MENU =====");
            System.out.println("1. Add Task");
            System.out.println("2. List Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Filter Tasks");
            System.out.println("5. Add Habit");
            System.out.println("6. List Habits");
            System.out.println("7. Mark Habit Done Today");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number!");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter task title: ");
                    String title = sc.nextLine();

                    if (title.trim().isEmpty()) {
                        System.out.println("Title cannot be empty.");
                        break;
                    }

                    System.out.print("Enter priority (LOW/MEDIUM/HIGH): ");
                    String p = sc.nextLine().toUpperCase();

                    try {
                        Priority priority = Priority.valueOf(p);

                        System.out.print("Enter category: ");
                        String category = sc.nextLine();

                        if (category.trim().isEmpty()) {
                            System.out.println("Category cannot be empty.");
                            break;
                        }

                        taskList.addTask(title, priority, category);

                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid priority!");
                    }
                    break;

                case 2:
                    taskList.listTasks();
                    break;

                case 3:
                    System.out.print("Enter task ID: ");

                    try {
                        int id = Integer.parseInt(sc.nextLine());
                        taskList.completeTask(id);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid task ID!");
                    }
                    break;

                case 4:
                    System.out.println("1. Filter by Category");
                    System.out.println("2. Filter by Priority");
                    System.out.print("Choose filter: ");

                    try {
                        int filter = Integer.parseInt(sc.nextLine());

                        if (filter == 1) {
                            System.out.print("Enter category: ");
                            String category = sc.nextLine();

                            taskList.filterTasks("category", category);

                        } else if (filter == 2) {
                            System.out.print("Enter priority: ");
                            String priority = sc.nextLine();

                            try {
                                Priority.valueOf(priority.toUpperCase());
                                taskList.filterTasks("priority", priority);
                            } catch (IllegalArgumentException e) {
                                System.out.println("Invalid priority!");
                            }

                        } else {
                            System.out.println("Invalid filter choice!");
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Enter a valid number!");
                    }
                    break;

                case 5:
                    System.out.print("Enter habit name: ");
                    String habitName = sc.nextLine();

                    if (!habitName.trim().isEmpty()) {
                        habitTracker.addHabit(habitName);
                    } else {
                        System.out.println("Habit name cannot be empty.");
                    }
                    break;

                case 6:
                    habitTracker.listHabits();
                    break;

                case 7:
                    System.out.print("Enter habit name: ");
                    String name = sc.nextLine();

                    habitTracker.markDoneToday(name);
                    break;

                case 8:

                    // Save all data before exit
                    FileStorage.saveTasks(
                        taskList.getTasks(), "tasks.txt"
                    );

                    FileStorage.saveHabits(
                        habitTracker.getHabits(), "habits.txt"
                    );

                    System.out.println("Data saved successfully!");
                    System.out.println("Thank you for using TaskForge!");

                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
