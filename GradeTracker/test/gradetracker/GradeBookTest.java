package gradetracker;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GradeBookTest {

    private GradeBook book;
    private List<String> messages; // what a fake Observer received

    @BeforeEach
    void setUp() {
        book = new GradeBook();
        messages = new ArrayList<>();
        book.addListener(messages::add); // lambda works as a GradeBookListener
    }

    @Test
    void addCourseNotifiesObservers() {
        book.addCourse("CSC 131", 3);
        assertEquals(1, book.getCourses().size());
        assertEquals("Course added: CSC 131", messages.get(0));
    }

    @Test
    void rejectsDuplicateCourseIgnoringCase() {
        book.addCourse("CSC 131", 3);
        assertThrows(IllegalArgumentException.class, () -> book.addCourse("csc 131", 3));
        assertEquals(1, book.getCourses().size());
    }

    @Test
    void getCourseIsCaseInsensitiveAndFailsWhenMissing() {
        book.addCourse("CSC 131", 3);
        assertEquals("CSC 131", book.getCourse(" csc 131 ").getName());
        assertThrows(IllegalArgumentException.class, () -> book.getCourse("MATH 30"));
    }

    @Test
    void addAssignmentReportsNewGrade() {
        book.addCourse("CSC 131", 3);
        book.addAssignment("CSC 131", "Midterm", 50, 88);
        assertEquals(88, book.getCourse("CSC 131").getCurrentPercent(), 0.001);
        assertTrue(messages.get(1).contains("88.00%"));
        assertTrue(messages.get(1).contains("(B)"));
    }

    @Test
    void deleteCourseRemovesIt() {
        book.addCourse("CSC 131", 3);
        book.deleteCourse("csc 131");
        assertTrue(book.getCourses().isEmpty());
        assertEquals("Course deleted: CSC 131", messages.get(1));
    }

    @Test
    void strategyCanBeSwappedAtRuntime() {
        book.addCourse("CSC 131", 3);
        book.addAssignment("CSC 131", "Midterm", 50, 91);
        Course c = book.getCourse("CSC 131");
        assertTrue(book.getGradingScale() instanceof StandardScale);
        assertEquals("A", book.getLetterGrade(c));
        book.setGradingScale(new PlusMinusScale());
        assertEquals("A-", book.getLetterGrade(c));
    }
}
