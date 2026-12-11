import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class PaintApp extends JFrame {
    private JPanel canvas;
    private Color currentColor = Color.BLACK;
    private ArrayList<Point> points = new ArrayList<>();

    public PaintApp() {
        setTitle("Paint App");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // টুলবার তৈরি
        JPanel toolbar = new JPanel();
        JButton blackBtn = new JButton("Black");
        JButton redBtn = new JButton("Red");
        JButton blueBtn = new JButton("Blue");
        JButton clearBtn = new JButton("Clear");

        blackBtn.addActionListener(e -> currentColor = Color.BLACK);
        redBtn.addActionListener(e -> currentColor = Color.RED);
        blueBtn.addActionListener(e -> currentColor = Color.BLUE);
        clearBtn.addActionListener(e -> {
            points.clear();
            canvas.repaint();
        });

        toolbar.add(blackBtn);
        toolbar.add(redBtn);
        toolbar.add(blueBtn);
        toolbar.add(clearBtn);
        add(toolbar, BorderLayout.NORTH);

        // ক্যানভাস প্যানেল তৈরি
        canvas = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(currentColor);
                for (Point p : points) {
                    g.fillOval(p.x, p.y, 5, 5); // ব্রাশ সাইজ ৫ পিক্সেল
                }
            }
        };
        canvas.setBackground(Color.WHITE);

        // মাউস লিসেনার
        canvas.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                points.add(new Point(e.getX(), e.getY()));
                canvas.repaint();
            }
        });

        add(canvas, BorderLayout.CENTER);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PaintApp());
    }
}