package gradetracker;

/** Strategy #1: A/B/C/D/F using the 90/80/70/60 cutoffs. */
public class StandardScale implements GradingScale {

    @Override
    public String toLetter(double percent) {
        if (percent >= 90) {
            return "A";
        }
        if (percent >= 80) {
            return "B";
        }
        if (percent >= 70) {
            return "C";
        }
        if (percent >= 60) {
            return "D";
        }
        return "F";
    }

    @Override
    public String getName() {
        return "Standard (A-F)";
    }
}
