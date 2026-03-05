/**
 * Person.java
 *
 * Abstract base class representing a person in the system.
 *
 * OOP Features:
 *   - Abstraction  : abstract class with abstract method getSummary()
 *   - Encapsulation: private fields accessible only through public getters
 *
 * CP317E Winter 2026
 */
public abstract class Person {

    private final String studentID;
    private final String studentName;

    /**
     * Constructor for Person.
     * OFFENSIVE: validates that studentID is non-blank and numeric,
     *            and that studentName is non-blank.
     */
    public Person(String studentID, String studentName) {
        if (studentID == null || studentID.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "[OFFENSIVE] Person: studentID must not be null or blank.");
        }
        if (!studentID.trim().matches("\\d+")) {
            throw new IllegalArgumentException(
                "[OFFENSIVE] Person: studentID must be numeric only. Got: '"
                + studentID.trim() + "'");
        }
        if (studentName == null || studentName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "[OFFENSIVE] Person: studentName must not be null or blank.");
        }

        this.studentID   = studentID.trim();
        this.studentName = studentName.trim();
    }

    public String getStudentID()   { return studentID; }
    public String getStudentName() { return studentName; }

    /**
     * Abstraction: subclasses must provide their own formatted summary string.
     */
    public abstract String getSummary();

    @Override
    public String toString() {
        return studentID + " | " + studentName;
    }
}
