package gradetracker;

/** Strategy #2: plus/minus letter grades (A, A-, B+, ...). */
public class PlusMinusScale implements GradingScale {

    @Override
    public String toLetter(double percent) {
        if (percent >= 93) {
            return "A";
        }
        if (percent >= 90) {
            return "A-";
        }
        if (percent >= 87) {
            return "B+";
        }
        if (percent >= 83) {
            return "B";
        }
        if (percent >= 80) {
            return "B-";
        }
        if (percent >= 77) {
            return "C+";
        }
        if (percent >= 73) {
            return "C";
        }
        if (percent >= 70) {
            return "C-";
        }
        if (percent >= 60) {
            return "D";
        }
        return "F";
    }

    @Override
    public String getName() {
        return "Plus/Minus (A, A-, B+ ...)";
    }
}
