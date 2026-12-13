import gui.PrescriptionFrame;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PrescriptionFrame().setVisible(true);
        });
    }
}