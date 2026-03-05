/**
 * CourseRecord.java
 *
 * Stores a student's grades for one course and computes the final weighted grade.
 *
 * Grade Formula:
 *   Test1 x 20%  +  Test2 x 20%  +  Test3 x 20%  +  FinalExam x 40%  =  100%
 *
 * OOP Feature:
 *   - Encapsulation: all fields are private; only the computed result is exposed
 *
 * CP317E Winter 2026
 */
public class CourseRecord {

    private final String studentID;
    private final String courseCode;
    private final double test1;
    private final double test2;
    private final double test3;
    private final double finalExam;

    /**
     * Constructor for CourseRecord.
     *
     * OFFENSIVE: validates identifiers are non-blank and numeric.
     * OFFENSIVE: validates every grade is a finite number within [0, 100].
     */
    public CourseRecord(String studentID, String courseCode,
                        double test1, double test2, double test3, double finalExam) {

        if (studentID == null || studentID.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "[OFFENSIVE] CourseRecord: studentID is null or blank.");
        }
        if (!studentID.trim().matches("\\d+")) {
            throw new IllegalArgumentException(
                "[OFFENSIVE] CourseRecord: studentID must be numeric. Got: '"
                + studentID.trim() + "'");
        }
        if (courseCode == null || courseCode.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "[OFFENSIVE] CourseRecord: courseCode is null or blank.");
        }

        assertValidGrade("test1",     test1);
        assertValidGrade("test2",     test2);
        assertValidGrade("test3",     test3);
        assertValidGrade("finalExam", finalExam);

        this.studentID  = studentID.trim();
        this.courseCode = courseCode.trim();
        this.test1      = test1;
        this.test2      = test2;
        this.test3      = test3;
        this.finalExam  = finalExam;
    }

    /**
     * OFFENSIVE helper: throws if grade is NaN, Infinite, or outside [0, 100].
     */
    private static void assertValidGrade(String fieldName, double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException(
                "[OFFENSIVE] CourseRecord: '" + fieldName + "' is NaN or Infinite.");
        }
        if (value < 0.0 || value > 100.0) {
            throw new IllegalArgumentException(
                "[OFFENSIVE] CourseRecord: '" + fieldName
                + "' is out of range [0, 100]. Got: " + value);
        }
    }

    public String getStudentID()  { return studentID;  }
    public String getCourseCode() { return courseCode; }

    /**
     * Computes and returns the weighted final grade, rounded to 1 decimal place.
     * Formula: (T1 + T2 + T3) x 20% each  +  FinalExam x 40%
     */
    public double getFinalGrade() {
        double raw = test1 * 0.20 + test2 * 0.20 + test3 * 0.20 + finalExam * 0.40;
        return Math.round(raw * 10.0) / 10.0;
    }
}
