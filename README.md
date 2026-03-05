# CP317E Grade Report Generator
**Winter 2026 — Wilfrid Laurier University**

Reads two CSV input files (`NameFile.txt` and `CourseFile.txt`), merges student and course data, sorts records by Student ID, and writes a formatted grade report to an output file.

---

## Project Structure

```
CP317E-GradeReport/
├── src/
│   ├── Person.java             # Abstract base class       (Abstraction + Encapsulation)
│   ├── Student.java            # Extends Person            (Inheritance)
│   ├── CourseRecord.java       # Grade data + formula      (Encapsulation)
│   ├── FileProcessor.java      # Interface                 (Abstraction + Polymorphism)
│   ├── NameFileReader.java     # Implements FileProcessor  (Polymorphism)
│   ├── CourseFileReader.java   # Implements FileProcessor  (Polymorphism)
│   └── GradeReportApp.java     # Main entry point
├── NameFile.txt                # Input: student IDs and names
├── CourseFile.txt              # Input: course grades
├── .gitignore
└── README.md
```

---

## OOP Features

| Feature | Where Applied |
|---|---|
| **Abstraction** | `Person` (abstract class), `FileProcessor` (interface) |
| **Encapsulation** | All fields `private` with public getters in every class |
| **Inheritance** | `Student extends Person`, overrides `getSummary()` |
| **Polymorphism** | `NameFileReader` and `CourseFileReader` implement `FileProcessor`; called through the interface type |

---

## Grade Formula

```
Final Grade = Test1 × 20% + Test2 × 20% + Test3 × 20% + Final Exam × 40%
```

Result rounded to **1 decimal place**.

---

## How to Compile and Run

```bash
# 1. Navigate to the src directory
cd src

# 2. Compile all Java files
javac *.java

# 3. Run the program
java GradeReportApp ../NameFile.txt ../CourseFile.txt ../GradeReport.txt
```

The output file `GradeReport.txt` will be created in the project root.

---

## Input File Formats

**NameFile.txt** — comma-separated: `studentID, studentName`
```
237711821, Saara Beattie
113820457, Emre Lowry
...
```

**CourseFile.txt** — comma-separated: `studentID, courseCode, test1, test2, test3, finalExam`
```
306851690, CP460, 74, 98, 76, 52
413787382, CP164, 66, 82, 81, 75
...
```

---

## Output File Format

```
Student ID      Student Name              Course Code  Final Grade
-----------------------------------------------------------------
113820457       Emre Lowry                ST494        68.6
113820457       Emre Lowry                ST259        62.4
119616823       Mehreen Franks            ST494        72.2
...
```

Records are sorted ascending by Student ID.

---

## Offensive Programming

The program **never crashes on bad input data**. Each reader catches and logs malformed lines individually and continues processing the rest of the file.

| Error Detected | Behaviour |
|---|---|
| Wrong number of comma-separated fields | Skip line, print `[OFFENSIVE WARNING]` |
| Blank or non-numeric student ID | Skip line, print `[OFFENSIVE WARNING]` |
| Blank student name or course code | Skip line, print `[OFFENSIVE WARNING]` |
| Student ID in CourseFile not in NameFile | Skip line, print `[OFFENSIVE WARNING]` |
| Non-numeric grade value | Skip line, print `[OFFENSIVE WARNING]` |
| Grade outside range `[0, 100]` | Skip line, print `[OFFENSIVE WARNING]` |
| Duplicate student ID in NameFile | Keep first, skip duplicate, print `[OFFENSIVE WARNING]` |
| Duplicate course code for same student | Keep first, skip duplicate, print `[OFFENSIVE WARNING]` |
| NameFile produces zero valid records | Abort with `[ERROR]` message |
| File not found / not readable | Abort with `[ERROR]` message |
| Wrong number of command-line arguments | Abort with usage instructions |
