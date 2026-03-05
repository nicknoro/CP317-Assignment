/**
 * FileProcessor.java
 *
 * Interface defining the contract for reading and processing an input file.
 *
 * OOP Features:
 *   - Abstraction  : defines behaviour without providing implementation
 *   - Polymorphism : NameFileReader and CourseFileReader are both treated
 *                    as FileProcessor objects at runtime
 *
 * CP317E Winter 2026
 */
public interface FileProcessor {

    /**
     * Reads the file at the given path and processes its contents.
     *
     * @param filePath path to the input file
     * @throws Exception on any unrecoverable I/O or critical format error
     */
    void process(String filePath) throws Exception;
}
