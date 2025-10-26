package com.university.library.service;

import com.university.library.model.Book;
import com.university.library.model.Member;

import java.util.List;

public class LibraryService {

    public boolean loanBook(Book b, Member m) {
        if (!b.isAvailable() || m.getBorrowedBookIsbns().size() >= m.getMaxLoans()) {
            System.err.println("[ERROR] Loan failed for " + b.getTitle());
            return false;
        }

        m.getBorrowedBookIsbns().add(b.getIsbn());
        b.setAvailable(false);
        DatabaseService.saveLoan(m, b);
        System.out.println("[INFO] Loan success: " + b.getTitle());
        return true;
    }

    public boolean returnBook(Book b, Member m) {
        if (!m.getBorrowedBookIsbns().contains(b.getIsbn())) return false;

        m.getBorrowedBookIsbns().remove(b.getIsbn());
        b.setAvailable(true);
        DatabaseService.returnLoan(m, b);
        System.out.println("[INFO] Book returned: " + b.getTitle());
        return true;
    }

    public List<Book> searchBooks(String query) {
        return DatabaseService.searchBooksByTitle(query);
    }
}
