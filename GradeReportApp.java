/**
 * GradeReportApp.java
 *
 * Main entry point for the CP317E Grade Report Generator.
 *
 * Reads NameFile.txt and CourseFile.txt, merges the data,
 * sorts all records by Student ID (ascending), and writes
 * a formatted grade report to the specified output file.
 *
 * ─────────────────────────────────────────────────────────────────
 * OOP Features Demonstrated
 * ─────────────────────────────────────────────────────────────────
 *  1. Abstraction   — Person (abstract class) + FileProcessor (interface)
 *  2. Encapsulation — all fields private; exposed only through getters
 *  3. Inheritance   — Student extends Person, overrides getSummary()
 *  4. Polymorphism  — NameFileReader and CourseFileReader are both
 *                     declared as FileProcessor and called through
 *                     that interface type
 * ─────────────────────────────────────────────────────────────────
 *
 * Usage:
 *   java GradeReportApp <NameFile.txt> <CourseFile.txt> <OutputFile.txt>
 *
 * CP317E Winter 2026
 */
import java.io.*;
import java.util.*;

public class GradeReportApp {

    public static void main(String[] args) {

        // ── OFFENSIVE: require exactly 3 arguments ────────────────────────────
        if (args.length != 3) {
            System.err.println("[OFFENSIVE] Usage: java GradeReportApp "
                + "<NameFile.txt> <CourseFile.txt> <OutputFile.txt>");
            System.err.println("[OFFENSIVE] Received " + args.length + " argument(s).");
            System.exit(1);
        }

        String nameFilePath   = args[0];
        String courseFilePath = args[1];
        String outputFilePath = args[2];

        // ── OFFENSIVE: no argument may be blank ───────────────────────────────
        if (nameFilePath.trim().isEmpty()) {
            System.err.println("[OFFENSIVE] NameFile path argument is blank.");
            System.exit(1);
        }
        if (courseFilePath.trim().isEmpty()) {
            System.err.println("[OFFENSIVE] CourseFile path argument is blank.");
            System.exit(1);
        }
        if (outputFilePath.trim().isEmpty()) {
            System.err.println("[OFFENSIVE] OutputFile path argument is blank.");
            System.exit(1);
        }

        // ── OFFENSIVE: output file must differ from both input files ──────────
        if (nameFilePath.trim().equals(outputFilePath.trim())
                || courseFilePath.trim().equals(outputFilePath.trim())) {
            System.err.println(
                "[OFFENSIVE] Output file path must not be the same as an input file path.");
            System.exit(1);
        }

        // ── Shared data structure ─────────────────────────────────────────────
        Map<String, Student> studentMap = new LinkedHashMap<>();

        // ── Step 1: Read NameFile — Polymorphism (called as FileProcessor) ────
        FileProcessor nameReader = new NameFileReader(studentMap);
        try {
            nameReader.process(nameFilePath);
        } catch (Exception e) {
            System.err.println("[ERROR] Cannot process NameFile: " + e.getMessage());
            System.exit(1);
        }

        // ── Step 2: Read CourseFile — Polymorphism (called as FileProcessor) ──
        FileProcessor courseReader = new CourseFileReader(studentMap);
        try {
            courseReader.process(courseFilePath);
        } catch (Exception e) {
            // OFFENSIVE: log the error but still write whatever data was loaded
            System.err.println("[ERROR] Cannot process CourseFile: " + e.getMessage());
            System.err.println("[INFO]  Output will be written using available data.");
        }

        // ── Step 3: Sort by Student ID ascending ─────────────────────────────
        List<Student> sortedStudents = new ArrayList<>(studentMap.values());
        sortedStudents.sort(Comparator.comparing(Student::getStudentID));

        // ── Step 4: Write output file ─────────────────────────────────────────
        try {
            writeOutput(sortedStudents, outputFilePath);
            System.out.println("[INFO] Grade report successfully written to: "
                + outputFilePath);
        } catch (IOException e) {
            System.err.println("[ERROR] Failed to write output file: " + e.getMessage());
            System.exit(1);
        }
    }

    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Writes the sorted grade report to disk.
     *
     * OFFENSIVE: validates list and path before writing.
     * OFFENSIVE: verifies the output directory exists.
     */
    private static void writeOutput(List<Student> students, String outputFilePath)
            throws IOException {

        if (students == null) {
            throw new IllegalArgumentException(
                "[OFFENSIVE] writeOutput: student list is null.");
        }
        if (outputFilePath == null || outputFilePath.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "[OFFENSIVE] writeOutput: outputFilePath is null or blank.");
        }

        File outFile  = new File(outputFilePath.trim());
        File parentDir = outFile.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            throw new IOException(
                "[OFFENSIVE] writeOutput: output directory does not exist: "
                + parentDir.getAbsolutePath());
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(outFile))) {

            // Header row
            bw.write(String.format("%-15s %-25s %-12s %s",
                "Student ID", "Student Name", "Course Code", "Final Grade"));
            bw.newLine();
            bw.write("-".repeat(65));
            bw.newLine();

            // One row per student per course — getSummary() uses Inheritance
            for (Student s : students) {
                bw.write(s.getSummary());
            }
        }
    }
}
