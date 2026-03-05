/**
 * NameFileReader.java
 *
 * Reads NameFile.txt and populates the shared student map.
 *
 * Expected CSV format per line:
 *   studentID, studentName
 *
 * OOP Feature:
 *   - Polymorphism: implements FileProcessor
 *
 * Offensive Programming — skips bad lines (with warning) for:
 *   - Wrong number of fields
 *   - Blank or non-numeric student ID
 *   - Blank student name
 *   - Duplicate student ID
 * Aborts only if the file produces zero valid records.
 *
 * CP317E Winter 2026
 */
import java.io.*;
import java.util.Map;

public class NameFileReader implements FileProcessor {

    private final Map<String, Student> studentMap;

    /**
     * OFFENSIVE: studentMap must not be null.
     */
    public NameFileReader(Map<String, Student> studentMap) {
        if (studentMap == null) {
            throw new IllegalArgumentException(
                "[OFFENSIVE] NameFileReader: studentMap must not be null.");
        }
        this.studentMap = studentMap;
    }

    @Override
    public void process(String filePath) throws Exception {

        // OFFENSIVE: path must not be null or blank
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "[OFFENSIVE] NameFileReader: filePath is null or blank.");
        }

        File file = new File(filePath.trim());

        // OFFENSIVE: file must exist, be a regular file, and be readable
        if (!file.exists()) {
            throw new FileNotFoundException(
                "[OFFENSIVE] NameFileReader: file not found: " + filePath);
        }
        if (!file.isFile()) {
            throw new IllegalArgumentException(
                "[OFFENSIVE] NameFileReader: path is not a regular file: " + filePath);
        }
        if (!file.canRead()) {
            throw new IOException(
                "[OFFENSIVE] NameFileReader: file is not readable: " + filePath);
        }

        int validCount   = 0;
        int skippedCount = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNum = 0;

            while ((line = br.readLine()) != null) {
                lineNum++;
                line = line.trim();
                if (line.isEmpty()) continue;  // silently skip blank lines

                String[] parts = line.split(",", -1);

                // OFFENSIVE: must have exactly 2 fields
                if (parts.length != 2) {
                    System.err.println("[OFFENSIVE WARNING] NameFile line " + lineNum
                        + ": expected 2 fields, got " + parts.length
                        + ". Skipping: [" + line + "]");
                    skippedCount++;
                    continue;
                }

                String id   = parts[0].trim();
                String name = parts[1].trim();

                // OFFENSIVE: blank ID
                if (id.isEmpty()) {
                    System.err.println("[OFFENSIVE WARNING] NameFile line " + lineNum
                        + ": studentID is blank. Skipping.");
                    skippedCount++;
                    continue;
                }
                // OFFENSIVE: non-numeric ID
                if (!id.matches("\\d+")) {
                    System.err.println("[OFFENSIVE WARNING] NameFile line " + lineNum
                        + ": studentID is not numeric: '" + id + "'. Skipping.");
                    skippedCount++;
                    continue;
                }
                // OFFENSIVE: blank name
                if (name.isEmpty()) {
                    System.err.println("[OFFENSIVE WARNING] NameFile line " + lineNum
                        + ": studentName is blank for ID " + id + ". Skipping.");
                    skippedCount++;
                    continue;
                }
                // OFFENSIVE: duplicate student ID
                if (studentMap.containsKey(id)) {
                    System.err.println("[OFFENSIVE WARNING] NameFile line " + lineNum
                        + ": duplicate studentID " + id
                        + ". Keeping first entry. Skipping.");
                    skippedCount++;
                    continue;
                }

                studentMap.put(id, new Student(id, name));
                validCount++;
            }
        }

        System.out.println("[INFO] NameFile: " + validCount
            + " valid record(s) loaded, " + skippedCount + " skipped.");

        // OFFENSIVE: at least one valid student must have been loaded
        if (validCount == 0) {
            throw new Exception(
                "[OFFENSIVE] NameFileReader: no valid records found in: " + filePath);
        }
    }
}
