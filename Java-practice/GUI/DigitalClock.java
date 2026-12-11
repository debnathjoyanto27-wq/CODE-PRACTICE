import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DigitalClock extends JFrame {
    private JLabel timeLabel;

    public DigitalClock() {
        setTitle("Digital Clock");
        setSize(350, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        timeLabel = new JLabel();
        timeLabel.setFont(new Font("Arial", Font.BOLD, 50));
        timeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        timeLabel.setForeground(Color.GREEN);
        timeLabel.setOpaque(true);
        timeLabel.setBackground(Color.BLACK);

        add(timeLabel);

        // প্রতি ১ সেকেন্ড (১০০০ মিলিসেকেন্ড) পর পর ঘড়ি আপডেট হবে
        new Timer(1000, e -> updateTime()).start();
        updateTime(); // প্রথমবার আপডেট

        setVisible(true);
    }

    private void updateTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        timeLabel.setText(sdf.format(new Date()));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DigitalClock());
    }
}