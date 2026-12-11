import javax.swing.*;
import java.awt.*;
import java.io.*;

public class PersonalDiary extends JFrame {
    private JTextArea diaryArea;
    private JPasswordField passwordField;
    private String correctPassword = "1234"; // ডিফল্ট পাসওয়ার্ড

    public PersonalDiary() {
        setTitle("🔒 Secret Diary");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new CardLayout());

        // লগইন স্ক্রিন
        JPanel loginPanel = new JPanel(new GridBagLayout());
        loginPanel.setBackground(new Color(240, 240, 240));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JLabel titleLabel = new JLabel("Enter Password");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridx = 0; gbc.gridy = 0;
        loginPanel.add(titleLabel, gbc);

        passwordField = new JPasswordField(15);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 18));
        gbc.gridy = 1;
        loginPanel.add(passwordField, gbc);

        JButton loginButton = new JButton("Unlock");
        gbc.gridy = 2;
        loginPanel.add(loginButton, gbc);

        // ডায়েরি স্ক্রিন
        JPanel diaryPanel = new JPanel(new BorderLayout());
        diaryArea = new JTextArea();
        diaryArea.setFont(new Font("Arial", Font.PLAIN, 16));
        diaryPanel.add(new JScrollPane(diaryArea), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton saveButton = new JButton("Save");
        JButton lockButton = new JButton("Lock");
        buttonPanel.add(saveButton);
        buttonPanel.add(lockButton);
        diaryPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(loginPanel, "login");
        add(diaryPanel, "diary");

        CardLayout cl = (CardLayout) (getContentPane().getLayout());

        // লগইন বাটনের কাজ
        loginButton.addActionListener(e -> {
            String enteredPassword = new String(passwordField.getPassword());
            if (enteredPassword.equals(correctPassword)) {
                cl.show(getContentPane(), "diary");
                passwordField.setText("");
                loadDiary();
            } else {
                JOptionPane.showMessageDialog(this, "Incorrect Password!");
            }
        });

        // সেভ বাটন
        saveButton.addActionListener(e -> {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("secret_diary.txt"))) {
                writer.write(diaryArea.getText());
                JOptionPane.showMessageDialog(this, "Diary Saved!");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error saving diary.");
            }
        });

        // লক বাটন
        lockButton.addActionListener(e -> {
            cl.show(getContentPane(), "login");
            diaryArea.setText(""); // মেমরি থেকে মুছে ফেলা
        });

        setVisible(true);
    }

    private void loadDiary() {
        File file = new File("secret_diary.txt");
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    sb.append(line).append("\n");
                }
                diaryArea.setText(sb.toString());
            } catch (IOException ex) {
                System.out.println("Error loading diary.");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PersonalDiary());
    }
}