// java
package com.university.library.app;

import com.university.library.model.Book;
import com.university.library.model.Member;
import com.university.library.service.DatabaseService;
import com.university.library.service.LibraryService;
import com.university.library.app.LibrarySea
import javax.swing.SwingUtilities;
import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {

        LibraryService library = new LibraryService();

        // Example: add 5 books
        for (int i = 1; i <= 5; i++) {
            Book b = new Book("ISBN-" + i, "Book " + i, "Author " + i, true);
            DatabaseService.saveBook(b);
        }

        // Example: add 5 members
        for (int i = 1; i <= 5; i++) {
            Member m = new Member("Member " + i, 3);
            DatabaseService.saveMember(m);
        }

        // Launch the search UI on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            LibrarySearchFrame frame = new LibrarySearchFrame();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null); // center on screen
            frame.setVisible(true);
        });
    }
}
