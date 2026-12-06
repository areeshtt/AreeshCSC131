package gradetracker;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * BUSINESS (service) layer: manages all courses.
 * - Subject in the OBSERVER pattern (notifies listeners after every change).
 * - Context in the STRATEGY pattern (uses whatever GradingScale is plugged in).
 */
public class GradeBook {

    private final Map<String, Course> courses = new LinkedHashMap<>();
    private final List<GradeBookListener> listeners = new ArrayList<>();
    private GradingScale gradingScale = new StandardScale();

    // ---------- Observer ----------
    public void addListener(GradeBookListener listener) {
        listeners.add(listener);
    }

    private void notifyListeners(String message) {
        for (GradeBookListener listener : listeners) {
            listener.onChange(message);
        }
    }

    // ---------- Strategy ----------
    public void setGradingScale(GradingScale scale) {
        this.gradingScale = scale;
    }

    public GradingScale getGradingScale() {
        return gradingScale;
    }

    public String getLetterGrade(Course course) {
        return gradingScale.toLetter(course.getCurrentPercent());
    }

    // ---------- Courses ----------
    /** US-01: duplicate names (ignoring case) are rejected. */
    public void addCourse(String name, int creditHours) {
        Course course = new Course(name, creditHours);
        String key = key(course.getName());
        if (courses.containsKey(key)) {
            throw new IllegalArgumentException("A course named '" + course.getName() + "' already exists.");
        }
        courses.put(key, course);
        notifyListeners("Course added: " + course.getName());
    }

    public Course getCourse(String name) {
        Course course = courses.get(key(name));
        if (course == null) {
            throw new IllegalArgumentException("No course named '" + name + "'.");
        }
        return course;
    }

    /** US-04 */
    public List<Course> getCourses() {
        return new ArrayList<>(courses.values());
    }

    /** US-08 */
    public void deleteCourse(String name) {
        Course course = getCourse(name);
        courses.remove(key(course.getName()));
        notifyListeners("Course deleted: " + course.getName());
    }

    /** US-02 */
    public void addAssignment(String courseName, String assignmentName, double weight, double score) {
        Course course = getCourse(courseName);
        course.addAssignment(new Assignment(assignmentName, weight, score));
        notifyListeners(String.format("Assignment '%s' added to %s. Current grade: %.2f%% (%s)",
                assignmentName.trim(), course.getName(), course.getCurrentPercent(), getLetterGrade(course)));
    }

    private String key(String name) {
        return name.trim().toLowerCase();
    }
}
