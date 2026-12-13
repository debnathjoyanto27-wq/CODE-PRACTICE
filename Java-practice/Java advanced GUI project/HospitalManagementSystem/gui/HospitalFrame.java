package gui;

import model.HospitalData.*;
import service.HospitalService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class HospitalFrame extends JFrame {
    private HospitalService service = new HospitalService();

    public HospitalFrame() {
        setTitle("HOSPITAL MANAGEMENT SYSTEM");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(240, 248, 255));

        // ==========================================
        // ১. হেডার প্যানেল
        // ==========================================
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(41, 128, 185)); // নীল
        headerPanel.setPreferredSize(new Dimension(0, 70));

        JLabel titleLabel = new JLabel("HOSPITAL MANAGEMENT SYSTEM");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);

        add(headerPanel, BorderLayout.NORTH);

        // ==========================================
        // ২. ট্যাব প্যানেল (Dashboard, Doctor, Patient etc.)
        // ==========================================
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 16));

        // --- ড্যাশবোর্ড ট্যাব ---
        JPanel dashboardPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        dashboardPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        dashboardPanel.setBackground(Color.WHITE);
        dashboardPanel.add(createDashboardCard("Total Departments", String.valueOf(service.departments.size()), new Color(52, 152, 219)));
        dashboardPanel.add(createDashboardCard("Total Doctors", String.valueOf(service.doctors.size()), new Color(46, 204, 113)));
        dashboardPanel.add(createDashboardCard("Total Patients", String.valueOf(service.patients.size()), new Color(155, 89, 182)));
        dashboardPanel.add(createDashboardCard("Total Appointments", String.valueOf(service.appointments.size()), new Color(231, 76, 60)));
        tabbedPane.addTab("Dashboard", dashboardPanel);

        // --- ডিপার্টমেন্ট ট্যাব ---
        tabbedPane.addTab("Departments", createDepartmentPanel());

        // --- ডাক্তার ট্যাব ---
        tabbedPane.addTab("Doctors", createDoctorPanel());

        // --- রোগী ট্যাব ---
        tabbedPane.addTab("Patients", createPatientPanel());

        // --- অ্যাপয়েন্টমেন্ট ট্যাব ---
        tabbedPane.addTab("Appointments", createAppointmentPanel());

        add(tabbedPane, BorderLayout.CENTER);
        setVisible(true);
    }

    // ==========================================
    // ড্যাশবোর্ড কার্ড তৈরি করার মেথড
    // ==========================================
    private JPanel createDashboardCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(color);
        card.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));

        JLabel titleLbl = new JLabel(title, SwingConstants.CENTER);
        titleLbl.setFont(new Font("Arial", Font.BOLD, 20));
        titleLbl.setForeground(Color.WHITE);

        JLabel valueLbl = new JLabel(value, SwingConstants.CENTER);
        valueLbl.setFont(new Font("Arial", Font.BOLD, 48));
        valueLbl.setForeground(Color.WHITE);

        card.add(titleLbl, BorderLayout.NORTH);
        card.add(valueLbl, BorderLayout.CENTER);
        return card;
    }

    // ==========================================
    // ৩. ডিপার্টমেন্ট প্যানেল
    // ==========================================
    private JPanel createDepartmentPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] cols = {"Department ID", "Department Name"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        JPanel inputPanel = new JPanel();
        JTextField idField = new JTextField(10);
        JTextField nameField = new JTextField(15);
        JButton addBtn = new JButton("Add Department");

        inputPanel.add(new JLabel("ID:")); inputPanel.add(idField);
        inputPanel.add(new JLabel("Name:")); inputPanel.add(nameField);
        inputPanel.add(addBtn);

        addBtn.addActionListener(e -> {
            if(!idField.getText().isEmpty() && !nameField.getText().isEmpty()) {
                Department d = new Department(idField.getText(), nameField.getText());
                service.departments.add(d);
                model.addRow(new Object[]{d.id, d.name});
                idField.setText(""); nameField.setText("");
            }
        });

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    // ==========================================
    // ৪. ডাক্তার প্যানেল
    // ==========================================
    private JPanel createDoctorPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] cols = {"Doctor ID", "Name", "Specialty"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        JPanel inputPanel = new JPanel();
        JTextField idField = new JTextField(10);
        JTextField nameField = new JTextField(15);
        JTextField specField = new JTextField(15);
        JButton addBtn = new JButton("Add Doctor");

        inputPanel.add(new JLabel("ID:")); inputPanel.add(idField);
        inputPanel.add(new JLabel("Name:")); inputPanel.add(nameField);
        inputPanel.add(new JLabel("Specialty:")); inputPanel.add(specField);
        inputPanel.add(addBtn);

        addBtn.addActionListener(e -> {
            if(!idField.getText().isEmpty() && !nameField.getText().isEmpty()) {
                Doctor d = new Doctor(idField.getText(), nameField.getText(), specField.getText());
                service.doctors.add(d);
                model.addRow(new Object[]{d.id, d.name, d.specialty});
                idField.setText(""); nameField.setText(""); specField.setText("");
            }
        });

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    // ==========================================
    // ৫. রোগী প্যানেল
    // ==========================================
    private JPanel createPatientPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] cols = {"Patient ID", "Name", "Age", "Disease"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        JPanel inputPanel = new JPanel();
        JTextField idField = new JTextField(8);
        JTextField nameField = new JTextField(12);
        JTextField ageField = new JTextField(5);
        JTextField diseaseField = new JTextField(12);
        JButton addBtn = new JButton("Admit Patient");

        inputPanel.add(new JLabel("ID:")); inputPanel.add(idField);
        inputPanel.add(new JLabel("Name:")); inputPanel.add(nameField);
        inputPanel.add(new JLabel("Age:")); inputPanel.add(ageField);
        inputPanel.add(new JLabel("Disease:")); inputPanel.add(diseaseField);
        inputPanel.add(addBtn);

        addBtn.addActionListener(e -> {
            if(!idField.getText().isEmpty() && !nameField.getText().isEmpty()) {
                Patient p = new Patient(idField.getText(), nameField.getText(), ageField.getText(), diseaseField.getText());
                service.patients.add(p);
                model.addRow(new Object[]{p.id, p.name, p.age, p.disease});
                idField.setText(""); nameField.setText(""); ageField.setText(""); diseaseField.setText("");
            }
        });

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    // ==========================================
    // ৬. অ্যাপয়েন্টমেন্ট প্যানেল
    // ==========================================
    private JPanel createAppointmentPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] cols = {"Appt ID", "Patient Name", "Doctor Name", "Date"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        JPanel inputPanel = new JPanel();
        JTextField idField = new JTextField(8);
        JTextField patientField = new JTextField(10);
        JTextField doctorField = new JTextField(10);
        JTextField dateField = new JTextField(10);
        JButton bookBtn = new JButton("Book Appointment");

        inputPanel.add(new JLabel("ID:")); inputPanel.add(idField);
        inputPanel.add(new JLabel("Patient:")); inputPanel.add(patientField);
        inputPanel.add(new JLabel("Doctor:")); inputPanel.add(doctorField);
        inputPanel.add(new JLabel("Date:")); inputPanel.add(dateField);
        inputPanel.add(bookBtn);

        bookBtn.addActionListener(e -> {
            if(!idField.getText().isEmpty() && !patientField.getText().isEmpty()) {
                Appointment a = new Appointment(idField.getText(), patientField.getText(), doctorField.getText(), dateField.getText());
                service.appointments.add(a);
                model.addRow(new Object[]{a.id, a.patientName, a.doctorName, a.date});
                idField.setText(""); patientField.setText(""); doctorField.setText(""); dateField.setText("");
            }
        });

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }
}