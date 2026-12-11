import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator extends JFrame implements ActionListener {
    private JTextField display;
    private double num1 = 0, num2 = 0, result = 0;
    private char operator;

    public Calculator() {
        // উইন্ডোর টাইটেল এবং সাইজ সেট করা
        setTitle("Simple Calculator");
        setSize(350, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // স্ক্রিনের মাঝখানে দেখাবে
        setLayout(new BorderLayout());

        // ডিসপ্লে (টেক্সট ফিল্ড) তৈরি
        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 30));
        display.setHorizontalAlignment(JTextField.RIGHT); // ডান দিকে লেখা দেখাবে
        display.setEditable(false); // সরাসরি টাইপ করা যাবে না
        display.setBackground(Color.WHITE);
        add(display, BorderLayout.NORTH);

        // বাটনগুলোর জন্য প্যানেল তৈরি (৪x৪ গ্রিড)
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 4, 5, 5)); // 4 রো, 4 কলাম, 5px গ্যাপ
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // বাটনগুলোর নাম
        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "C", "0", "=", "+"
        };

        // প্রতিটি বাটন তৈরি করে প্যানেলে যোগ করা
        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 24));
            btn.addActionListener(this); // বাটনে ক্লিক করলে কী হবে তা এই ক্লাসে বলা আছে
            buttonPanel.add(btn);
        }

        add(buttonPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    // বাটনে ক্লিক করলে এই মেথডটি কল হয়
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand(); // কোন বাটনে ক্লিক হলো তার নাম

        if (command.matches("[0-9]")) {
            // যদি সংখ্যার বাটনে ক্লিক হয়, ডিসপ্লেতে যোগ হবে
            display.setText(display.getText() + command);
        } else if (command.equals("C")) {
            // Clear বাটন
            display.setText("");
            num1 = num2 = result = 0;
        } else if (command.equals("=")) {
            // সমান চিহ্ন দিলে হিসাব করবে
            if (!display.getText().isEmpty()) {
                num2 = Double.parseDouble(display.getText());
                switch (operator) {
                    case '+': result = num1 + num2; break;
                    case '-': result = num1 - num2; break;
                    case '*': result = num1 * num2; break;
                    case '/': 
                        if (num2 == 0) {
                            display.setText("Error");
                            return;
                        }
                        result = num1 / num2; 
                        break;
                }
                display.setText(String.valueOf(result));
                num1 = result; // পরবর্তী হিসাবের জন্য
            }
        } else {
            // যদি অপারেটর (+, -, *, /) চাপে
            if (!display.getText().isEmpty()) {
                num1 = Double.parseDouble(display.getText());
                operator = command.charAt(0); // অপারেটর সেভ করবে
                display.setText("");
            }
        }
    }

    public static void main(String[] args) {
        // Swing কম্পোনেন্ট থ্রেড-সেফভাবে চালানোর জন্য
        SwingUtilities.invokeLater(() -> new Calculator());
    }
}