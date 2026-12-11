import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UnitConverterPro extends JFrame {
    private JTextField inputField;
    private JLabel resultLabel;
    private JComboBox<String> categoryBox, fromBox, toBox;

    private String[] lengthUnits = {"Meter", "Kilometer", "Centimeter", "Mile"};
    private String[] weightUnits = {"Kilogram", "Gram", "Pound"};
    private String[] dataUnits = {"Byte", "Kilobyte", "Megabyte", "Gigabyte"};

    public UnitConverterPro() {
        setTitle("Ultimate Unit Converter");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6, 2, 10, 10));

        // ক্যাটাগরি সিলেক্ট
        add(new JLabel("Category:"));
        categoryBox = new JComboBox<>(new String[]{"Length", "Weight", "Data"});
        categoryBox.addActionListener(e -> updateUnits());
        add(categoryBox);

        // ইনপুট
        add(new JLabel("Value:"));
        inputField = new JTextField();
        add(inputField);

        // From ইউনিট
        add(new JLabel("From:"));
        fromBox = new JComboBox<>();
        add(fromBox);

        // To ইউনিট
        add(new JLabel("To:"));
        toBox = new JComboBox<>();
        add(toBox);

        // কনভার্ট বাটন
        JButton convertBtn = new JButton("Convert");
        add(new JLabel(""));
        add(convertBtn);

        // রেজাল্ট
        resultLabel = new JLabel("Result: ", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(resultLabel);
        add(new JLabel(""));

        updateUnits();

        // কনভার্ট বাটনের অ্যাকশন
        convertBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double value = Double.parseDouble(inputField.getText());
                    String category = (String) categoryBox.getSelectedItem();
                    String from = (String) fromBox.getSelectedItem();
                    String to = (String) toBox.getSelectedItem();
                    double result = 0.0;

                    if (category.equals("Length")) {
                        // সব থেকে মিটারে রূপান্তর
                        double meters = 0;
                        if (from.equals("Meter")) meters = value;
                        else if (from.equals("Kilometer")) meters = value * 1000;
                        else if (from.equals("Centimeter")) meters = value / 100;
                        else if (from.equals("Mile")) meters = value * 1609.34;

                        // মিটার থেকে কাঙ্ক্ষিত ইউনিটে
                        if (to.equals("Meter")) result = meters;
                        else if (to.equals("Kilometer")) result = meters / 1000;
                        else if (to.equals("Centimeter")) result = meters * 100;
                        else if (to.equals("Mile")) result = meters / 1609.34;

                    } else if (category.equals("Weight")) {
                        // সব থেকে কেজিতে রূপান্তর
                        double kg = 0;
                        if (from.equals("Kilogram")) kg = value;
                        else if (from.equals("Gram")) kg = value / 1000;
                        else if (from.equals("Pound")) kg = value * 0.453592;

                        if (to.equals("Kilogram")) result = kg;
                        else if (to.equals("Gram")) result = kg * 1000;
                        else if (to.equals("Pound")) result = kg / 0.453592;

                    } else if (category.equals("Data")) {
                        // সব থেকে বাইটে রূপান্তর
                        double bytes = 0;
                        if (from.equals("Byte")) bytes = value;
                        else if (from.equals("Kilobyte")) bytes = value * 1024;
                        else if (from.equals("Megabyte")) bytes = value * 1024 * 1024;
                        else if (from.equals("Gigabyte")) bytes = value * 1024 * 1024 * 1024;

                        if (to.equals("Byte")) result = bytes;
                        else if (to.equals("Kilobyte")) result = bytes / 1024;
                        else if (to.equals("Megabyte")) result = bytes / (1024 * 1024);
                        else if (to.equals("Gigabyte")) result = bytes / (1024 * 1024 * 1024);
                    }

                    resultLabel.setText(String.format("Result: %.4f %s", result, to));

                } catch (NumberFormatException ex) {
                    resultLabel.setText("Invalid input! Enter a number.");
                }
            }
        });

        setVisible(true);
    }

    private void updateUnits() {
        String category = (String) categoryBox.getSelectedItem();
        fromBox.removeAllItems();
        toBox.removeAllItems();

        String[] units;
        if (category.equals("Length")) units = lengthUnits;
        else if (category.equals("Weight")) units = weightUnits;
        else units = dataUnits;

        for (String u : units) {
            fromBox.addItem(u);
            toBox.addItem(u);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UnitConverterPro());
    }
}