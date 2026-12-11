import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Stopwatch extends JFrame {
    private JLabel timeLabel;
    private JButton startBtn, stopBtn, resetBtn;
    private Timer timer;
    private long startTime = 0;
    private boolean running = false;

    public Stopwatch() {
        setTitle("Stopwatch");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        timeLabel = new JLabel("00:00:00", SwingConstants.CENTER);
        timeLabel.setFont(new Font("Arial", Font.BOLD, 50));
        add(timeLabel, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        startBtn = new JButton("Start");
        stopBtn = new JButton("Stop");
        resetBtn = new JButton("Reset");
        btnPanel.add(startBtn);
        btnPanel.add(stopBtn);
        btnPanel.add(resetBtn);
        add(btnPanel, BorderLayout.SOUTH);

        timer = new Timer(10, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                long elapsed = System.currentTimeMillis() - startTime;
                long hours = elapsed / 3600000;
                long minutes = (elapsed / 60000) % 60;
                long seconds = (elapsed / 1000) % 60;
                long millis = elapsed % 1000;
                timeLabel.setText(String.format("%02d:%02d:%02d.%03d", hours, minutes, seconds, millis));
            }
        });

        startBtn.addActionListener(e -> {
            if (!running) {
                startTime = System.currentTimeMillis() - (startTime == 0 ? 0 : (System.currentTimeMillis() - startTime));
                timer.start();
                running = true;
            }
        });

        stopBtn.addActionListener(e -> {
            timer.stop();
            running = false;
        });

        resetBtn.addActionListener(e -> {
            timer.stop();
            running = false;
            startTime = 0;
            timeLabel.setText("00:00:00.000");
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Stopwatch());
    }
}