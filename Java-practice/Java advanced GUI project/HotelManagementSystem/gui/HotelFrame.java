package gui;

import model.Room;
import service.HotelService;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class HotelFrame extends JFrame {
    private HotelService service = new HotelService();
    private JTable roomTable;
    private DefaultTableModel tableModel;
    private JTextArea logArea;

    private JTextField roomNoField, guestNameField, phoneField, addressField;

    public HotelFrame() {
        setTitle("HOTEL ROOM BOOKING SYSTEM");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(245, 245, 245)); // হালকা ধূসর ব্যাকগ্রাউন্ড

        // ==========================================
        // ১. হেডার প্যানেল (উপরে লাল রঙের টাইটেল বার)
        // ==========================================
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(192, 57, 43)); // গাঢ় লাল রঙ
        headerPanel.setPreferredSize(new Dimension(0, 70));

        JLabel titleLabel = new JLabel("HOTEL ROOM BOOKING SYSTEM");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE); // সাদা টেক্সট
        headerPanel.add(titleLabel);

        add(headerPanel, BorderLayout.NORTH);

        // ==========================================
        // ২. মূল কন্টেন্ট প্যানেল (মাঝখানে)
        // ==========================================
        JPanel mainContentPanel = new JPanel(new BorderLayout(10, 10));
        mainContentPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        mainContentPanel.setBackground(new Color(245, 245, 245));

        // --- বাম দিকের প্যানেল (টেবিল এবং লগ) ---
        JPanel leftPanel = new JPanel(new BorderLayout(5, 5));
        leftPanel.setBackground(new Color(245, 245, 245));
        
        String[] columns = {"Room No", "Room Type", "Price", "Status", "Guest Name"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        roomTable = new JTable(tableModel);
        roomTable.setRowHeight(30);
        roomTable.setFont(new Font("Arial", Font.PLAIN, 14));
        roomTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        
        // কালার লজিক (Available = Green, Booked = Red, Reserved = Blue)
        roomTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                String status = table.getValueAt(row, 3).toString();

                if (!isSelected) {
                    if (status.equals("Available")) {
                        c.setBackground(new Color(200, 255, 200)); // Green
                    } else if (status.equals("Booked")) {
                        c.setBackground(new Color(255, 200, 200)); // Red
                    } else if (status.equals("Reserved")) {
                        c.setBackground(new Color(200, 220, 255)); // Blue
                    } else {
                        c.setBackground(Color.WHITE);
                    }
                }
                return c;
            }
        });
        
        JScrollPane tableScrollPane = new JScrollPane(roomTable);
        tableScrollPane.setBorder(BorderFactory.createTitledBorder(null, "Room Status Board", 0, 0, new Font("Arial", Font.BOLD, 14)));
        leftPanel.add(tableScrollPane, BorderLayout.CENTER);

        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        logArea.setBackground(new Color(250, 250, 250));
        JScrollPane logScrollPane = new JScrollPane(logArea);
        logScrollPane.setPreferredSize(new Dimension(0, 150));
        logScrollPane.setBorder(BorderFactory.createTitledBorder(null, "HOTEL DATA LOG", 0, 0, new Font("Arial", Font.BOLD, 14)));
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
        formPanel.setBorder(BorderFactory.createTitledBorder(null, "GUEST DETAILS", 0, 0, new Font("Arial", Font.BOLD, 14)));
        formPanel.setPreferredSize(new Dimension(300, 250));

        Font labelFont = new Font("Arial", Font.BOLD, 12);
        
        JLabel lblRoom = new JLabel("Room Number:");
        lblRoom.setFont(labelFont);
        formPanel.add(lblRoom);
        roomNoField = new JTextField();
        roomNoField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        formPanel.add(roomNoField);

        JLabel lblName = new JLabel("Guest Name:");
        lblName.setFont(labelFont);
        formPanel.add(lblName);
        guestNameField = new JTextField();
        guestNameField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        formPanel.add(guestNameField);

        JLabel lblPhone = new JLabel("Phone Number:");
        lblPhone.setFont(labelFont);
        formPanel.add(lblPhone);
        phoneField = new JTextField();
        phoneField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        formPanel.add(phoneField);

        JLabel lblAddr = new JLabel("Address:");
        lblAddr.setFont(labelFont);
        formPanel.add(lblAddr);
        addressField = new JTextField();
        addressField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        formPanel.add(addressField);

        rightPanel.add(formPanel);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // বাটন প্যানেল (কালারফুল বাটন)
        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 10, 15));
        buttonPanel.setBackground(new Color(245, 245, 245));
        
        JButton bookButton = createStyledButton("BOOK ROOM", new Color(46, 204, 113)); // সবুজ
        JButton reserveButton = createStyledButton("RESERVE ROOM", new Color(52, 152, 219)); // নীল
        JButton checkoutButton = createStyledButton("CHECK OUT", new Color(192, 57, 43)); // লাল
        JButton refreshButton = createStyledButton("REFRESH LIST", new Color(149, 165, 166)); // ধূসর

        buttonPanel.add(bookButton);
        buttonPanel.add(reserveButton);
        buttonPanel.add(checkoutButton);
        buttonPanel.add(refreshButton);
        rightPanel.add(buttonPanel);

        mainContentPanel.add(rightPanel, BorderLayout.EAST);
        add(mainContentPanel, BorderLayout.CENTER);

        // ==========================================
        // ৩. বাটনের কাজ (Action Listeners)
        // ==========================================
        bookButton.addActionListener(e -> processAction("Book"));
        reserveButton.addActionListener(e -> processAction("Reserve"));
        
        checkoutButton.addActionListener(e -> {
            try {
                int roomNo = Integer.parseInt(roomNoField.getText());
                boolean success = service.checkOutRoom(roomNo);
                if (success) {
                    logArea.append("SUCCESS: Room " + roomNo + " checked out. Now Available.\n");
                    updateTable();
                    clearFields();
                } else {
                    logArea.append("FAILED: Room " + roomNo + " is already available.\n");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter valid Room Number to Checkout!");
            }
        });

        refreshButton.addActionListener(e -> {
            updateTable();
            logArea.append("INFO: Refreshed.\n");
        });
        
        roomTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = roomTable.getSelectedRow();
                if (row >= 0) {
                    roomNoField.setText(roomTable.getValueAt(row, 0).toString());
                    guestNameField.setText(roomTable.getValueAt(row, 4).toString());
                }
            }
        });

        updateTable();
        logArea.append("INFO: 14 Rooms initialized. System Ready.\n");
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

    private void processAction(String actionType) {
        try {
            int roomNo = Integer.parseInt(roomNoField.getText());
            String guest = guestNameField.getText();
            String phone = phoneField.getText();
            String address = addressField.getText();

            if (guest.isEmpty() || phone.isEmpty() || address.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
                return;
            }

            boolean success = false;
            if (actionType.equals("Book")) {
                success = service.bookRoom(roomNo, guest, phone, address);
                if (success) logArea.append("SUCCESS: Room " + roomNo + " BOOKED for " + guest + ".\n");
            } else if (actionType.equals("Reserve")) {
                success = service.reserveRoom(roomNo, guest, phone, address);
                if (success) logArea.append("SUCCESS: Room " + roomNo + " RESERVED for " + guest + ".\n");
            }

            if (success) {
                updateTable();
                clearFields();
            } else {
                logArea.append("FAILED: Room " + roomNo + " is not Available for " + actionType + ".\n");
                JOptionPane.showMessageDialog(this, "Room is not available or already booked/reserved!");
            }

        } catch (Exception ex) {
            logArea.append("ERROR: Invalid input for " + actionType + ".\n");
            JOptionPane.showMessageDialog(this, "Invalid Room Number!");
        }
    }

    private void updateTable() {
        tableModel.setRowCount(0);
        for (Room room : service.getAllRooms()) {
            Object[] row = {
                room.getRoomNumber(),
                room.getRoomType(),
                room.getPrice(),
                room.getStatus(),
                room.getGuestName()
            };
            tableModel.addRow(row);
        }
    }

    private void clearFields() {
        roomNoField.setText("");
        guestNameField.setText("");
        phoneField.setText("");
        addressField.setText("");
    }
}