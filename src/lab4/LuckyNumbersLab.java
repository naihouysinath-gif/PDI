package lab4;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class LuckyNumbersLab {
    public static void main(String[] args) throws IOException {
        Random rand = new Random();

        try (BufferedWriter bw = Files.newBuffered0Writer(Path.of("LuckyNumber.csv"))) {
            for (int i = 0; i < 500; i++) {
                bw.write(Integer.toString(rand.nextInt(1000) + 1));
                bw.newLine();
            }
        }
        System.out.println("=== Ex 1: LuckyNumber.csv ===");
        List<String> ex1Lines = Files.readAllLines(Path.of("LuckyNumber.csv"));
        System.out.println("Count: " + ex1Lines.size() + " | First 10: " + ex1Lines.subList(0, Math.min(10, ex1Lines.size())));

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        Path dir = Path.of("Ex2LuckyNumber");
        Files.createDirectories(dir);

        for (int i = 1; i <= n; i++) {
            Path file = dir.resolve("file" + i + ".csv");
            try (BufferedWriter bw = Files.newBufferedWriter(file)) {
                for (int j = 0; j < 20; j++) {
                    bw.write(Integer.toString(rand.nextInt(100) + 1));
                    bw.newLine();
                }
            }
        }

        List<Integer> allNumbers = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            Path file = dir.resolve("file" + i + ".csv");
            for (String line : Files.readAllLines(file)) {
                if (!line.isBlank()) {
                    allNumbers.add(Integer.parseInt(line.trim()));
                }
            }
        }

        System.out.println("Total numbers read: " + allNumbers.size() +
                " | Min: " + Collections.min(allNumbers) +
                " | Max: " + Collections.max(allNumbers));
    }
}
