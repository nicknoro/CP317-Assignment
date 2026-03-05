/**
 * Student.java
 *
 * Represents a student who may be enrolled in multiple courses.
 *
 * OOP Features:
 *   - Inheritance  : extends Person, inherits studentID and studentName
 *   - Encapsulation: course list is private and unmodifiable from outside
 *
 * CP317E Winter 2026
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student extends Person {

    private final List<CourseRecord> courses;

    /**
     * Constructor for Student.
     * Delegates ID and name validation to the Person superclass.
     */
    public Student(String studentID, String studentName) {
        super(studentID, studentName);
        this.courses = new ArrayList<>();
    }

    /**
     * Adds a CourseRecord to this student's course list.
     *
     * OFFENSIVE: rejects null records.
     * OFFENSIVE: rejects duplicate course codes for the same student.
     */
    public void addCourse(CourseRecord course) {
        if (course == null) {
            throw new IllegalArgumentException(
                "[OFFENSIVE] Student.addCourse: CourseRecord cannot be null "
                + "for student " + getStudentID());
        }
        for (CourseRecord existing : courses) {
            if (existing.getCourseCode().equalsIgnoreCase(course.getCourseCode())) {
                System.err.println("[OFFENSIVE WARNING] Student " + getStudentID()
                    + " already has course " + course.getCourseCode()
                    + ". Duplicate skipped.");
                return;
            }
        }
        courses.add(course);
    }

    /**
     * Returns an unmodifiable view of the course list.
     * Callers cannot alter the list directly.
     */
    public List<CourseRecord> getCourses() {
        return Collections.unmodifiableList(courses);
    }

    /**
     * Inheritance: overrides abstract getSummary() from Person.
     * Returns one formatted output line per enrolled course.
     * If no courses exist, returns a single N/A line.
     */
    @Override
    public String getSummary() {
        if (courses.isEmpty()) {
            return String.format("%-15s %-25s %-12s %s%n",
                getStudentID(), getStudentName(), "N/A", "N/A");
        }
        StringBuilder sb = new StringBuilder();
        for (CourseRecord cr : courses) {
            sb.append(String.format("%-15s %-25s %-12s %.1f%n",
                getStudentID(), getStudentName(),
                cr.getCourseCode(), cr.getFinalGrade()));
        }
        return sb.toString();
    }
}
