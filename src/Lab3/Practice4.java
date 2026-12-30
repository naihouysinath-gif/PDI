package Lab3;

import java.util.Scanner;

public class Practice4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number");
            return;
        }

        StudentGrade[] students = new StudentGrade[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1));
            System.out.print("Student ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Name: ");
            String name = scanner.nextLine();

            double totalMarks = 0;
            for (int j = 1; j <= 5; j++) {
                System.out.print("Mark for subject " + j + ": ");
                double mark = scanner.nextDouble();
                totalMarks += mark;
            }

            students[i] = new StudentGrade(id, name, totalMarks);
        }

        System.out.println("\n--- Student Grades Details ---");
        for (StudentGrade s : students) {
            s.displayInfo();
        }
    }
}

class StudentGrade {
    int id;
    String name;
    double totalMarks;
    double average;
    char grade;

    public StudentGrade(int id, String name, double totalMarks) {
        this.id = id;
        this.name = name;
        this.totalMarks = totalMarks;
        this.average = totalMarks / 5.0;
        this.grade = calculateGrade(this.average);
    }

    private char calculateGrade(double avg) {
        if (avg >= 90) {
            return 'A';
        } else if (avg >= 75) {
            return 'B';
        } else if (avg >= 50) {
            return 'C';
        } else {
            return 'F';
        }
    }

    public void displayInfo() {
        System.out.println("ID: " + id + ", Name: " + name
                + ", Total Marks: " + totalMarks
                + ", Average: " + average
                + ", Grade: " + grade);
    }
}
