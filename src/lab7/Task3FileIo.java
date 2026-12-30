package lab7;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Task3FileIo {
    public static void main(String[] args) throws IOException {
        Path outDir = Path.of("out/lab7");
        Files.createDirectories(outDir);
        Path report = outDir.resolve("summary.csv");

        List<String> lines = List.of(
            "id,name,gpa",
            "S01,Alice,3.90",
            "S02,Bob,3.65",
            "S03,Charlie,3.40"
        );
        Files.write(report, lines, StandardCharsets.UTF_8);
        System.out.println("Task 3 wrote: " + report.toAbsolutePath() + " (" + Files.readAllLines(report).size() + " lines)");
    }
}
