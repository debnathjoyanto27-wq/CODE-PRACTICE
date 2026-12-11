import javax.swing.*;
import java.awt.*;

public class MoodTracker extends JFrame {
    private JPanel colorPanel;
    private JLabel messageLabel;

    public MoodTracker() {
        setTitle("Mood Color Tracker");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // উপরের টাইটেল
        JLabel title = new JLabel("How are you feeling today?", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(title, BorderLayout.NORTH);

        // মাঝের কালার প্যানেল
        colorPanel = new JPanel();
        colorPanel.setBackground(Color.LIGHT_GRAY);
        messageLabel = new JLabel("Select a mood below", SwingConstants.CENTER);
        messageLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        colorPanel.add(messageLabel);
        add(colorPanel, BorderLayout.CENTER);

        // নিচের বাটন প্যানেল
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 4, 5, 5));

        JButton happyBtn = new JButton("Happy");
        JButton sadBtn = new JButton("Sad");
        JButton angryBtn = new JButton("Angry");
        JButton calmBtn = new JButton("Calm");

        happyBtn.addActionListener(e -> updateMood(new Color(255, 223, 0), "You are glowing with happiness! 🌞"));
        sadBtn.addActionListener(e -> updateMood(new Color(135, 206, 235), "It's okay to feel sad. Take a deep breath. 💧"));
        angryBtn.addActionListener(e -> updateMood(new Color(255, 99, 71), "Take a moment. Breathe in, breathe out. 🔥"));
        calmBtn.addActionListener(e -> updateMood(new Color(144, 238, 144), "Peaceful mind, happy soul. 🌿"));

        buttonPanel.add(happyBtn);
        buttonPanel.add(sadBtn);
        buttonPanel.add(angryBtn);
        buttonPanel.add(calmBtn);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void updateMood(Color bg, String message) {
        colorPanel.setBackground(bg);
        messageLabel.setText(message);
        messageLabel.setForeground(Color.BLACK);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MoodTracker());
    }
}