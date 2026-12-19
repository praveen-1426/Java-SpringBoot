
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Habit {

    private String name;
    private int currentStreak;
    private LocalDate lastCompletedDate;

    public Habit(String name, int currentStreak,
                 LocalDate lastCompletedDate) {

        this.name = name;
        this.currentStreak = currentStreak;
        this.lastCompletedDate = lastCompletedDate;
    }

    public String getName() {
        return name;
    }

    public int getCurrentStreak() {
        return currentStreak;
    }

    public LocalDate getLastCompletedDate() {
        return lastCompletedDate;
    }

    public void markDoneToday() {

        LocalDate today = LocalDate.now();

        if (lastCompletedDate == null) {
            currentStreak = 1;
        }
        else if (lastCompletedDate.equals(today)) {
            System.out.println(
                "Already completed today!"
            );
            return;
        }
        else {
            long days = ChronoUnit.DAYS.between(
                lastCompletedDate, today
            );

            if (days == 1) {
                currentStreak++;
            } else {
                currentStreak = 1;
            }
        }

        lastCompletedDate = today;

        System.out.println("Habit completed today!");
        System.out.println(
            "Current streak: " + currentStreak + " days"
        );
    }

    public void displayHabit() {

        System.out.println(
            "Habit: " + name +
            " | Streak: " + currentStreak +
            " days" +
            " | Last completed: " + lastCompletedDate
        );
    }
}
