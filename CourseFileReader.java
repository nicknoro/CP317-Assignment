/**
 * CourseFileReader.java
 *
 * Reads CourseFile.txt and attaches course records to existing students.
 *
 * Expected CSV format per line:
 *   studentID, courseCode, test1, test2, test3, finalExam
 *
 * OOP Feature:
 *   - Polymorphism: implements FileProcessor
 *
 * Offensive Programming — skips bad lines (with warning) for:
 *   - Wrong number of fields
 *   - Blank or non-numeric student ID
 *   - Blank course code
 *   - Student ID not present in NameFile
 *   - Non-numeric grade values
 *   - Grades outside the valid range [0, 100]
 *   - Duplicate course code for the same student
 * Never crashes the program on bad data.
 *
 * CP317E Winter 2026
 */
import java.io.*;
import java.util.Map;

public class CourseFileReader implements FileProcessor {

    private final Map<String, Student> studentMap;

    /**
     * OFFENSIVE: studentMap must not be null.
     */
    public CourseFileReader(Map<String, Student> studentMap) {
        if (studentMap == null) {
            throw new IllegalArgumentException(
                "[OFFENSIVE] CourseFileReader: studentMap must not be null.");
        }
        this.studentMap = studentMap;
    }

    @Override
    public void process(String filePath) throws Exception {

        // OFFENSIVE: path must not be null or blank
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "[OFFENSIVE] CourseFileReader: filePath is null or blank.");
        }

        File file = new File(filePath.trim());

        // OFFENSIVE: file must exist, be a regular file, and be readable
        if (!file.exists()) {
            throw new FileNotFoundException(
                "[OFFENSIVE] CourseFileReader: file not found: " + filePath);
        }
        if (!file.isFile()) {
            throw new IllegalArgumentException(
                "[OFFENSIVE] CourseFileReader: path is not a regular file: " + filePath);
        }
        if (!file.canRead()) {
            throw new IOException(
                "[OFFENSIVE] CourseFileReader: file is not readable: " + filePath);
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

                // OFFENSIVE: must have exactly 6 fields
                if (parts.length != 6) {
                    System.err.println("[OFFENSIVE WARNING] CourseFile line " + lineNum
                        + ": expected 6 fields, got " + parts.length
                        + ". Skipping: [" + line + "]");
                    skippedCount++;
                    continue;
                }

                String id         = parts[0].trim();
                String courseCode = parts[1].trim();
                String rawT1      = parts[2].trim();
                String rawT2      = parts[3].trim();
                String rawT3      = parts[4].trim();
                String rawFE      = parts[5].trim();

                // OFFENSIVE: blank ID
                if (id.isEmpty()) {
                    System.err.println("[OFFENSIVE WARNING] CourseFile line " + lineNum
                        + ": studentID is blank. Skipping.");
                    skippedCount++;
                    continue;
                }
                // OFFENSIVE: non-numeric ID
                if (!id.matches("\\d+")) {
                    System.err.println("[OFFENSIVE WARNING] CourseFile line " + lineNum
                        + ": studentID is not numeric: '" + id + "'. Skipping.");
                    skippedCount++;
                    continue;
                }
                // OFFENSIVE: blank course code
                if (courseCode.isEmpty()) {
                    System.err.println("[OFFENSIVE WARNING] CourseFile line " + lineNum
                        + ": courseCode is blank for student " + id + ". Skipping.");
                    skippedCount++;
                    continue;
                }
                // OFFENSIVE: student must exist in NameFile
                if (!studentMap.containsKey(id)) {
                    System.err.println("[OFFENSIVE WARNING] CourseFile line " + lineNum
                        + ": studentID " + id
                        + " not found in NameFile. Skipping.");
                    skippedCount++;
                    continue;
                }

                // OFFENSIVE: parse grades — catch non-numeric values
                double t1, t2, t3, fe;
                try {
                    t1 = Double.parseDouble(rawT1);
                    t2 = Double.parseDouble(rawT2);
                    t3 = Double.parseDouble(rawT3);
                    fe = Double.parseDouble(rawFE);
                } catch (NumberFormatException e) {
                    System.err.println("[OFFENSIVE WARNING] CourseFile line " + lineNum
                        + ": non-numeric grade for student " + id
                        + ", course " + courseCode
                        + ". Values: [" + rawT1 + ", " + rawT2 + ", "
                        + rawT3 + ", " + rawFE + "]. Skipping.");
                    skippedCount++;
                    continue;
                }

                // OFFENSIVE: grades must be within [0, 100]
                if (!isValidGrade(t1) || !isValidGrade(t2)
                        || !isValidGrade(t3) || !isValidGrade(fe)) {
                    System.err.println("[OFFENSIVE WARNING] CourseFile line " + lineNum
                        + ": grade out of range [0, 100] for student " + id
                        + ", course " + courseCode
                        + ". Values: [" + t1 + ", " + t2 + ", " + t3 + ", " + fe
                        + "]. Skipping.");
                    skippedCount++;
                    continue;
                }

                // Create record — CourseRecord also validates internally (belt-and-suspenders)
                try {
                    CourseRecord cr = new CourseRecord(id, courseCode, t1, t2, t3, fe);
                    studentMap.get(id).addCourse(cr);
                    validCount++;
                } catch (IllegalArgumentException e) {
                    System.err.println("[OFFENSIVE WARNING] CourseFile line " + lineNum
                        + ": could not create record: " + e.getMessage() + ". Skipping.");
                    skippedCount++;
                }
            }
        }

        System.out.println("[INFO] CourseFile: " + validCount
            + " valid record(s) loaded, " + skippedCount + " skipped.");
    }

    /**
     * Returns true only if the grade is a finite number within [0, 100].
     */
    private static boolean isValidGrade(double value) {
        return !Double.isNaN(value) && !Double.isInfinite(value)
               && value >= 0.0 && value <= 100.0;
    }
}
