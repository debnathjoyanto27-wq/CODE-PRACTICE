import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class TypingSpeedTest extends JFrame {
    private JLabel textToTypeLabel, resultLabel, timerLabel;
    private JTextArea typingArea;
    private String targetText = "The quick brown fox jumps over the lazy dog. Programming is fun and exciting!";
    private long startTime;
    private Timer timer;
    private boolean isStarted = false;

    public TypingSpeedTest() {
        setTitle("Typing Speed Test");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // উপরে টেক্সট দেখানোর জন্য
        textToTypeLabel = new JLabel("<html><div style='width: 500px;'>" + targetText + "</div></html>");
        textToTypeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        textToTypeLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(textToTypeLabel, BorderLayout.NORTH);

        // টাইপ করার এরিয়া
        typingArea = new JTextArea();
        typingArea.setFont(new Font("Arial", Font.PLAIN, 18));
        typingArea.setLineWrap(true);
        typingArea.setWrapStyleWord(true);
        add(new JScrollPane(typingArea), BorderLayout.CENTER);

        // নিচে টাইমার ও রেজাল্ট
        JPanel bottomPanel = new JPanel(new BorderLayout());
        timerLabel = new JLabel("Time: 0s", SwingConstants.LEFT);
        resultLabel = new JLabel("WPM: 0 | Accuracy: 0%", SwingConstants.RIGHT);
        bottomPanel.add(timerLabel, BorderLayout.WEST);
        bottomPanel.add(resultLabel, BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);

        // টাইমার সেটআপ
        timer = new Timer(1000, e -> {
            long elapsed = (System.currentTimeMillis() - startTime) / 1000;
            timerLabel.setText("Time: " + elapsed + "s");
            calculateStats();
        });

        // টাইপিং ইভেন্ট
        typingArea.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (!isStarted) {
                    isStarted = true;
                    startTime = System.currentTimeMillis();
                    timer.start();
                }
                if (typingArea.getText().length() >= targetText.length()) {
                    timer.stop();
                    typingArea.setEditable(false);
                }
            }
        });

        setVisible(true);
    }

    private void calculateStats() {
        String typed = typingArea.getText();
        long elapsed = (System.currentTimeMillis() - startTime) / 1000;
        
        if (elapsed == 0) return;
        
        // WPM হিসাব (Words Per Minute)
        int wordsTyped = typed.length() / 5; // প্রায় ৫ অক্ষরে ১ শব্দ ধরা হয়
        int wpm = (int) ((wordsTyped * 60) / elapsed);
        
        // Accuracy হিসাব
        int correctChars = 0;
        for (int i = 0; i < typed.length() && i < targetText.length(); i++) {
            if (typed.charAt(i) == targetText.charAt(i)) {
                correctChars++;
            }
        }
        int accuracy = (int) (((double) correctChars / typed.length()) * 100);
        
        resultLabel.setText("WPM: " + wpm + " | Accuracy: " + accuracy + "%");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TypingSpeedTest());
    }
}