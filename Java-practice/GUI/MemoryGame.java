import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;

public class MemoryGame extends JFrame implements ActionListener {
    private JButton[] buttons = new JButton[16];
    private String[] values = {"A", "A", "B", "B", "C", "C", "D", "D", "E", "E", "F", "F", "G", "G", "H", "H"};
    private JButton firstClicked, secondClicked;
    private int matchesFound = 0;
    private int attempts = 0;
    private JLabel scoreLabel;
    private boolean lock = false;

    public MemoryGame() {
        setTitle("Memory Match Game");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        scoreLabel = new JLabel("Matches: 0 | Attempts: 0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 16));
        topPanel.add(scoreLabel);
        add(topPanel, BorderLayout.NORTH);

        JPanel gridPanel = new JPanel(new GridLayout(4, 4, 5, 5));
        gridPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // শাফল করা
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, values);
        Collections.shuffle(list);

        for (int i = 0; i < 16; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 30));
            buttons[i].addActionListener(this);
            gridPanel.add(buttons[i]);
        }
        
        // মানগুলো আলাদা অ্যারেতে রেখে দেওয়া
        for (int i = 0; i < 16; i++) {
            buttons[i].setActionCommand(list.get(i));
        }

        add(gridPanel, BorderLayout.CENTER);

        // রিস্টার্ট বাটন
        JButton restartBtn = new JButton("Restart Game");
        restartBtn.addActionListener(e -> {
            dispose();
            new MemoryGame();
        });
        add(restartBtn, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (lock) return;
        JButton clicked = (JButton) e.getSource();

        if (clicked.getText().equals("") && clicked != firstClicked) {
            clicked.setText(clicked.getActionCommand());
            
            if (firstClicked == null) {
                firstClicked = clicked;
            } else {
                secondClicked = clicked;
                attempts++;
                scoreLabel.setText("Matches: " + matchesFound + " | Attempts: " + attempts);

                if (firstClicked.getActionCommand().equals(secondClicked.getActionCommand())) {
                    // মিলে গেছে
                    matchesFound++;
                    scoreLabel.setText("Matches: " + matchesFound + " | Attempts: " + attempts);
                    firstClicked.setEnabled(false);
                    secondClicked.setEnabled(false);
                    firstClicked = null;
                    secondClicked = null;

                    if (matchesFound == 8) {
                        JOptionPane.showMessageDialog(this, "Congratulations! You won in " + attempts + " attempts!");
                    }
                } else {
                    // মেলেনি, কিছুক্ষণ পর উল্টে যাবে
                    lock = true;
                    Timer timer = new Timer(800, evt -> {
                        firstClicked.setText("");
                        secondClicked.setText("");
                        firstClicked = null;
                        secondClicked = null;
                        lock = false;
                    });
                    timer.setRepeats(false);
                    timer.start();
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MemoryGame());
    }
}