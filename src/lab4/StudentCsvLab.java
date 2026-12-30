package lab4;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class StudentCsvLab {
    static class Student {
        String name, id, gender;
        Student(String name, String id, String gender) {
            this.name = name; this.id = id; this.gender = gender;
        }
        String toCsv() { return name + "," + id + "," + gender; }
    }

    public static void main(String[] args) throws IOException {
        Path ex3File = Path.of("Ex3StudentData.csv");
        Path mainFile = Path.of("StudentData.csv");

        List<Student> students = new ArrayList<>(List.of(
            new Student("Sinath Naihouy", "e2025001", "Female"),
            new Student("Mony Viseth Setha", "e2025002", "Male"),
            new Student("Sov Kenkimseng", "e2025003", "Male")
        ));
        writeStudents(ex3File, students);
        writeStudents(mainFile, students);

        List<Student> loaded = readStudents(mainFile);
        System.out.println("=== Ex 4: Loaded Students ===");
        loaded.forEach(s -> System.out.println(s.toCsv()));

        loaded.add(new Student("Phou Sekang", "e2025004", "Male"));
        loaded.add(new Student("Tim Rommnea", "e2025005", "Female"));
        loaded.add(new Student("Keo Makniouddom", "e2025006", "Male"));
        loaded.sort(Comparator.comparing(s -> s.name.toLowerCase()));
        writeStudents(mainFile, loaded);

        System.out.println("=== Ex 5: Sorted Students ===");
        readStudents(mainFile).forEach(s -> System.out.println(s.toCsv()));
    }

    private static void writeStudents(Path path, List<Student> list) throws IOException {
        try (BufferedWriter bw = Files.newBufferedWriter(path)) {
            bw.write("name,id,gender");
            bw.newLine();
            for (Student s : list) {
                bw.write(s.toCsv());
                bw.newLine();
            }
        }
    }

    private static List<Student> readStudents(Path path) throws IOException {
        List<Student> list = new ArrayList<>();
        List<String> lines = Files.readAllLines(path);
        for (int i = 1; i < lines.size(); i++) {
            String[] p = lines.get(i).split(",");
            if (p.length >= 3) {
                list.add(new Student(p[0].trim(), p[1].trim(), p[2].trim()));
            }
        }
        return list;
    }
}
