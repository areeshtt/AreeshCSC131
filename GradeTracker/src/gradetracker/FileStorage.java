package gradetracker;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * DATA layer (US-05: save data between sessions).
 * Also an OBSERVER: every time the GradeBook changes, onChange() saves the file.
 *
 * File format (one line each):
 *   COURSE|CSC 131|3
 *   ASSIGNMENT|CSC 131|Midterm|30.0|88.0
 */
public class FileStorage implements GradeBookListener {

    private final Path path;
    private final GradeBook book;

    public FileStorage(Path path, GradeBook book) {
        this.path = path;
        this.book = book;
    }

    @Override
    public void onChange(String message) {
        save();
    }

    public void save() {
        List<String> lines = new ArrayList<>();
        for (Course c : book.getCourses()) {
            lines.add("COURSE|" + c.getName() + "|" + c.getCreditHours());
            for (Assignment a : c.getAssignments()) {
                lines.add("ASSIGNMENT|" + c.getName() + "|" + a.getName() + "|" + a.getWeight() + "|" + a.getScore());
            }
        }
        try {
            Files.write(path, lines);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not save grades to " + path, e);
        }
    }

    /** Loads saved data. On the very first run there is no file yet, so nothing happens. */
    public void load() {
        if (!Files.exists(path)) {
            return;
        }
        List<String> lines;
        try {
            lines = Files.readAllLines(path);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read grades from " + path, e);
        }
        for (String line : lines) {
            String[] parts = line.split("\\|");
            if (parts[0].equals("COURSE")) {
                book.addCourse(parts[1], Integer.parseInt(parts[2]));
            } else if (parts[0].equals("ASSIGNMENT")) {
                book.addAssignment(parts[1], parts[2], Double.parseDouble(parts[3]), Double.parseDouble(parts[4]));
            }
        }
    }
}
