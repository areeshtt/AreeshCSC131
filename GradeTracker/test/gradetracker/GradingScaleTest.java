package gradetracker;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/** Tests both Strategy implementations, including every cutoff. */
class GradingScaleTest {

    @Test
    void standardScale() {
        GradingScale s = new StandardScale();
        assertEquals("A", s.toLetter(90));
        assertEquals("B", s.toLetter(80));
        assertEquals("C", s.toLetter(70));
        assertEquals("D", s.toLetter(60));
        assertEquals("F", s.toLetter(59.9));
        assertEquals("Standard (A-F)", s.getName());
    }

    @Test
    void plusMinusScale() {
        GradingScale s = new PlusMinusScale();
        assertEquals("A", s.toLetter(93));
        assertEquals("A-", s.toLetter(90));
        assertEquals("B+", s.toLetter(87));
        assertEquals("B", s.toLetter(83));
        assertEquals("B-", s.toLetter(80));
        assertEquals("C+", s.toLetter(77));
        assertEquals("C", s.toLetter(73));
        assertEquals("C-", s.toLetter(70));
        assertEquals("D", s.toLetter(60));
        assertEquals("F", s.toLetter(10));
        assertTrue(s.getName().startsWith("Plus/Minus"));
    }
}
