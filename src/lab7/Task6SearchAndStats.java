package lab7;

import java.util.*;

public class Task6SearchAndStats {
    public static void main(String[] args) {
        List<Task1Models.Student> students = List.of(
            new Task1Models.Student("S01", "Alice", 3.90),
            new Task1Models.Student("S02", "Bob", 3.65),
            new Task1Models.Student("S03", "Charlie", 3.40)
        );

        DoubleSummaryStatistics stats = students.stream()
            .mapToDouble(Task1Models.Student::gpa)
            .summaryStatistics();

        Optional<Task1Models.Student> found = students.stream()
            .filter(s -> s.id().equals("S02"))
            .findFirst();

        System.out.println("Task 6 avg=" + stats.getAverage() + " max=" + stats.getMax() + " found=" + found.orElse(null));
    }
}
