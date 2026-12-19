
public class Task {

    private int id;
    private String title;
    private Priority priority;
    private String category;
    private boolean completed;

    public Task(int id, String title,
                Priority priority, String category,
                boolean completed) {

        this.id = id;
        this.title = title;
        this.priority = priority;
        this.category = category;
        this.completed = completed;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Priority getPriority() {
        return priority;
    }

    public String getCategory() {
        return category;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    public void displayTask() {
        System.out.println(
            id + " | " + title +
            " | " + priority +
            " | " + category +
            " | " + (completed ? "[DONE]" : "[PENDING]")
        );
    }
}
