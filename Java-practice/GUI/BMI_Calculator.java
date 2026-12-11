import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BMI_Calculator extends JFrame {
    private JTextField heightField, weightField;
    private JLabel resultLabel;

    public BMI_Calculator() {
        setTitle("BMI Calculator");
        setSize(350, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("Height (in meters):"));
        heightField = new JTextField();
        add(heightField);

        add(new JLabel("Weight (in kg):"));
        weightField = new JTextField();
        add(weightField);

        JButton calculateBtn = new JButton("Calculate BMI");
        add(new JLabel(""));
        add(calculateBtn);

        resultLabel = new JLabel("Result: ", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(resultLabel);
        
        JButton clearBtn = new JButton("Clear");
        add(clearBtn);
        
        // অ্যাকশন লিসেনার
        calculateBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double height = Double.parseDouble(heightField.getText());
                    double weight = Double.parseDouble(weightField.getText());
                    
                    if (height <= 0 || weight <= 0) {
                        resultLabel.setText("Height and weight must be positive.");
                        return;
                    }
                    
                    double bmi = weight / (height * height);
                    String category;
                    
                    if (bmi < 18.5) category = "Underweight";
                    else if (bmi < 24.9) category = "Normal weight";
                    else if (bmi < 29.9) category = "Overweight";
                    else category = "Obesity";
                    
                    resultLabel.setText(String.format("BMI: %.2f (%s)", bmi, category));
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Please enter valid numbers.");
                }
            }
        });
        
        clearBtn.addActionListener(e -> {
            heightField.setText("");
            weightField.setText("");
            resultLabel.setText("Result: ");
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BMI_Calculator());
    }
}