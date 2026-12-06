package gradetracker;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

class CourseTest {

    @Test
    void validCourseStoresValues() {
        Course c = new Course(" CSC 131 ", 3);
        assertEquals("CSC 131", c.getName());
        assertEquals(3, c.getCreditHours());
        assertFalse(c.hasGrades());
        assertEquals(0, c.getCurrentPercent());
    }

    @Test
    void rejectsBadNameOrCredits() {
        assertThrows(IllegalArgumentException.class, () -> new Course(null, 3));
        assertThrows(IllegalArgumentException.class, () -> new Course("", 3));
        assertThrows(IllegalArgumentException.class, () -> new Course("CSC 131", 0));
        assertThrows(IllegalArgumentException.class, () -> new Course("CSC 131", 7));
    }

    @Test
    void calculatesWeightedGrade() {
        Course c = new Course("CSC 131", 3);
        c.addAssignment(new Assignment("Midterm", 40, 80));
        c.addAssignment(new Assignment("Project", 60, 90));
        assertTrue(c.hasGrades());
        assertEquals(100, c.getTotalWeight(), 0.001);
        assertEquals(86, c.getCurrentPercent(), 0.001); // 32 + 54
    }

    @Test
    void gradeOnlyCountsWorkGradedSoFar() {
        Course c = new Course("CSC 131", 3);
        c.addAssignment(new Assignment("Quiz", 20, 75));
        assertEquals(75, c.getCurrentPercent(), 0.001);
    }

    @Test
    void rejectsWeightOver100Percent() {
        Course c = new Course("CSC 131", 3);
        c.addAssignment(new Assignment("Final", 70, 90));
        assertThrows(IllegalArgumentException.class, () -> c.addAssignment(new Assignment("Project", 40, 90)));
        assertEquals(1, c.getAssignments().size());
    }

    @Test
    void sortsAssignmentsLowestScoreFirst() {
        Course c = new Course("CSC 131", 3);
        c.addAssignment(new Assignment("A", 10, 95));
        c.addAssignment(new Assignment("B", 10, 60));
        c.addAssignment(new Assignment("C", 10, 80));
        List<Assignment> sorted = c.getAssignmentsSortedByScore();
        assertEquals("B", sorted.get(0).getName());
        assertEquals("C", sorted.get(1).getName());
        assertEquals("A", sorted.get(2).getName());
    }
}
