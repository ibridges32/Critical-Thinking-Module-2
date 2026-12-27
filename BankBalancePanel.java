/*
 * CSC372 Programming II - Module 2 Critical Thinking
 * JPanel that displays a bank balance and lets the user
 * deposit money, withdraw money, and exit the program.
 * The panel implements ActionListener so it can respond
 * when any of its buttons are clicked.
 */
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class BankBalancePanel extends JPanel implements ActionListener {
    private final BankAccount account;
    private final JLabel balanceLabel;
    private final JLabel messageLabel;
    private final JTextField amountField;
    private final JButton showBalanceButton;
    private final JButton depositButton;
    private final JButton withdrawButton;
    private final JButton exitButton;

    /* Builds the panel around the given bank account. */
    public BankBalancePanel(BankAccount account) {
        this.account = account;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));

        JLabel titleLabel = new JLabel("Bank Balance", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        add(titleLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(3, 1, 8, 8));

        balanceLabel = new JLabel("Click Show Balance to see your balance.",
                SwingConstants.CENTER);
        balanceLabel.setFont(new Font("SansSerif", Font.PLAIN, 17));
        centerPanel.add(balanceLabel);

        JPanel amountPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        amountPanel.add(new JLabel("Amount: $"));
        amountField = new JTextField(12);
        amountPanel.add(amountField);
        centerPanel.add(amountPanel);

        messageLabel = new JLabel("Enter an amount, then choose Deposit or Withdraw.",
                SwingConstants.CENTER);
        centerPanel.add(messageLabel);
        add(centerPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 8, 8));
        showBalanceButton = new JButton("Show Balance");
        depositButton = new JButton("Deposit");
        withdrawButton = new JButton("Withdraw");
        exitButton = new JButton("Exit");

        showBalanceButton.addActionListener(this);
        depositButton.addActionListener(this);
        withdrawButton.addActionListener(this);
        exitButton.addActionListener(this);

        buttonPanel.add(showBalanceButton);
        buttonPanel.add(depositButton);
        buttonPanel.add(withdrawButton);
        buttonPanel.add(exitButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    /* Responds to button clicks. */
    @Override
    public void actionPerformed(ActionEvent event) {
        Object source = event.getSource();

        if (source == showBalanceButton) {
            showBalance();
        } else if (source == depositButton) {
            handleDeposit();
        } else if (source == withdrawButton) {
            handleWithdraw();
        } else if (source == exitButton) {
            handleExit();
        }
    }

    /* Displays the current balance in the panel. */
    private void showBalance() {
        balanceLabel.setText(String.format("Current balance: $%.2f",
                account.getBalance()));
        messageLabel.setText("Balance updated.");
    }

    /* Reads the amount field and attempts a deposit. */
    private void handleDeposit() {
        Double amount = readAmount();
        if (amount == null) {
            return;
        }
        if (account.deposit(amount)) {
            amountField.setText("");
            showBalance();
            messageLabel.setText(String.format("Deposited $%.2f.", amount));
        } else {
            messageLabel.setText("Deposit amount must be greater than zero.");
        }
    }

    /* Reads the amount field and attempts a withdrawal. */
    private void handleWithdraw() {
        Double amount = readAmount();
        if (amount == null) {
            return;
        }
        if (account.withdraw(amount)) {
            amountField.setText("");
            showBalance();
            messageLabel.setText(String.format("Withdrew $%.2f.", amount));
        } else if (amount <= 0) {
            messageLabel.setText("Withdrawal amount must be greater than zero.");
        } else {
            messageLabel.setText("Insufficient funds. Withdrawal was not made.");
        }
    }

    /*
     * Shows the remaining balance before the program exits.
     * The message stays in the panel as well as in the dialog
     * so the final balance is clear to the user.
     */
    private void handleExit() {
        String remaining = String.format("Remaining balance: $%.2f",
                account.getBalance());
        balanceLabel.setText(remaining);
        messageLabel.setText("Thank you. The program will now exit.");
        JOptionPane.showMessageDialog(this,
                remaining + "\nThank you for banking with us.",
                "Remaining Balance",
                JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }

    /*
     * Converts the text in the amount field to a number.
     * Returns null and shows a message when the entry is
     * blank or is not a valid number.
     */
    private Double readAmount() {
        String text = amountField.getText().trim();
        if (text.isEmpty()) {
            messageLabel.setText("Please enter an amount first.");
            return null;
        }
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException ex) {
            messageLabel.setText("Please enter a valid number, such as 25.50.");
            return null;
        }
    }
}
