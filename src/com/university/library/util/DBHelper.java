package com.university.library.util;

import java.sql.*;

/**
 * Small JDBC helper demonstrating PreparedStatement and try-with-resources.
 * Adjust URL, USER, PASSWORD for your environment.
 */
public class DBHelper {
    private static final String URL = "jdbc:mysql://localhost:3306/librarydb";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    /**
     * Connects to DB and prints all book titles matching given pattern.
     */
    public static void searchBooks(String titlePart) {
        String sql = "SELECT * FROM books WHERE title LIKE ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + titlePart + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    System.out.println(rs.getString("title"));
                }
            }
        } catch (SQLException e) {
            System.err.println("DB error: " + e.getMessage());
        }
    }
}
