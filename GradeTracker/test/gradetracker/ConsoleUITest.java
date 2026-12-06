package gradetracker;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Drives the menu with typed-in input and checks what gets printed. */
class ConsoleUITest {

    private GradeBook book;

    @BeforeEach
    void setUp() {
        book = new GradeBook();
    }

    /** Runs the UI with the given lines of input and returns everything it printed. */
    private String runWith(String... lines) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(bytes);
        ConsoleUI ui = new ConsoleUI(book, new Scanner(String.join("\n", lines) + "\n"), out);
        book.addListener(ui);
        ui.run();
        return bytes.toString();
    }

    @Test
    void addCourseAndLogAssignment() {
        String out = runWith("1", "CSC 131", "3", "2", "CSC 131", "Midterm", "40", "90", "0");
        assertTrue(out.contains(">> Course added: CSC 131"));
        assertTrue(out.contains("Current grade: 90.00% (A)"));
        assertTrue(out.contains("Goodbye"));
    }

    @Test
    void viewGradeWithAndWithoutGrades() {
        book.addCourse("CSC 131", 3);
        String out = runWith("3", "CSC 131", "0");
        assertTrue(out.contains("No grades recorded yet."));

        book.addAssignment("CSC 131", "Quiz", 10, 75);
        out = runWith("3", "csc 131", "0");
        assertTrue(out.contains("CSC 131: 75.00% (C)"));
    }

    @Test
    void listCoursesEmptyAndFilled() {
        String out = runWith("4", "0");
        assertTrue(out.contains("No courses added yet."));

        book.addCourse("CSC 131", 3);
        book.addCourse("MATH 30", 4);
        book.addAssignment("MATH 30", "HW", 10, 100);
        out = runWith("4", "0");
        assertTrue(out.contains("- CSC 131 | 3 units | no grades yet"));
        assertTrue(out.contains("- MATH 30 | 4 units | 100.00% (A)"));
    }

    @Test
    void deleteCourseConfirmAndCancel() {
        book.addCourse("CSC 131", 3);
        String out = runWith("5", "CSC 131", "n", "0");
        assertTrue(out.contains("No changes made."));
        assertEquals(1, book.getCourses().size());

        out = runWith("5", "CSC 131", "Y", "0");
        assertTrue(out.contains(">> Course deleted: CSC 131"));
        assertTrue(book.getCourses().isEmpty());
    }

    @Test
    void viewSortedAssignments() {
        book.addCourse("CSC 131", 3);
        book.addAssignment("CSC 131", "Final", 30, 95);
        book.addAssignment("CSC 131", "Quiz", 10, 60);
        String out = runWith("6", "CSC 131", "0");
        assertTrue(out.indexOf("Quiz") < out.indexOf("Final"));
    }

    @Test
    void changeGradingScaleBothWays() {
        String out = runWith("7", "2", "7", "1", "0");
        assertTrue(out.contains("Grading scale is now Plus/Minus"));
        assertTrue(out.contains("Grading scale is now Standard"));
        assertTrue(book.getGradingScale() instanceof StandardScale);
    }

    @Test
    void badInputShowsFriendlyErrors() {
        String out = runWith("9", "1", "CSC 131", "abc", "3", "Nope", "0");
        assertTrue(out.contains("Please pick a number from the menu."));
        assertTrue(out.contains("Error: please enter a number."));
        assertTrue(out.contains("Error: No course named 'Nope'."));
    }

    @Test
    void runningOutOfInputExitsCleanly() {
        String out = runWith("4"); // no "0" at the end
        assertTrue(out.contains("Goodbye"));
    }
}
