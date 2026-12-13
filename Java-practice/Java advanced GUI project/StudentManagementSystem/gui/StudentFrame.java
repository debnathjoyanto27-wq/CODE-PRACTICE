package gui;

import model.Student;
import service.StudentService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentFrame extends JFrame {
    private StudentService service = new StudentService();
    private JTable studentTable;
    private DefaultTableModel tableModel;
    private JTextArea logArea;

    private JTextField idField, nameField, courseField, emailField, phoneField;

    public StudentFrame() {
        setTitle("STUDENT MANAGEMENT SYSTEM");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(245, 245, 245));

        // ==========================================
        // ১. হেডার প্যানেল (গাঢ় নীল রঙের টাইটেল বার)
        // ==========================================
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(41, 128, 185)); // গাঢ় নীল
        headerPanel.setPreferredSize(new Dimension(0, 70));

        JLabel titleLabel = new JLabel("STUDENT MANAGEMENT SYSTEM");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);

        add(headerPanel, BorderLayout.NORTH);

        // ==========================================
        // ২. মূল কন্টেন্ট প্যানেল
        // ==========================================
        JPanel mainContentPanel = new JPanel(new BorderLayout(10, 10));
        mainContentPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        mainContentPanel.setBackground(new Color(245, 245, 245));

        // --- বাম দিকের প্যানেল (টেবিল এবং লগ) ---
        JPanel leftPanel = new JPanel(new BorderLayout(5, 5));
        leftPanel.setBackground(new Color(245, 245, 245));
        
        String[] columns = {"ID", "Name", "Course", "Email", "Phone"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        studentTable = new JTable(tableModel);
        studentTable.setRowHeight(30);
        studentTable.setFont(new Font("Arial", Font.PLAIN, 14));
        studentTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        
        JScrollPane tableScrollPane = new JScrollPane(studentTable);
        tableScrollPane.setBorder(BorderFactory.createTitledBorder(null, "Student Records", 0, 0, new Font("Arial", Font.BOLD, 14)));
        leftPanel.add(tableScrollPane, BorderLayout.CENTER);

        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        logArea.setBackground(new Color(250, 250, 250));
        JScrollPane logScrollPane = new JScrollPane(logArea);
        logScrollPane.setPreferredSize(new Dimension(0, 150));
        logScrollPane.setBorder(BorderFactory.createTitledBorder(null, "SYSTEM LOG", 0, 0, new Font("Arial", Font.BOLD, 14)));
        leftPanel.add(logScrollPane, BorderLayout.SOUTH);

        mainContentPanel.add(leftPanel, BorderLayout.CENTER);

        // --- ডান দিকের প্যানেল (ফর্ম এবং বাটন) ---
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(new Color(245, 245, 245));
        rightPanel.setPreferredSize(new Dimension(340, 0));

        // ফর্ম প্যানেল
        JPanel formPanel = new JPanel(new GridLayout(10, 1, 5, 5));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder(null, "STUDENT DETAILS", 0, 0, new Font("Arial", Font.BOLD, 14)));
        formPanel.setPreferredSize(new Dimension(300, 300));

        Font labelFont = new Font("Arial", Font.BOLD, 12);
        
        formPanel.add(new JLabel("Student ID:") {{ setFont(labelFont); }});
        idField = new JTextField(); idField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        formPanel.add(idField);

        formPanel.add(new JLabel("Full Name:") {{ setFont(labelFont); }});
        nameField = new JTextField(); nameField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Course:") {{ setFont(labelFont); }});
        courseField = new JTextField(); courseField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        formPanel.add(courseField);

        formPanel.add(new JLabel("Email:") {{ setFont(labelFont); }});
        emailField = new JTextField(); emailField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        formPanel.add(emailField);

        formPanel.add(new JLabel("Phone:") {{ setFont(labelFont); }});
        phoneField = new JTextField(); phoneField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        formPanel.add(phoneField);

        rightPanel.add(formPanel);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // বাটন প্যানেল (কালারফুল বাটন)
        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 10, 15));
        buttonPanel.setBackground(new Color(245, 245, 245));
        
        JButton addButton = createStyledButton("ADD STUDENT", new Color(46, 204, 113)); // সবুজ
        JButton searchButton = createStyledButton("SEARCH", new Color(52, 152, 219)); // নীল
        JButton deleteButton = createStyledButton("DELETE", new Color(192, 57, 43)); // লাল
        JButton clearButton = createStyledButton("CLEAR FIELDS", new Color(149, 165, 166)); // ধূসর

        buttonPanel.add(addButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        rightPanel.add(buttonPanel);

        mainContentPanel.add(rightPanel, BorderLayout.EAST);
        add(mainContentPanel, BorderLayout.CENTER);

        // ==========================================
        // ৩. বাটনের কাজ (Action Listeners)
        // ==========================================
        
        addButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                String course = courseField.getText();
                String email = emailField.getText();
                String phone = phoneField.getText();

                if (name.isEmpty() || course.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Name and Course cannot be empty!");
                    return;
                }

                Student student = new Student(id, name, course, email, phone);
                if (service.addStudent(student)) {
                    logArea.append("SUCCESS: Student " + name + " added with ID " + id + ".\n");
                    updateTable();
                    clearFields();
                } else {
                    logArea.append("FAILED: Student ID " + id + " already exists.\n");
                    JOptionPane.showMessageDialog(this, "Student ID already exists!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid numeric ID!");
            }
        });

        searchButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                Student s = service.searchStudent(id);
                if (s != null) {
                    nameField.setText(s.getName());
                    courseField.setText(s.getCourse());
                    emailField.setText(s.getEmail());
                    phoneField.setText(s.getPhone());
                    logArea.append("INFO: Student ID " + id + " found.\n");
                } else {
                    logArea.append("FAILED: Student ID " + id + " not found.\n");
                    JOptionPane.showMessageDialog(this, "Student not found!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter valid ID to search!");
            }
        });

        deleteButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                if (service.deleteStudent(id)) {
                    logArea.append("SUCCESS: Student ID " + id + " deleted.\n");
                    updateTable();
                    clearFields();
                } else {
                    logArea.append("FAILED: Cannot delete. ID " + id + " not found.\n");
                    JOptionPane.showMessageDialog(this, "Student not found!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter valid ID to delete!");
            }
        });

        clearButton.addActionListener(e -> clearFields());
        
        studentTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = studentTable.getSelectedRow();
                if (row >= 0) {
                    idField.setText(studentTable.getValueAt(row, 0).toString());
                    nameField.setText(studentTable.getValueAt(row, 1).toString());
                    courseField.setText(studentTable.getValueAt(row, 2).toString());
                    emailField.setText(studentTable.getValueAt(row, 3).toString());
                    phoneField.setText(studentTable.getValueAt(row, 4).toString());
                }
            }
        });

        logArea.append("INFO: System started. Welcome to Student Management.\n");
        setVisible(true);
    }

    // কাস্টম বাটন তৈরির মেথড
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void updateTable() {
        tableModel.setRowCount(0);
        for (Student s : service.getAllStudents()) {
            Object[] row = { s.getId(), s.getName(), s.getCourse(), s.getEmail(), s.getPhone() };
            tableModel.addRow(row);
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        courseField.setText("");
        emailField.setText("");
        phoneField.setText("");
    }
}