import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // start the window on Swing's event thread
        SwingUtilities.invokeLater(() -> new ReservationFrame().setVisible(true));
    }
}