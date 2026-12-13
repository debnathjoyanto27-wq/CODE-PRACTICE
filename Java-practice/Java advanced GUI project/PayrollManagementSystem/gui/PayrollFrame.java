package gui;

import model.Employee;
import service.PayrollService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PayrollFrame extends JFrame {
    private PayrollService service = new PayrollService();
    private JTable empTable;
    private DefaultTableModel tableModel;
    private JTextArea logArea;

    private JTextField idField, nameField, designationField, salaryField;
    private JLabel totalPayrollLabel;

    public PayrollFrame() {
        setTitle("EMPLOYEE PAYROLL SYSTEM");
        setSize(1150, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(245, 245, 245));

        // ==========================================
        // ১. হেডার প্যানেল (গাঢ় সবুজ রঙের টাইটেল বার)
        // ==========================================
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(39, 174, 96)); // সবুজ
        headerPanel.setPreferredSize(new Dimension(0, 70));

        JLabel titleLabel = new JLabel("EMPLOYEE PAYROLL SYSTEM");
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
        
        String[] columns = {"ID", "Name", "Designation", "Basic", "Bonus", "Tax", "Net Salary"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        empTable = new JTable(tableModel);
        empTable.setRowHeight(30);
        empTable.setFont(new Font("Arial", Font.PLAIN, 14));
        empTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        
        JScrollPane tableScrollPane = new JScrollPane(empTable);
        tableScrollPane.setBorder(BorderFactory.createTitledBorder(null, "Employee Payroll Records", 0, 0, new Font("Arial", Font.BOLD, 14)));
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
        JPanel formPanel = new JPanel(new GridLayout(8, 1, 5, 5));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder(null, "EMPLOYEE DETAILS", 0, 0, new Font("Arial", Font.BOLD, 14)));
        formPanel.setPreferredSize(new Dimension(300, 250));

        Font labelFont = new Font("Arial", Font.BOLD, 12);
        
        formPanel.add(new JLabel("Employee ID:") {{ setFont(labelFont); }});
        idField = new JTextField(); idField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        formPanel.add(idField);

        formPanel.add(new JLabel("Name:") {{ setFont(labelFont); }});
        nameField = new JTextField(); nameField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Designation:") {{ setFont(labelFont); }});
        designationField = new JTextField(); designationField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        formPanel.add(designationField);

        formPanel.add(new JLabel("Basic Salary:") {{ setFont(labelFont); }});
        salaryField = new JTextField(); salaryField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        formPanel.add(salaryField);

        rightPanel.add(formPanel);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // মোট বেতন লেবেল
        totalPayrollLabel = new JLabel("Total Payroll: 0.00 BDT");
        totalPayrollLabel.setFont(new Font("Arial", Font.BOLD, 16));
        totalPayrollLabel.setForeground(new Color(41, 128, 185));
        totalPayrollLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        rightPanel.add(totalPayrollLabel);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // বাটন প্যানেল
        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 10, 15));
        buttonPanel.setBackground(new Color(245, 245, 245));
        
        JButton addButton = createStyledButton("ADD EMPLOYEE", new Color(41, 128, 185)); // নীল
        JButton searchButton = createStyledButton("SEARCH", new Color(155, 89, 182)); // বেগুনি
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
                String designation = designationField.getText();
                double salary = Double.parseDouble(salaryField.getText());

                if (name.isEmpty() || designation.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Name and Designation cannot be empty!");
                    return;
                }

                Employee emp = new Employee(id, name, designation, salary);
                if (service.addEmployee(emp)) {
                    logArea.append("SUCCESS: Employee " + name + " added. Net Salary: " + emp.getNetSalary() + "\n");
                    updateTable();
                    clearFields();
                } else {
                    logArea.append("FAILED: Employee ID " + id + " already exists.\n");
                    JOptionPane.showMessageDialog(this, "Employee ID already exists!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid data!");
            }
        });

        searchButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                Employee emp = service.searchEmployee(id);
                if (emp != null) {
                    nameField.setText(emp.getName());
                    designationField.setText(emp.getDesignation());
                    salaryField.setText(String.valueOf(emp.getBasicSalary()));
                    logArea.append("INFO: Employee ID " + id + " found.\n");
                } else {
                    logArea.append("FAILED: Employee ID " + id + " not found.\n");
                    JOptionPane.showMessageDialog(this, "Employee not found!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter valid ID to search!");
            }
        });

        deleteButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                if (service.deleteEmployee(id)) {
                    logArea.append("SUCCESS: Employee ID " + id + " deleted.\n");
                    updateTable();
                    clearFields();
                } else {
                    logArea.append("FAILED: Cannot delete. ID " + id + " not found.\n");
                    JOptionPane.showMessageDialog(this, "Employee not found!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter valid ID to delete!");
            }
        });

        clearButton.addActionListener(e -> clearFields());
        
        empTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = empTable.getSelectedRow();
                if (row >= 0) {
                    idField.setText(empTable.getValueAt(row, 0).toString());
                    nameField.setText(empTable.getValueAt(row, 1).toString());
                    designationField.setText(empTable.getValueAt(row, 2).toString());
                    salaryField.setText(empTable.getValueAt(row, 3).toString());
                }
            }
        });

        logArea.append("INFO: System started. Welcome to Payroll Management.\n");
        setVisible(true);
    }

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
        for (Employee e : service.getAllEmployees()) {
            Object[] row = { 
                e.getId(), 
                e.getName(), 
                e.getDesignation(), 
                e.getBasicSalary(), 
                e.calculateBonus(),
                e.calculateTax(),
                e.getNetSalary()
            };
            tableModel.addRow(row);
        }
        // মোট পে-রোল আপডেট
        totalPayrollLabel.setText(String.format("Total Payroll: %.2f BDT", service.getTotalPayroll()));
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        designationField.setText("");
        salaryField.setText("");
    }
}