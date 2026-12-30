package lab7;

import java.util.*;

public class Task5MapSummary {
    public static void main(String[] args) {
        List<Task1Models.Student> students = List.of(
            new Task1Models.Student("S01", "Alice", 3.90),
            new Task1Models.Student("S02", "Bob", 3.65),
            new Task1Models.Student("S03", "Charlie", 3.40),
            new Task1Models.Student("S04", "Dana", 3.85)
        );

        Map<String, List<Task1Models.Student>> tiers = new LinkedHashMap<>();
        tiers.put("DeanList", new ArrayList<>());
        tiers.put("Standard", new ArrayList<>());

        for (Task1Models.Student s : students) {
            String key = s.gpa() >= 3.70 ? "DeanList" : "Standard";
            tiers.get(key).add(s);
        }

        tiers.forEach((k, v) -> System.out.println("Task 5 " + k + ": " + v.size()));
    }
}
