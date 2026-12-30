package lab7;

import java.util.Comparator;
import java.util.List;

public class Task2Collections {
    public static void main(String[] args) {
        List<Task1Models.Student> students = List.of(
            new Task1Models.Student("S03", "Charlie", 3.40),
            new Task1Models.Student("S01", "Alice", 3.90),
            new Task1Models.Student("S02", "Bob", 3.65)
        );

        List<Task1Models.Student> ranked = students.stream()
            .sorted(Comparator.comparingDouble(Task1Models.Student::gpa).reversed())
            .toList();

        ranked.forEach(st -> System.out.println("Task 2 ranked: " + st.id() + " -> " + st.gpa()));
    }
}
