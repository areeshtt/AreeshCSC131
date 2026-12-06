package gradetracker;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class AssignmentTest {

    @Test
    void validAssignmentStoresValues() {
        Assignment a = new Assignment("  Midterm ", 40, 90);
        assertEquals("Midterm", a.getName());
        assertEquals(40, a.getWeight());
        assertEquals(90, a.getScore());
        assertEquals(36, a.getWeightedPoints(), 0.001);
    }

    @Test
    void rejectsNullOrBlankName() {
        assertThrows(IllegalArgumentException.class, () -> new Assignment(null, 10, 50));
        assertThrows(IllegalArgumentException.class, () -> new Assignment("   ", 10, 50));
    }

    @Test
    void rejectsBadWeight() {
        assertThrows(IllegalArgumentException.class, () -> new Assignment("HW", 0, 50));
        assertThrows(IllegalArgumentException.class, () -> new Assignment("HW", 101, 50));
    }

    @Test
    void rejectsBadScore() {
        assertThrows(IllegalArgumentException.class, () -> new Assignment("HW", 10, -1));
        assertThrows(IllegalArgumentException.class, () -> new Assignment("HW", 10, 101));
    }
}
