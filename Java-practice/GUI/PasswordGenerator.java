import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class PasswordGenerator extends JFrame {
    private JTextField lengthField;
    private JTextField passwordField;
    private JCheckBox includeNumbers, includeSymbols;

    public PasswordGenerator() {
        setTitle("Password Generator");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6, 1, 10, 10));

        JPanel p1 = new JPanel();
        p1.add(new JLabel("Password Length:"));
        lengthField = new JTextField(5);
        lengthField.setText("12");
        p1.add(lengthField);
        add(p1);

        includeNumbers = new JCheckBox("Include Numbers", true);
        includeSymbols = new JCheckBox("Include Symbols", true);
        add(includeNumbers);
        add(includeSymbols);

        JButton generateBtn = new JButton("Generate Password");
        add(generateBtn);

        passwordField = new JTextField();
        passwordField.setEditable(false);
        passwordField.setFont(new Font("Arial", Font.BOLD, 16));
        passwordField.setHorizontalAlignment(JTextField.CENTER);
        add(passwordField);

        generateBtn.addActionListener(e -> {
            try {
                int length = Integer.parseInt(lengthField.getText());
                if (length < 4 || length > 50) {
                    JOptionPane.showMessageDialog(this, "Length must be between 4 and 50.");
                    return;
                }
                String password = generatePassword(length);
                passwordField.setText(password);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid number for length.");
            }
        });

        setVisible(true);
    }

    private String generatePassword(int length) {
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String numbers = "0123456789";
        String symbols = "!@#$%^&*()_+-=[]{}|;:,.<>?";

        String pool = lower + upper;
        if (includeNumbers.isSelected()) pool += numbers;
        if (includeSymbols.isSelected()) pool += symbols;

        StringBuilder sb = new StringBuilder();
        Random rand = new Random();
        for (int i = 0; i < length; i++) {
            sb.append(pool.charAt(rand.nextInt(pool.length())));
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PasswordGenerator());
    }
}