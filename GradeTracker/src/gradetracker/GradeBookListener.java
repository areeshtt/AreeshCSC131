package gradetracker;

/**
 * DESIGN PATTERN B: OBSERVER
 * Anything that wants to react when the grade book changes implements this.
 * GradeBook (the "subject") just calls onChange(...) on every listener; it never
 * needs to know WHO is listening. Two observers in this app:
 *   - FileStorage: auto-saves to disk (US-05)
 *   - ConsoleUI:   prints a confirmation message (interaction design: feedback)
 */
public interface GradeBookListener {

    void onChange(String message);
}
