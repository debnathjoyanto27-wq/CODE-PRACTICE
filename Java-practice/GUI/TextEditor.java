import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TextEditor extends JFrame {
    private JTextArea textArea;
    private JComboBox<String> fontSelector;
    private JComboBox<String> sizeSelector;
    private JComboBox<String> colorSelector;

    public TextEditor() {
        setTitle("Text Editor");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        textArea = new JTextArea();
        textArea.setFont(new Font("Arial", Font.PLAIN, 16));
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        // টুলবার
        JPanel toolbar = new JPanel();

        String[] fonts = {"Arial", "Serif", "Monospaced", "SansSerif"};
        fontSelector = new JComboBox<>(fonts);
        toolbar.add(new JLabel("Font:"));
        toolbar.add(fontSelector);

        String[] sizes = {"12", "14", "16", "18", "20", "24", "30", "36"};
        sizeSelector = new JComboBox<>(sizes);
        sizeSelector.setSelectedItem("16");
        toolbar.add(new JLabel("Size:"));
        toolbar.add(sizeSelector);

        String[] colors = {"Black", "Red", "Blue", "Green", "Orange"};
        colorSelector = new JComboBox<>(colors);
        toolbar.add(new JLabel("Color:"));
        toolbar.add(colorSelector);

        add(toolbar, BorderLayout.NORTH);

        // লিসেনার
        ActionListener updateStyle = e -> {
            String font = (String) fontSelector.getSelectedItem();
            int size = Integer.parseInt((String) sizeSelector.getSelectedItem());
            String color = (String) colorSelector.getSelectedItem();
            
            Color c;
            switch (color) {
                case "Red": c = Color.RED; break;
                case "Blue": c = Color.BLUE; break;
                case "Green": c = Color.GREEN; break;
                case "Orange": c = Color.ORANGE; break;
                default: c = Color.BLACK;
            }
            
            textArea.setFont(new Font(font, Font.PLAIN, size));
            textArea.setForeground(c);
        };

        fontSelector.addActionListener(updateStyle);
        sizeSelector.addActionListener(updateStyle);
        colorSelector.addActionListener(updateStyle);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TextEditor());
    }
}