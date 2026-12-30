package lab4;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class ScoresAnalysisLab {
    record Candidate(String id, String gender, String group, String education,
                     int math, int english, int computer, double avg) {}

    public static void main(String[] args) throws IOException {
        Path csvPath = Path.of("candidates.csv");
        if (!Files.exists(csvPath)) {
            System.out.println("Place the downloaded dataset at candidates.csv to run Exercises 6 & 7.");
            return;
        }
        List<Candidate> list = loadCandidates(csvPath);
        printStats(list);
        exportGroupFiles(list, List.of("group A", "group B", "group C", "group D"));
    }

    static List<Candidate> loadCandidates(Path path) throws IOException {
        List<Candidate> out = new ArrayList<>();
        for (String line : Files.readAllLines(path)) {
            String[] c = line.split(",");
            if (c.length < 7) continue;
            String first = c[0].trim().replace("\"", "");
            if (!first.matches("\\d+")) continue;
            int math = Integer.parseInt(c[4].trim());
            int eng = Integer.parseInt(c[5].trim());
            int comp = Integer.parseInt(c[6].trim());
            double avg = (c.length >= 9)
                    ? parseDoubleSafe(c[8], (math + eng + comp) / 3.0)
                    : (math + eng + comp) / 3.0;
            out.add(new Candidate(first, c[1].trim(), c[2].trim(), c[3].trim(), math, eng, comp, avg));
        }
        return out;
    }

    static double parseDoubleSafe(String s, double fallback) {
        try {
            return Double.parseDouble(s.trim());
        } catch (Exception e) {
            return fallback;
        }
    }

    static void printStats(List<Candidate> list) {
        int total = list.size();
        long male = list.stream().filter(c -> c.gender.equalsIgnoreCase("male")).count();
        long female = list.stream().filter(c -> c.gender.equalsIgnoreCase("female")).count();
        System.out.printf("Total: %d | Male: %.2f%% | Female: %.2f%%%n",
                total, pct(male, total), pct(female, total));

        List<Candidate> top90 = list.stream().filter(c -> c.avg >= 90).toList();
        long topMale = top90.stream().filter(c -> c.gender.equalsIgnoreCase("male")).count();
        long topFemale = top90.stream().filter(c -> c.gender.equalsIgnoreCase("female")).count();
        System.out.printf("Avg >= 90: %d | Male: %.2f%% | Female: %.2f%%%n",
                top90.size(), pct(topMale, top90.size()), pct(topFemale, top90.size()));

        long all85 = list.stream()
                .filter(c -> c.math >= 85 && c.english >= 85 && c.computer >= 85)
                .count();
        System.out.println("All subjects >= 85: " + all85);
    }

    static void exportGroupFiles(List<Candidate> list, List<String> groups) throws IOException {
        for (String g : groups) {
            List<Candidate> subset = list.stream()
                    .filter(c -> c.group.equalsIgnoreCase(g))
                    .toList();
            String fileName = g.replaceAll("\\s+", "") + ".csv";
            long male = subset.stream().filter(c -> c.gender.equalsIgnoreCase("male")).count();
            long female = subset.stream().filter(c -> c.gender.equalsIgnoreCase("female")).count();
            try (BufferedWriter bw = Files.newBufferedWriter(Path.of(fileName))) {
                bw.write("ID,Gender,Group,Education,Math,English,Computer,Average");
                bw.newLine();
                for (Candidate c : subset) {
                    bw.write(String.join(",", c.id, c.gender, c.group, c.education,
                            String.valueOf(c.math), String.valueOf(c.english), String.valueOf(c.computer),
                            String.format(Locale.US, "%.2f", c.avg)));
                    bw.newLine();
                }
                bw.write(String.format(Locale.US, "SUMMARY,Total=%d,Male=%.2f%%,Female=%.2f%%",
                        subset.size(), pct(male, subset.size()), pct(female, subset.size())));
                bw.newLine();
            }
        }
    }

    static double pct(long part, long total) {
        return total == 0 ? 0.0 : (part * 100.0) / total;
    }
}