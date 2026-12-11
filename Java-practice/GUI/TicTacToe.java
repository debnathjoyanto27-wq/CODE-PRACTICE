import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToe extends JFrame implements ActionListener {
    private JButton[] buttons = new JButton[9];
    private boolean playerXTurn = true;
    private JLabel statusLabel;

    public TicTacToe() {
        setTitle("Tic-Tac-Toe");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        statusLabel = new JLabel("Player X's Turn", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(statusLabel, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 3));

        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 60));
            buttons[i].addActionListener(this);
            panel.add(buttons[i]);
        }
        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton clicked = (JButton) e.getSource();
        if (clicked.getText().equals("")) {
            if (playerXTurn) {
                clicked.setText("X");
                statusLabel.setText("Player O's Turn");
            } else {
                clicked.setText("O");
                statusLabel.setText("Player X's Turn");
            }
            playerXTurn = !playerXTurn;
            checkWinner();
        }
    }

    private void checkWinner() {
        String[][] board = new String[3][3];
        for (int i = 0; i < 9; i++) {
            board[i / 3][i % 3] = buttons[i].getText();
        }

        // চেক করা (Rows, Columns, Diagonals)
        for (int i = 0; i < 3; i++) {
            if (!board[i][0].equals("") && board[i][0].equals(board[i][1]) && board[i][1].equals(board[i][2])) {
                showWinner(board[i][0]);
                return;
            }
            if (!board[0][i].equals("") && board[0][i].equals(board[1][i]) && board[1][i].equals(board[2][i])) {
                showWinner(board[0][i]);
                return;
            }
        }
        if (!board[0][0].equals("") && board[0][0].equals(board[1][1]) && board[1][1].equals(board[2][2])) {
            showWinner(board[0][0]);
            return;
        }
        if (!board[0][2].equals("") && board[0][2].equals(board[1][1]) && board[1][1].equals(board[2][0])) {
            showWinner(board[0][2]);
            return;
        }

        // চেক করা ড্র হয়েছে কিনা
        boolean draw = true;
        for (JButton btn : buttons) {
            if (btn.getText().equals("")) {
                draw = false;
                break;
            }
        }
        if (draw) {
            statusLabel.setText("It's a Draw!");
        }
    }

    private void showWinner(String winner) {
        statusLabel.setText("Player " + winner + " Wins!");
        JOptionPane.showMessageDialog(this, "Player " + winner + " Wins!");
        resetGame();
    }

    private void resetGame() {
        for (JButton btn : buttons) {
            btn.setText("");
        }
        playerXTurn = true;
        statusLabel.setText("Player X's Turn");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TicTacToe());
    }
}