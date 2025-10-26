package com.university.library.app;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Simple Swing frame for searching books.
 * This class is a UI sketch and will not connect to DB unless DBHelper is configured.
 */
public class LibrarySearchFrame extends JFrame {
    private JTextField searchField;
    private JTable resultsTable;
    private DefaultTableModel tableModel;

    public LibrarySearchFrame() {
        setTitle("Library Search");
        setSize(700, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Search Title:"));
        searchField = new JTextField(30);
        top.add(searchField);
        JButton btn = new JButton("Search");
        top.add(btn);
        add(top, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new Object[]{"ISBN","Title","Author","Available"}, 0);
        resultsTable = new JTable(tableModel);
        add(new JScrollPane(resultsTable), BorderLayout.CENTER);

        btn.addActionListener(e -> performSearch());
    }

    private void performSearch() {
        String q = searchField.getText();
        // placeholder: in a real app call DBHelper.searchBooks(...) and update model
        tableModel.setRowCount(0);
        if (q == null || q.isEmpty()) return;
        // demo row
        tableModel.addRow(new Object[] {"001","Demo: " + q,"Author","true"});
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LibrarySearchFrame().setVisible(true));
    }
}
