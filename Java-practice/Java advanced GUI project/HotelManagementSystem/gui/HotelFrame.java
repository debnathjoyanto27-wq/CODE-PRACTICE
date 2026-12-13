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
        setTitle("Advanced Hotel Management System");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ==========================================
        // ১. বাম দিকের প্যানেল (টেবিল এবং লগ)
        // ==========================================
        JPanel leftPanel = new JPanel(new BorderLayout(5, 5));
        
        String[] columns = {"Room No", "Room Type", "Price", "Status", "Guest Name"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        roomTable = new JTable(tableModel);
        roomTable.setRowHeight(25);
        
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
        
        leftPanel.add(new JScrollPane(roomTable), BorderLayout.CENTER);

        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane logScrollPane = new JScrollPane(logArea);
        logScrollPane.setPreferredSize(new Dimension(0, 150));
        logScrollPane.setBorder(BorderFactory.createTitledBorder("Activity Log"));
        leftPanel.add(logScrollPane, BorderLayout.SOUTH);

        add(leftPanel, BorderLayout.CENTER);

        // ==========================================
        // ২. ডান দিকের প্যানেল (কন্ট্রোল প্যানেল)
        // ==========================================
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        rightPanel.setPreferredSize(new Dimension(300, 0));

        // ফর্ম প্যানেল
        JPanel formPanel = new JPanel(new GridLayout(8, 1, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Guest Details"));

        formPanel.add(new JLabel("Room Number:"));
        roomNoField = new JTextField();
        formPanel.add(roomNoField);

        formPanel.add(new JLabel("Guest Name:"));
        guestNameField = new JTextField();
        formPanel.add(guestNameField);

        formPanel.add(new JLabel("Phone Number:"));
        phoneField = new JTextField();
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Address:"));
        addressField = new JTextField();
        formPanel.add(addressField);

        rightPanel.add(formPanel);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // বাটন প্যানেল
        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        
        JButton bookButton = new JButton("Book Room");
        bookButton.setBackground(new Color(255, 200, 200)); // Light Red
        
        JButton reserveButton = new JButton("Reserve Room");
        reserveButton.setBackground(new Color(200, 220, 255)); // Light Blue

        JButton checkoutButton = new JButton("Check Out Room");
        checkoutButton.setBackground(new Color(200, 255, 200)); // Light Green
        
        JButton refreshButton = new JButton("Refresh List");

        buttonPanel.add(bookButton);
        buttonPanel.add(reserveButton);
        buttonPanel.add(checkoutButton);
        buttonPanel.add(refreshButton);
        rightPanel.add(buttonPanel);

        add(rightPanel, BorderLayout.EAST);

        // ==========================================
        // ৩. বাটনের কাজ (Action Listeners)
        // ==========================================
        
        bookButton.addActionListener(e -> {
            processAction("Book");
        });

        reserveButton.addActionListener(e -> {
            processAction("Reserve");
        });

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
                if (success) {
                    logArea.append("SUCCESS: Room " + roomNo + " BOOKED for " + guest + ".\n");
                }
            } else if (actionType.equals("Reserve")) {
                success = service.reserveRoom(roomNo, guest, phone, address);
                if (success) {
                    logArea.append("SUCCESS: Room " + roomNo + " RESERVED for " + guest + ".\n");
                }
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