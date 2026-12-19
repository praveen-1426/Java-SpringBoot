
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

public class FileStorage {

    private static String encode(String value) {
        return Base64.getEncoder().encodeToString(
            value.getBytes(StandardCharsets.UTF_8)
        );
    }

    private static String decode(String value) {
        return new String(
            Base64.getDecoder().decode(value),
            StandardCharsets.UTF_8
        );
    }

    // Save tasks
    public static void saveTasks(
            List<Task> tasks, String fileName) {

        try (BufferedWriter writer = Files.newBufferedWriter(
                Paths.get(fileName),
                StandardCharsets.UTF_8)) {

            for (Task task : tasks) {

                writer.write(
                    task.getId() + "|" +
                    encode(task.getTitle()) + "|" +
                    task.getPriority().name() + "|" +
                    encode(task.getCategory()) + "|" +
                    task.isCompleted()
                );

                writer.newLine();
            }

            System.out.println("Tasks saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    // Load tasks
    public static List<Task> loadTasks(String fileName) {

        List<Task> tasks = new ArrayList<>();
        Path path = Paths.get(fileName);

        if (!Files.exists(path)) {
            return tasks;
        }

        try (BufferedReader reader = Files.newBufferedReader(
                path, StandardCharsets.UTF_8)) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {
                    String[] data = line.split("\\|", -1);

                    if (data.length != 5) {
                        continue;
                    }

                    int id = Integer.parseInt(data[0]);
                    String title = decode(data[1]);
                    Priority priority = Priority.valueOf(data[2]);
                    String category = decode(data[3]);
                    boolean completed = Boolean.parseBoolean(data[4]);

                    if (!data[4].equals("true")
                            && !data[4].equals("false")) {
                        continue;
                    }

                    tasks.add(new Task(
                        id, title, priority, category, completed
                    ));

                } catch (IllegalArgumentException e) {
                    System.out.println("Skipping corrupted task record.");
                }
            }

        } catch (IOException e) {
            System.out.println("Could not read tasks file.");
        }

        return tasks;
    }

    // Save habits
    public static void saveHabits(
            List<Habit> habits, String fileName) {

        try (BufferedWriter writer = Files.newBufferedWriter(
                Paths.get(fileName),
                StandardCharsets.UTF_8)) {

            for (Habit habit : habits) {

                writer.write(
                    encode(habit.getName()) + "|" +
                    habit.getCurrentStreak() + "|" +
                    (habit.getLastCompletedDate() == null
                        ? "-"
                        : habit.getLastCompletedDate().toString())
                );

                writer.newLine();
            }

            System.out.println("Habits saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving habits: " + e.getMessage());
        }
    }

    // Load habits
    public static List<Habit> loadHabits(String fileName) {

        List<Habit> habits = new ArrayList<>();
        Path path = Paths.get(fileName);

        if (!Files.exists(path)) {
            return habits;
        }

        try (BufferedReader reader = Files.newBufferedReader(
                path, StandardCharsets.UTF_8)) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {
                    String[] data = line.split("\\|", -1);

                    if (data.length != 3) {
                        continue;
                    }

                    String name = decode(data[0]);
                    int streak = Integer.parseInt(data[1]);

                    if (streak < 0 || name.trim().isEmpty()) {
                        continue;
                    }

                    LocalDate date = data[2].equals("-")
                        ? null
                        : LocalDate.parse(data[2]);

                    habits.add(new Habit(name, streak, date));

                } catch (IllegalArgumentException e) {
                    System.out.println("Skipping corrupted habit record.");
                }
            }

        } catch (IOException e) {
            System.out.println("Could not read habits file.");
        }

        return habits;
    }
}
