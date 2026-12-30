package Lab3;

import java.util.Scanner;

public class Practice5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of customers: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (n <= 0) {
            System.out.println("Invalid number");
            return;
        }

        BankAccount[] accounts = new BankAccount[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nCustomer " + (i + 1));
            System.out.print("Account Number (14-digit): ");
            String accNum = scanner.nextLine();
            System.out.print("Name: ");
            String name = scanner.nextLine();
            System.out.print("Initial Balance: ");
            double balance = scanner.nextDouble();
            scanner.nextLine();

            accounts[i] = new BankAccount(accNum, name, balance);
        }

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Transactions for " + accounts[i].name + " ---");
            accounts[i].displayInfo();

            System.out.print("Enter amount to deposit: ");
            double depositAmount = scanner.nextDouble();
            accounts[i].deposit(depositAmount);

            System.out.print("Enter amount to withdraw: ");
            double withdrawAmount = scanner.nextDouble();
            accounts[i].withdraw(withdrawAmount);

            System.out.println("\n--- Final Updated Details ---");
            accounts[i].displayInfo();
        }
    }
}

class BankAccount {
    String accountNumber;
    String name;
    double balance;

    public BankAccount(String accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited $" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Successfully withdrew $" + amount);
        } else {
            System.out.println("Withdrawal failed! Insufficient balance or invalid amount.");
        }
    }

    public void displayInfo() {
        System.out.println("Account No: " + accountNumber + ", Name: " + name + ", Balance: $" + balance);
    }
}
