package gui;

import model.Book;
import service.LibraryService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainFrame extends JFrame {
    private LibraryService service = new LibraryService();
    
    // UI কম্পোনেন্ট
    private JTextField idField, titleField, authorField;
    private JTable bookTable;
    private DefaultTableModel tableModel;

    public MainFrame() {
        setTitle("Library Management System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ১. ইনপুট প্যানেল (উপরে)
        JPanel inputPanel = new JPanel(new GridLayout(2, 4, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add New Book"));

        inputPanel.add(new JLabel("Book ID:"));
        idField = new JTextField();
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Title:"));
        titleField = new JTextField();
        inputPanel.add(titleField);

        inputPanel.add(new JLabel("Author:"));
        authorField = new JTextField();
        inputPanel.add(authorField);

        JButton addButton = new JButton("Add Book");
        inputPanel.add(addButton);
        
        JButton issueButton = new JButton("Issue Book (by ID)");
        inputPanel.add(issueButton);

        add(inputPanel, BorderLayout.NORTH);

        // ২. টেবিল প্যানেল (মাঝে)
        String[] columns = {"ID", "Title", "Author", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        bookTable = new JTable(tableModel);
        add(new JScrollPane(bookTable), BorderLayout.CENTER);

        // ৩. বাটন অ্যাকশন (লজিক)
        addButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                String title = titleField.getText();
                String author = authorField.getText();

                if (title.isEmpty() || author.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "সব ঘর পূরণ করুন!");
                    return;
                }

                Book newBook = new Book(id, title, author);
                service.addBook(newBook);
                updateTable(); // টেবিল আপডেট
                
                // ফিল্ড খালি করে দেওয়া
                idField.setText("");
                titleField.setText("");
                authorField.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Book ID অবশ্যই সংখ্যা হতে হবে!");
            }
        });

        issueButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Book ID to Issue:"));
                boolean success = service.issueBook(id);
                if (success) {
                    JOptionPane.showMessageDialog(this, "Book Issued Successfully!");
                    updateTable();
                } else {
                    JOptionPane.showMessageDialog(this, "Book not found or already issued!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid ID!");
            }
            });

        setVisible(true);
    }

    private void updateTable() {
        tableModel.setRowCount(0); // আগের ডেটা মুছে ফেলা
        for (Book book : service.getAllBooks()) {
            Object[] row = {
                book.getBookId(),
                book.getTitle(),
                book.getAuthor(),
                book.isIssued() ? "Issued" : "Available"
            };
            tableModel.addRow(row);
        }
    }
}