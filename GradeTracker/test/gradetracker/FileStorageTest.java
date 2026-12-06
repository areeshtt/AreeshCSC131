package gradetracker;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FileStorageTest {

    private Path folder;

    @BeforeEach
    void setUp() throws IOException {
        folder = Files.createTempDirectory("gradetracker");
    }

    @Test
    void saveThenLoadRoundTrip() {
        Path file = folder.resolve("grades.txt");
        GradeBook original = new GradeBook();
        FileStorage storage = new FileStorage(file, original);
        original.addListener(storage); // Observer: auto-save on every change
        original.addCourse("CSC 131", 3);
        original.addAssignment("CSC 131", "Midterm", 40, 85);

        GradeBook loaded = new GradeBook();
        new FileStorage(file, loaded).load();
        Course c = loaded.getCourse("CSC 131");
        assertEquals(3, c.getCreditHours());
        assertEquals(85, c.getCurrentPercent(), 0.001);
    }

    @Test
    void missingFileMeansFirstRun() {
        GradeBook book = new GradeBook();
        new FileStorage(folder.resolve("nothing.txt"), book).load();
        assertTrue(book.getCourses().isEmpty());
    }

    @Test
    void unknownLinesAreIgnored() throws IOException {
        Path file = folder.resolve("grades.txt");
        Files.write(file, List.of("", "JUNK|x", "COURSE|MATH 30|4"));
        GradeBook book = new GradeBook();
        new FileStorage(file, book).load();
        assertEquals(1, book.getCourses().size());
    }

    @Test
    void saveAndLoadErrorsAreReported() {
        // A folder is not a file, so reading/writing it fails with IOException
        FileStorage storage = new FileStorage(folder, new GradeBook());
        assertThrows(UncheckedIOException.class, storage::save);
        assertThrows(UncheckedIOException.class, storage::load);
    }
}
