
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TaskList {

    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    // Add a new task
    public void addTask(String title, String priority) {
        Task task = new Task(nextId, title, priority);

        tasks.add(task);
        System.out.println("Task added successfully!");
        System.out.println("Task ID: " + nextId);

        nextId++;
    }

    // Display all tasks
    public void listTasks() {

        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        tasks.sort(
            Comparator.comparing(Task::isCompleted)
        );

        System.out.println("\n----- YOUR TASKS -----");

        for (Task task : tasks) {
            task.displayTask();
        }
    }

    // Complete task using ID
    public void completeTask(int id) {

        for (Task task : tasks) {

            if (task.getId() == id) {

                if (task.isCompleted()) {
                    System.out.println("Task is already completed.");
                } else {
                    task.markCompleted();
                    System.out.println("Task completed successfully!");
                }

                return;
            }
        }

        System.out.println("Invalid Task ID!");
    }
}
