package gradetracker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * A course and its assignments (US-01, US-03, US-10).
 * MODEL layer: all of its methods are about ONE course -> high cohesion.
 */
public class Course {

    private final String name;
    private final int creditHours;
    private final List<Assignment> assignments = new ArrayList<>();

    public Course(String name, int creditHours) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Course name cannot be empty.");
        }
        if (creditHours < 1 || creditHours > 6) {
            throw new IllegalArgumentException("Credit hours must be between 1 and 6.");
        }
        this.name = name.trim();
        this.creditHours = creditHours;
    }

    public String getName() {
        return name;
    }

    public int getCreditHours() {
        return creditHours;
    }

    /** US-02 acceptance criteria: total weight of a course can never go over 100%. */
    public void addAssignment(Assignment assignment) {
        double remaining = 100 - getTotalWeight();
        if (assignment.getWeight() > remaining) {
            throw new IllegalArgumentException(
                    "That weight would put " + name + " over 100%. Remaining weight: " + remaining + "%");
        }
        assignments.add(assignment);
    }

    public double getTotalWeight() {
        double total = 0;
        for (Assignment a : assignments) {
            total += a.getWeight();
        }
        return total;
    }

    public boolean hasGrades() {
        return !assignments.isEmpty();
    }

    /** US-03: weighted percentage of the work graded so far (0 if nothing is graded yet). */
    public double getCurrentPercent() {
        if (!hasGrades()) {
            return 0;
        }
        double earned = 0;
        for (Assignment a : assignments) {
            earned += a.getWeightedPoints();
        }
        return earned / getTotalWeight() * 100;
    }

    public List<Assignment> getAssignments() {
        return Collections.unmodifiableList(assignments);
    }

    /** US-10: lowest score first, so the weakest areas show up at the top. */
    public List<Assignment> getAssignmentsSortedByScore() {
        List<Assignment> sorted = new ArrayList<>(assignments);
        sorted.sort(Comparator.comparingDouble(Assignment::getScore));
        return sorted;
    }
}
