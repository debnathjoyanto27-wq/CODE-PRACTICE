import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashSet;
import java.util.Random;

public class HangmanGame extends JFrame implements ActionListener {
    private String[] words = {"JAVA", "PYTHON", "COMPUTER", "PROGRAMMING", "DEVELOPER", "KEYBOARD"};
    private String wordToGuess;
    private StringBuilder guessedWord;
    private HashSet<Character> guessedLetters;
    private int wrongGuesses = 0;
    private final int MAX_WRONG = 6;
    private JLabel wordLabel, guessesLeftLabel, statusLabel;
    private JPanel lettersPanel;

    public HangmanGame() {
        setTitle("Hangman Game");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ওয়ার্ড সিলেক্ট
        Random random = new Random();
        wordToGuess = words[random.nextInt(words.length)];
        guessedWord = new StringBuilder();
        for (int i = 0; i < wordToGuess.length(); i++) {
            guessedWord.append("_");
        }
        guessedLetters = new HashSet<>();

        // উপরের প্যানেল
        JPanel topPanel = new JPanel(new GridLayout(3, 1));
        wordLabel = new JLabel(guessedWord.toString(), SwingConstants.CENTER);
        wordLabel.setFont(new Font("Monospaced", Font.BOLD, 30));
        
        guessesLeftLabel = new JLabel("Wrong Guesses Left: " + (MAX_WRONG - wrongGuesses), SwingConstants.CENTER);
        guessesLeftLabel.setFont(new Font("Arial", Font.BOLD, 16));
        
        statusLabel = new JLabel("Guess a letter!", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.ITALIC, 18));
        statusLabel.setForeground(Color.BLUE);

        topPanel.add(wordLabel);
        topPanel.add(guessesLeftLabel);
        topPanel.add(statusLabel);
        add(topPanel, BorderLayout.NORTH);

        // কিবোর্ড প্যানেল
        lettersPanel = new JPanel(new GridLayout(2, 13, 2, 2));
        for (char c = 'A'; c <= 'Z'; c++) {
            JButton btn = new JButton(String.valueOf(c));
            btn.setFont(new Font("Arial", Font.BOLD, 14));
            btn.addActionListener(this);
            lettersPanel.add(btn);
        }
        add(lettersPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton clicked = (JButton) e.getSource();
        char letter = clicked.getText().charAt(0);
        clicked.setEnabled(false); // বাটন ডিজেবল

        if (guessedLetters.contains(letter)) return;
        guessedLetters.add(letter);

        if (wordToGuess.contains(String.valueOf(letter))) {
            // সঠিক অনুমান
            for (int i = 0; i < wordToGuess.length(); i++) {
                if (wordToGuess.charAt(i) == letter) {
                    guessedWord.setCharAt(i, letter);
                }
            }
            wordLabel.setText(guessedWord.toString());
            
            if (!guessedWord.toString().contains("_")) {
                statusLabel.setText("You Won! 🎉");
                disableAllButtons();
            }
        } else {
            // ভুল অনুমান
            wrongGuesses++;
            guessesLeftLabel.setText("Wrong Guesses Left: " + (MAX_WRONG - wrongGuesses));
            if (wrongGuesses >= MAX_WRONG) {
                statusLabel.setText("Game Over! Word was: " + wordToGuess);
                disableAllButtons();
            }
        }
    }

    private void disableAllButtons() {
        for (Component comp : lettersPanel.getComponents()) {
            comp.setEnabled(false);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HangmanGame());
    }
}