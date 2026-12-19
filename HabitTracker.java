
import java.util.ArrayList;
import java.util.List;

public class HabitTracker {

    private List<Habit> habits;

    public HabitTracker(List<Habit> savedHabits) {
        habits = new ArrayList<>(savedHabits);
    }

    public void addHabit(String name) {

        for (Habit habit : habits) {
            if (habit.getName().equalsIgnoreCase(name)) {
                System.out.println("Habit already exists!");
                return;
            }
        }

        habits.add(new Habit(name, 0, null));
        System.out.println("Habit added successfully!");
    }

    public void listHabits() {

        if (habits.isEmpty()) {
            System.out.println("No habits available.");
            return;
        }

        System.out.println("\n--- YOUR HABITS ---");

        for (Habit habit : habits) {
            habit.displayHabit();
        }
    }

    public void markDoneToday(String name) {

        for (Habit habit : habits) {

            if (habit.getName().equalsIgnoreCase(name)) {
                habit.markDoneToday();
                return;
            }
        }

        System.out.println("Habit not found!");
    }

    public List<Habit> getHabits() {
        return habits;
    }
}
