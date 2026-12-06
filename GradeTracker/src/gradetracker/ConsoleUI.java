package gradetracker;

import java.io.PrintStream;
import java.util.List;
import java.util.Scanner;

/**
 * PRESENTATION layer: the text menu.
 * Also an OBSERVER: prints a confirmation every time the grade book changes.
 * Scanner and PrintStream are passed in (not hard-coded to System.in/out)
 * so JUnit can drive the menu with fake input -> this is what makes 100% coverage possible.
 */
public class ConsoleUI implements GradeBookListener {

    private final GradeBook book;
    private final Scanner in;
    private final PrintStream out;

    public ConsoleUI(GradeBook book, Scanner in, PrintStream out) {
        this.book = book;
        this.in = in;
        this.out = out;
    }

    @Override
    public void onChange(String message) {
        out.println(">> " + message);
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            running = handle(ask("Choose an option: "));
        }
        out.println("Goodbye! Your grades are saved.");
    }

    private void printMenu() {
        out.println();
        out.println("===== GradeTracker =====  (scale: " + book.getGradingScale().getName() + ")");
        out.println("1. Add a course");
        out.println("2. Log an assignment grade");
        out.println("3. View a course grade");
        out.println("4. List all courses");
        out.println("5. Delete a course");
        out.println("6. View assignments sorted by score");
        out.println("7. Change grading scale");
        out.println("0. Exit");
    }

    /** Returns false when the user wants to exit. */
    boolean handle(String choice) {
        try {
            switch (choice) {
                case "1": addCourse(); break;
                case "2": logAssignment(); break;
                case "3": viewGrade(); break;
                case "4": listCourses(); break;
                case "5": deleteCourse(); break;
                case "6": viewSorted(); break;
                case "7": changeScale(); break;
                case "0": return false;
                default: out.println("Please pick a number from the menu.");
            }
        } catch (NumberFormatException e) {
            out.println("Error: please enter a number.");
        } catch (IllegalArgumentException e) {
            out.println("Error: " + e.getMessage());
        }
        return true;
    }

    private void addCourse() {
        String name = ask("Course name: ");
        int credits = Integer.parseInt(ask("Credit hours [1-6]: "));
        book.addCourse(name, credits);
    }

    private void logAssignment() {
        String course = ask("Course name: ");
        String name = ask("Assignment name: ");
        double weight = Double.parseDouble(ask("Weight % of course grade [0-100]: "));
        double score = Double.parseDouble(ask("Score earned [0-100]: "));
        book.addAssignment(course, name, weight, score);
    }

    private void viewGrade() {
        Course course = book.getCourse(ask("Course name: "));
        if (!course.hasGrades()) {
            out.println(course.getName() + ": No grades recorded yet.");
            return;
        }
        out.println(String.format("%s: %.2f%% (%s)", course.getName(),
                course.getCurrentPercent(), book.getLetterGrade(course)));
    }

    private void listCourses() {
        List<Course> courses = book.getCourses();
        if (courses.isEmpty()) {
            out.println("No courses added yet.");
            return;
        }
        for (Course c : courses) {
            String grade = c.hasGrades()
                    ? String.format("%.2f%% (%s)", c.getCurrentPercent(), book.getLetterGrade(c))
                    : "no grades yet";
            out.println("- " + c.getName() + " | " + c.getCreditHours() + " units | " + grade);
        }
    }

    private void deleteCourse() {
        String name = ask("Course to delete: ");
        book.getCourse(name); // fails early with a clear message if it does not exist
        if (ask("Are you sure? (y/n): ").equalsIgnoreCase("y")) {
            book.deleteCourse(name);
        } else {
            out.println("No changes made.");
        }
    }

    private void viewSorted() {
        Course course = book.getCourse(ask("Course name: "));
        for (Assignment a : course.getAssignmentsSortedByScore()) {
            out.println(String.format("- %s: %.1f (weight %.1f%%)", a.getName(), a.getScore(), a.getWeight()));
        }
    }

    private void changeScale() {
        String pick = ask("1 = Standard (A-F), 2 = Plus/Minus: ");
        if (pick.equals("2")) {
            book.setGradingScale(new PlusMinusScale());
        } else {
            book.setGradingScale(new StandardScale());
        }
        out.println("Grading scale is now " + book.getGradingScale().getName());
    }

    /** Reads one line. If input runs out, acts like the user typed 0 (exit). */
    private String ask(String prompt) {
        out.print(prompt);
        return in.hasNextLine() ? in.nextLine().trim() : "0";
    }
}
