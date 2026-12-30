package lab7;

import java.util.Objects;

public class Task1Models {
    public interface Identifiable {
        String id();
    }

    public record Student(String id, String name, double gpa) implements Identifiable {
        public Student {
            Objects.requireNonNull(id, "id");
            Objects.requireNonNull(name, "name");
            if (gpa < 0.0 || gpa > 4.0) {
                throw new IllegalArgumentException("GPA out of range: " + gpa);
            }
        }
    }

    public static void main(String[] args) {
        Student s = new Student("S01", "Alice", 3.75);
        System.out.println("Task 1 OK: " + s);
    }
}
