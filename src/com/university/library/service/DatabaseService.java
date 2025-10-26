package com.university.library.service;

import com.university.library.model.Book;
import com.university.library.model.Member;
import com.university.library.util.DBConfig;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DatabaseService {

    public static void saveBook(Book b) {
        String sql = "INSERT INTO books (isbn, title, author, available) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, b.getIsbn());
            ps.setString(2, b.getTitle());
            ps.setString(3, b.getAuthor());
            ps.setBoolean(4, b.isAvailable());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) b.setId(rs.getInt(1));
            }

            System.out.println("[INFO] Book saved: " + b.getTitle());

        } catch (SQLException e) {
            System.err.println("[ERROR] Failed to save book");
            e.printStackTrace();
        }
    }

    public static void saveMember(Member m) {
        String sql = "INSERT INTO members (name, max_loans) VALUES (?, ?)";
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, m.getName());
            ps.setInt(2, m.getMaxLoans());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) m.setId(rs.getInt(1));
            }

            System.out.println("[INFO] Member saved: " + m.getName());

        } catch (SQLException e) {
            System.err.println("[ERROR] Failed to save member");
            e.printStackTrace();
        }
    }

    public static void saveLoan(Member m, Book b) {
        String sql = "INSERT INTO loans (member_id, book_id, loan_date, return_date) VALUES (?, ?, ?, NULL)";
        String updateBook = "UPDATE books SET available = ? WHERE id = ?";

        try (Connection conn = DBConfig.getConnection();
             PreparedStatement psLoan = conn.prepareStatement(sql);
             PreparedStatement psBook = conn.prepareStatement(updateBook)) {

            psLoan.setInt(1, m.getId());
            psLoan.setInt(2, b.getId());
            psLoan.setDate(3, Date.valueOf(LocalDate.now()));
            psLoan.executeUpdate();

            psBook.setBoolean(1, false);
            psBook.setInt(2, b.getId());
            psBook.executeUpdate();

            System.out.println("[INFO] Loan saved: " + b.getTitle() + " -> " + m.getName());

        } catch (SQLException e) {
            System.err.println("[ERROR] Failed to save loan");
            e.printStackTrace();
        }
    }

    public static void returnLoan(Member m, Book b) {
        String sql = "UPDATE loans SET return_date = ? WHERE member_id = ? AND book_id = ? AND return_date IS NULL";
        String updateBook = "UPDATE books SET available = ? WHERE id = ?";

        try (Connection conn = DBConfig.getConnection();
             PreparedStatement psLoan = conn.prepareStatement(sql);
             PreparedStatement psBook = conn.prepareStatement(updateBook)) {

            psLoan.setDate(1, Date.valueOf(LocalDate.now()));
            psLoan.setInt(2, m.getId());
            psLoan.setInt(3, b.getId());
            psLoan.executeUpdate();

            psBook.setBoolean(1, true);
            psBook.setInt(2, b.getId());
            psBook.executeUpdate();

            System.out.println("[INFO] Book returned: " + b.getTitle() + " -> " + m.getName());

        } catch (SQLException e) {
            System.err.println("[ERROR] Failed to return loan");
            e.printStackTrace();
        }
    }

    public static List<Book> searchBooksByTitle(String query) {
        List<Book> result = new ArrayList<>();
        String sql = "SELECT * FROM books WHERE title LIKE ?";

        try (Connection conn = DBConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + query + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Book b = new Book();
                    b.setId(rs.getInt("id"));
                    b.setIsbn(rs.getString("isbn"));
                    b.setTitle(rs.getString("title"));
                    b.setAuthor(rs.getString("author"));
                    b.setAvailable(rs.getBoolean("available"));
                    result.add(b);
                }
            }

        } catch (SQLException e) {
            System.err.println("[ERROR] Search failed");
            e.printStackTrace();
        }
        return result;
    }
}
