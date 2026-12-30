package Lab3;

import java.util.Scanner;

public class Practice3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number");
            return;
        }

        Employee[] employees = new Employee[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEmployee " + (i + 1));
            System.out.print("Employee ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Name: ");
            String name = scanner.nextLine();
            System.out.print("Basic Salary: ");
            double basicSalary = scanner.nextDouble();

            employees[i] = new Employee(id, name, basicSalary);
        }

        System.out.println("\n--- Employee Salary Details ---");
        for (Employee emp : employees) {
            emp.displayInfo();
        }
    }
}

class Employee {
    int id;
    String name;
    double basicSalary;
    double hra;
    double tca;
    double grossSalary;

    public Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
        this.hra = basicSalary * 0.20;
        this.tca = basicSalary * 0.10;
        this.grossSalary = basicSalary + hra + tca;
    }

    public void displayInfo() {
        System.out.println("ID: " + id + ", Name: " + name
                + ", Basic: $" + basicSalary
                + ", HRA: $" + hra
                + ", TCA: $" + tca
                + ", Gross Salary: $" + grossSalary);
    }
}
