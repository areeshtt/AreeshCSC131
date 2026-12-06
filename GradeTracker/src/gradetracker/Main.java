package gradetracker;

import java.nio.file.Paths;
import java.util.Scanner;

/** Wires the layers together and starts the app. */
public class Main {

    private Main() {
        // no objects of Main are needed
    }

    public static void main(String[] args) {
        GradeBook book = new GradeBook();

        FileStorage storage = new FileStorage(Paths.get("grades.txt"), book);
        storage.load();              // load BEFORE listening, so loading doesn't re-save
        book.addListener(storage);   // Observer 1: auto-save

        ConsoleUI ui = new ConsoleUI(book, new Scanner(System.in), System.out);
        book.addListener(ui);        // Observer 2: on-screen feedback

        ui.run();
    }
}
