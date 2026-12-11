import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TemperatureConverter extends JFrame {
    private JTextField inputField;
    private JLabel resultLabel;
    private JRadioButton cToF, fToC;
    private ButtonGroup group;

    public TemperatureConverter() {
        setTitle("Temperature Converter");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 1, 10, 10));

        // ইনপুট প্যানেল
        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Enter Temperature:"));
        inputField = new JTextField(10);
        inputPanel.add(inputField);
        add(inputPanel);

        // রেডিও বাটন প্যানেল
        JPanel radioPanel = new JPanel();
        cToF = new JRadioButton("Celsius to Fahrenheit", true);
        fToC = new JRadioButton("Fahrenheit to Celsius");
        group = new ButtonGroup();
        group.add(cToF);
        group.add(fToC);
        radioPanel.add(cToF);
        radioPanel.add(fToC);
        add(radioPanel);

        // কনভার্ট বাটন
        JButton convertBtn = new JButton("Convert");
        add(convertBtn);

        // রেজাল্ট লেবেল
        resultLabel = new JLabel("Result: ", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(resultLabel);

        // বাটনে ক্লিক ইভেন্ট
        convertBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double input = Double.parseDouble(inputField.getText());
                    double result;
                    if (cToF.isSelected()) {
                        result = (input * 9 / 5) + 32;
                        resultLabel.setText(String.format("Result: %.2f °F", result));
                    } else {
                        result = (input - 32) * 5 / 9;
                        resultLabel.setText(String.format("Result: %.2f °C", result));
                    }
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Invalid input! Enter a number.");
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TemperatureConverter());
    }
}