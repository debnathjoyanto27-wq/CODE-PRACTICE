import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class PingPongGame extends JPanel implements ActionListener, KeyListener {
    private final int WIDTH = 600;
    private final int HEIGHT = 400;
    private final int PADDLE_WIDTH = 100;
    private final int PADDLE_HEIGHT = 15;
    private final int BALL_DIAMETER = 20;
    private final int BALL_SPEED = 3;

    private int paddleX = (WIDTH - PADDLE_WIDTH) / 2;
    private int ballX = WIDTH / 2 - BALL_DIAMETER / 2;
    private int ballY = HEIGHT / 2 - BALL_DIAMETER / 2;
    private int ballXDir = 1;
    private int ballYDir = 1;
    private int score = 0;
    private boolean gameOver = false;

    private Timer timer;
    private Random random;

    public PingPongGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        random = new Random();
        timer = new Timer(10, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (gameOver) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Game Over", WIDTH / 2 - 120, HEIGHT / 2 - 20);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Score: " + score, WIDTH / 2 - 50, HEIGHT / 2 + 20);
            g.drawString("Press Space to Restart", WIDTH / 2 - 130, HEIGHT / 2 + 60);
        } else {
            // প্যাডেল আঁকা
            g.setColor(Color.WHITE);
            g.fillRect(paddleX, HEIGHT - PADDLE_HEIGHT - 10, PADDLE_WIDTH, PADDLE_HEIGHT);

            // বল আঁকা
            g.setColor(Color.YELLOW);
            g.fillOval(ballX, ballY, BALL_DIAMETER, BALL_DIAMETER);

            // স্কোর দেখানো
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Score: " + score, 10, 30);
        }
        Toolkit.getDefaultToolkit().sync();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            moveBall();
            checkCollisions();
        }
        repaint();
    }

    private void moveBall() {
        ballX += BALL_SPEED * ballXDir;
        ballY += BALL_SPEED * ballYDir;
    }

    private void checkCollisions() {
        // বাম বা ডান দেয়ালে ধাক্কা
        if (ballX <= 0 || ballX >= WIDTH - BALL_DIAMETER) {
            ballXDir = -ballXDir;
        }
        // উপরে ধাক্কা
        if (ballY <= 0) {
            ballYDir = -ballYDir;
        }
        // প্যাডেলে ধাক্কা
        if (ballY >= HEIGHT - PADDLE_HEIGHT - BALL_DIAMETER - 10 && 
            ballX >= paddleX && ballX <= paddleX + PADDLE_WIDTH) {
            ballYDir = -ballYDir;
            score++;
            // বলের গতি সামান্য বাড়ানো
            if (random.nextBoolean()) ballXDir = -ballXDir;
        }
        // নিচে পড়ে গেলে
        if (ballY >= HEIGHT) {
            gameOver = true;
            timer.stop();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) {
            if (paddleX > 0) paddleX -= 20;
        } else if (key == KeyEvent.VK_RIGHT) {
            if (paddleX < WIDTH - PADDLE_WIDTH) paddleX += 20;
        } else if (key == KeyEvent.VK_SPACE) {
            if (gameOver) {
                restartGame();
            }
        }
    }

    private void restartGame() {
        paddleX = (WIDTH - PADDLE_WIDTH) / 2;
        ballX = WIDTH / 2 - BALL_DIAMETER / 2;
        ballY = HEIGHT / 2 - BALL_DIAMETER / 2;
        ballXDir = 1;
        ballYDir = 1;
        score = 0;
        gameOver = false;
        timer.start();
    }

    @Override
    public void keyTyped(KeyEvent e) {}
    @Override
    public void keyReleased(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ping Pong Game");
        PingPongGame game = new PingPongGame();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}