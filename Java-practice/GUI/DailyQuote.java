import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.Random;

public class DailyQuote extends JFrame {
    private JLabel quoteLabel, authorLabel;

    public DailyQuote() {
        setTitle("Daily Motivation Quote");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(240, 248, 255));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        quoteLabel = new JLabel("<html><div style='text-align: center; width: 400px;'>Quote will appear here</div></html>");
        quoteLabel.setFont(new Font("Serif", Font.ITALIC, 20));
        quoteLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        authorLabel = new JLabel("- Author");
        authorLabel.setFont(new Font("Arial", Font.BOLD, 14));
        authorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        authorLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        panel.add(quoteLabel);
        panel.add(authorLabel);
        add(panel, BorderLayout.CENTER);

        JButton nextBtn = new JButton("Get Another Quote");
        nextBtn.addActionListener(e -> generateQuote(true)); // বাটন চাপলে র‍্যান্ডম উক্তি
        add(nextBtn, BorderLayout.SOUTH);

        generateQuote(false); // অ্যাপ চালু হলে তারিখ অনুযায়ী উক্তি
        setVisible(true);
    }

    // প্যারামিটার সহ মেথড
    private void generateQuote(boolean isRandom) {
        String[] quotes = {
            "The only way to do great work is to love what you do.",
            "Success is not final, failure is not fatal: It is the courage to continue that counts.",
            "Believe you can and you're halfway there.",
            "Your time is limited, don't waste it living someone else's life.",
            "The future belongs to those who believe in the beauty of their dreams.",
            "It does not matter how slowly you go as long as you do not stop.",
            "Everything you've ever wanted is on the other side of fear.",
            "Hardships often prepare ordinary people for an extraordinary destiny."
        };

        int index;
        if (isRandom) {
            index = new Random().nextInt(quotes.length);
        } else {
            int dayOfYear = LocalDate.now().getDayOfYear();
            index = dayOfYear % quotes.length;
        }

        quoteLabel.setText("<html><div style='text-align: center; width: 400px;'>\"" + quotes[index] + "\"</div></html>");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DailyQuote());
    }
}