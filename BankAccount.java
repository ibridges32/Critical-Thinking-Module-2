/*
 * CSC372 Programming II - Module 2 Critical Thinking
 * Represents a bank account with a balance that can be
 * changed through deposits and withdrawals.
 */
public class BankAccount {
    private double balance;

    /* Creates an account with the given starting balance. */
    public BankAccount(double startingBalance) {
        if (startingBalance < 0) {
            throw new IllegalArgumentException(
                    "Starting balance cannot be negative.");
        }
        this.balance = startingBalance;
    }

    /* Returns the current balance. */
    public double getBalance() {
        return balance;
    }

    /*
     * Adds a positive amount to the balance.
     * Returns true when the deposit is accepted.
     */
    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    /*
     * Subtracts a positive amount when enough money is available.
     * Returns true when the withdrawal is accepted. An amount
     * larger than the balance is rejected so the account does
     * not go below zero.
     */
    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }
}
