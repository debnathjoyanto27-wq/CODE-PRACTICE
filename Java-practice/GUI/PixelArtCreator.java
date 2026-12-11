import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PixelArtCreator extends JFrame {
    private Color currentColor = Color.BLACK;
    private JPanel[][] pixels = new JPanel[20][20];

    public PixelArtCreator() {
        setTitle("Pixel Art Creator");
        setSize(600, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // কালার প্যালেট
        JPanel palette = new JPanel();
        Color[] colors = {Color.BLACK, Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW, Color.ORANGE, Color.PINK, Color.CYAN, Color.WHITE};
        for (Color c : colors) {
            JButton colorBtn = new JButton();
            colorBtn.setBackground(c);
            colorBtn.setPreferredSize(new Dimension(40, 40));
            colorBtn.addActionListener(e -> currentColor = c);
            palette.add(colorBtn);
        }
        add(palette, BorderLayout.NORTH);

        // পিক্সেল গ্রিড
        JPanel grid = new JPanel(new GridLayout(20, 20));
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                JPanel pixel = new JPanel();
                pixel.setBackground(Color.WHITE);
                pixel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
                pixel.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mousePressed(MouseEvent e) {
                        pixel.setBackground(currentColor);
                    }
                });
                pixels[i][j] = pixel;
                grid.add(pixel);
            }
        }
        add(grid, BorderLayout.CENTER);

        // ক্লিয়ার বাটন
        JButton clearBtn = new JButton("Clear Canvas");
        clearBtn.addActionListener(e -> {
            for (int i = 0; i < 20; i++) {
                for (int j = 0; j < 20; j++) {
                    pixels[i][j].setBackground(Color.WHITE);
                }
            }
        });
        add(clearBtn, BorderLayout.SOUTH);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PixelArtCreator());
    }
}