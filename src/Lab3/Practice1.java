package Lab3;

import java.util.Scanner;

public class Practice1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of books: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number");
            return;
        }

        Book[] books = new Book[n];
        double total = 0;

        for (int i = 0; i < n; i++) {
            System.out.println("\nBook " + (i + 1));
            System.out.print("Book ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Title: ");
            String title = scanner.nextLine();
            System.out.print("Author: ");
            String author = scanner.nextLine();
            System.out.print("Price: ");
            double price = scanner.nextDouble();

            books[i] = new Book(id, title, author, price);
            total = total + price;
        }

        System.out.println("\n--- Book Details ---");
        for (Book b : books) {
            b.displayInfo();
        }

        double average = total / n;
        System.out.println("\nAverage price: $" + average);
    }
}

class Book {
    int id;
    String title;
    String author;
    double price;

    public Book(int id, String title, String author, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public void displayInfo() {
        System.out.println("ID: " + id + ", Title: " + title
                + ", Author: " + author + ", Price: $" + price);
    }
}
