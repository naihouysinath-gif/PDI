package lab7;

public class Task4Exceptions {
    public static double parseScore(String raw) {
        if (raw == null || raw.isBlank()) {
            throw new IllegalArgumentException("Score is blank");
        }
        double value = Double.parseDouble(raw.trim());
        if (value < 0.0 || value > 100.0) {
            throw new IllegalArgumentException("Score out of range: " + value);
        }
        return value;
    }

    public static void main(String[] args) {
        String[] inputs = {"95.5", "bad", "120", "82.0"};
        for (String s : inputs) {
            try {
                System.out.println("Task 4 valid: " + parseScore(s));
            } catch (IllegalArgumentException e) {
                System.out.println("Task 4 caught (" + s + "): " + e.getMessage());
            }
        }
    }
}
