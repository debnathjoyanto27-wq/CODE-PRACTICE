import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimpleQuiz extends JFrame implements ActionListener {
    private JLabel questionLabel;
    private JRadioButton[] options;
    private ButtonGroup group;
    private JButton nextBtn;
    private int currentQuestion = 0;
    private int score = 0;

    private String[] questions = {
        "What is the capital of France?",
        "Which language is used for Android development?",
        "What is 5 + 7?",
        "Which planet is known as the Red Planet?"
    };

    private String[][] choices = {
        {"Berlin", "Paris", "Madrid", "Rome"},
        {"Python", "Java", "C++", "Swift"},
        {"10", "11", "12", "13"},
        {"Venus", "Mars", "Jupiter", "Saturn"}
    };

    private int[] correctAnswers = {1, 1, 2, 1}; // 0-based index

    public SimpleQuiz() {
        setTitle("Simple Quiz App");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        questionLabel = new JLabel("", SwingConstants.CENTER);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(questionLabel, BorderLayout.NORTH);

        JPanel optionsPanel = new JPanel();
        optionsPanel.setLayout(new GridLayout(4, 1, 5, 5));
        options = new JRadioButton[4];
        group = new ButtonGroup();
        for (int i = 0; i < 4; i++) {
            options[i] = new JRadioButton();
            options[i].setFont(new Font("Arial", Font.PLAIN, 14));
            group.add(options[i]);
            optionsPanel.add(options[i]);
        }
        add(optionsPanel, BorderLayout.CENTER);

        nextBtn = new JButton("Next");
        nextBtn.addActionListener(this);
        add(nextBtn, BorderLayout.SOUTH);

        loadQuestion();
        setVisible(true);
    }

    private void loadQuestion() {
        if (currentQuestion < questions.length) {
            questionLabel.setText("Q" + (currentQuestion + 1) + ": " + questions[currentQuestion]);
            for (int i = 0; i < 4; i++) {
                options[i].setText(choices[currentQuestion][i]);
            }
            group.clearSelection();
        } else {
            JOptionPane.showMessageDialog(this, "Quiz Over!\nYour Score: " + score + "/" + questions.length);
            System.exit(0);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int selected = -1;
        for (int i = 0; i < 4; i++) {
            if (options[i].isSelected()) {
                selected = i;
                break;
            }
        }
        if (selected == -1) {
            JOptionPane.showMessageDialog(this, "Please select an answer!");
            return;
        }
        if (selected == correctAnswers[currentQuestion]) {
            score++;
        }
        currentQuestion++;
        loadQuestion();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SimpleQuiz());
    }
}