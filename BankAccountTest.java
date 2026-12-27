/*
 * CSC372 Programming II - Module 2 Critical Thinking
 * Console test cases for the BankAccount class. These checks
 * cover a normal deposit, a normal withdrawal, invalid
 * amounts, and an overdraft attempt.
 */
public class BankAccountTest {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(500.00);
        int passed = 0;
        int total = 0;

        total++;
        passed += check("Starting balance is $500.00",
                account.getBalance() == 500.00);

        total++;
        boolean deposited = account.deposit(125.50);
        passed += check("Deposit $125.50 accepted, balance $625.50",
                deposited && account.getBalance() == 625.50);

        total++;
        boolean withdrew = account.withdraw(75.25);
        passed += check("Withdraw $75.25 accepted, balance $550.25",
                withdrew && account.getBalance() == 550.25);

        total++;
        boolean zeroDeposit = account.deposit(0);
        passed += check("Deposit $0 rejected, balance unchanged",
                !zeroDeposit && account.getBalance() == 550.25);

        total++;
        boolean negativeWithdraw = account.withdraw(-20.00);
        passed += check("Withdraw -$20.00 rejected, balance unchanged",
                !negativeWithdraw && account.getBalance() == 550.25);

        total++;
        boolean overdraft = account.withdraw(1000.00);
        passed += check("Withdraw $1,000.00 overdraft rejected, balance unchanged",
                !overdraft && account.getBalance() == 550.25);

        total++;
        boolean exactWithdraw = account.withdraw(550.25);
        passed += check("Withdraw exact balance accepted, balance $0.00",
                exactWithdraw && account.getBalance() == 0.00);

        System.out.printf("%n%d of %d tests passed.%n", passed, total);
        if (passed != total) {
            System.exit(1);
        }
    }

    /* Prints one test result and returns 1 for a pass, 0 for a fail. */
    private static int check(String name, boolean condition) {
        System.out.println((condition ? "PASS: " : "FAIL: ") + name);
        return condition ? 1 : 0;
    }
}
