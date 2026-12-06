package gradetracker;

/**
 * One graded item inside a course (US-02: Log an assignment grade).
 * MODEL layer: only holds data and validates it. Knows nothing about
 * the console, files, or other classes  -> high cohesion, low coupling.
 */
public class Assignment {

    private final String name;
    private final double weight; // percent of the course grade (0-100)
    private final double score;  // percent earned on this item (0-100)

    public Assignment(String name, double weight, double score) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Assignment name cannot be empty.");
        }
        if (weight <= 0 || weight > 100) {
            throw new IllegalArgumentException("Weight must be greater than 0 and at most 100.");
        }
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score must be between 0 and 100.");
        }
        this.name = name.trim();
        this.weight = weight;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public double getScore() {
        return score;
    }

    /** Points this assignment contributes, e.g. weight 40 and score 90 -> 36 points. */
    public double getWeightedPoints() {
        return weight * score / 100.0;
    }
}
