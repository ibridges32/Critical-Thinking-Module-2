/*
 * CSC372 Programming II - Module 2 Critical Thinking
 * Main class. Creates the frame, places the bank balance
 * panel inside it, and displays the window.
 */
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class BankBalanceApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BankAccount account = new BankAccount(500.00);
            BankBalancePanel panel = new BankBalancePanel(account);

            JFrame frame = new JFrame("Bank Balance");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(panel);
            frame.setSize(640, 340);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
