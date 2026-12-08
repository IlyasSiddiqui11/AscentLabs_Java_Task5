import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Task5Java {
    private static final String DEFAULT_INPUT_FILE = "students.txt";
    private static final String DEFAULT_OUTPUT_FILE = "student_report.txt";

    public static void main(String[] args) {
        if (args.length > 2) {
            System.err.println("Usage: java Task5Java [input-file [output-file]]");
            return;
        }

        try {
            Path inputFile = Path.of(args.length >= 1 ? args[0] : DEFAULT_INPUT_FILE);
            Path outputFile = Path.of(args.length == 2 ? args[1] : DEFAULT_OUTPUT_FILE);
            if (inputFile.toAbsolutePath().normalize().equals(
                    outputFile.toAbsolutePath().normalize())) {
                System.err.println("Input and output files must be different.");
                return;
            }

            List<String> lines;
            try {
                lines = Files.readAllLines(inputFile);
            } catch (IOException exception) {
                if (!Files.exists(inputFile)) {
                    System.err.println("Input file not found: " + inputFile);
                } else {
                    System.err.println("Could not read input file: " + exception.getMessage());
                }
                return;
            }

            List<String> report = new ArrayList<>();
            report.add("Student Grade Report");
            report.add("=====================");
            report.add(String.format(Locale.ROOT, "%-24s %10s %8s", "Name", "Percentage", "Grade"));
            report.add("-----------------------------------------------");

            int validCount = 0;
            for (int i = 0; i < lines.size(); i++) {
                String line = lines.get(i).trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] fields = line.split(",", -1);
                if (fields.length != 2 || fields[0].trim().isEmpty()) {
                    System.err.println("Skipping line " + (i + 1)
                            + ": expected a student name and marks separated by a comma.");
                    continue;
                }

                String name = fields[0].trim();
                double marks;
                try {
                    marks = Double.parseDouble(fields[1].trim());
                } catch (NumberFormatException exception) {
                    System.err.println("Skipping line " + (i + 1)
                            + ": marks must be a number.");
                    continue;
                }

                if (!Double.isFinite(marks) || marks < 0 || marks > 100) {
                    System.err.println("Skipping line " + (i + 1)
                            + ": marks must be between 0 and 100.");
                    continue;
                }

                report.add(String.format(Locale.ROOT, "%-24s %9.2f%% %8s",
                        name, marks, gradeFor(marks)));
                validCount++;
            }

            if (validCount == 0) {
                report.add("No valid student records were found.");
            }

            try {
                Files.write(outputFile, report);
            } catch (IOException exception) {
                System.err.println("Could not write output file: " + exception.getMessage());
                return;
            }

            System.out.println("Processed " + validCount + " student record(s).");
            System.out.println("Report written to " + outputFile + ".");
        } catch (InvalidPathException exception) {
            System.err.println("Invalid file path: " + exception.getInput());
        }
    }

    private static String gradeFor(double percentage) {
        if (percentage >= 90) {
            return "A";
        }
        if (percentage >= 80) {
            return "B";
        }
        if (percentage >= 70) {
            return "C";
        }
        if (percentage >= 60) {
            return "D";
        }
        return "F";
    }
}
