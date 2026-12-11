import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ExpenseTracker extends JFrame {
    private JTextField itemField, amountField;
    private DefaultListModel<String> listModel;
    private JList<String> expenseList;
    private JLabel totalLabel;
    private double total = 0.0;

    public ExpenseTracker() {
        setTitle("Expense Tracker");
        setSize(450, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ইনপুট প্যানেল
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        inputPanel.add(new JLabel("Item Name:"));
        itemField = new JTextField();
        inputPanel.add(itemField);
        
        inputPanel.add(new JLabel("Amount:"));
        amountField = new JTextField();
        inputPanel.add(amountField);
        
        JButton addButton = new JButton("Add Expense");
        inputPanel.add(new JLabel("")); // খালি ঘর
        inputPanel.add(addButton);
        
        add(inputPanel, BorderLayout.NORTH);

        // লিস্ট প্যানেল
        listModel = new DefaultListModel<>();
        expenseList = new JList<>(listModel);
        expenseList.setFont(new Font("Arial", Font.PLAIN, 16));
        add(new JScrollPane(expenseList), BorderLayout.CENTER);

        // টোটাল প্যানেল
        JPanel bottomPanel = new JPanel(new BorderLayout());
        totalLabel = new JLabel("Total: 0.00", SwingConstants.RIGHT);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 20));
        bottomPanel.add(totalLabel, BorderLayout.EAST);
        
        JButton clearButton = new JButton("Clear All");
        bottomPanel.add(clearButton, BorderLayout.WEST);
        
        add(bottomPanel, BorderLayout.SOUTH);

        // অ্যাকশন লিসেনার
        addButton.addActionListener(e -> {
            String item = itemField.getText().trim();
            String amountStr = amountField.getText().trim();
            if (item.isEmpty() || amountStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in both fields.");
                return;
            }
            try {
                double amount = Double.parseDouble(amountStr);
                listModel.addElement(item + " - $" + amount);
                total += amount;
                totalLabel.setText(String.format("Total: %.2f", total));
                itemField.setText("");
                amountField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Amount must be a number.");
            }
        });

        clearButton.addActionListener(e -> {
            listModel.clear();
            total = 0.0;
            totalLabel.setText("Total: 0.00");
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ExpenseTracker());
    }
}