package gradetracker;

/**
 * DESIGN PATTERN A: STRATEGY
 * A family of interchangeable algorithms for turning a percentage into a letter grade.
 * GradeBook only depends on this interface, so a new scale can be added
 * without changing GradeBook (open/closed principle, low coupling).
 */
public interface GradingScale {

    String toLetter(double percent);

    String getName();
}
