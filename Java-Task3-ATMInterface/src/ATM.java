import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Scanner;

/**
 * Console ATM interface handling authentication and menu-driven banking operations.
 */
public class ATM {
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    private final Bank bank;
    private final Scanner scanner;

    public ATM(Bank bank, Scanner scanner) {
        this.bank = bank;
        this.scanner = scanner;
    }

    public void start() {
        System.out.println("=========================================");
        System.out.println("          WELCOME TO THE ATM");
        System.out.println("=========================================");

        Account activeAccount = authenticateUser();
        if (activeAccount == null) {
            System.out.println("\nToo many failed login attempts. Access locked for security.");
            return;
        }

        System.out.printf(
                "%nLogin successful! Welcome, %s (%s).%n",
                activeAccount.getAccountHolderName(),
                activeAccount.getAccountId());

        runMenu(activeAccount);
    }

    private Account authenticateUser() {
        int attempts = 0;
        while (attempts < MAX_LOGIN_ATTEMPTS) {
            System.out.print("\nEnter User ID: ");
            String userId = scanner.nextLine().trim();

            System.out.print("Enter PIN: ");
            String pin = scanner.nextLine().trim();

            Account account = bank.authenticate(userId, pin);
            if (account != null) {
                return account;
            }

            attempts++;
            int remaining = MAX_LOGIN_ATTEMPTS - attempts;
            if (remaining > 0) {
                System.out.printf("Invalid User ID or PIN. %d attempt(s) remaining.%n", remaining);
            }
        }
        return null;
    }

    private void runMenu(Account account) {
        boolean running = true;
        while (running) {
            System.out.println("\n-----------------------------------------");
            System.out.println("Current Balance: " + account.getBalance().toPlainString());
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.print("Select an option (1-5): ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    showTransactionHistory(account);
                    break;
                case "2":
                    handleWithdraw(account);
                    break;
                case "3":
                    handleDeposit(account);
                    break;
                case "4":
                    handleTransfer(account);
                    break;
                case "5":
                    System.out.println("\nThank you for using the ATM. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose a number between 1 and 5.");
            }
        }
    }

    private void showTransactionHistory(Account account) {
        List<Transaction> history = account.getTransactions();
        System.out.println("\n=== Transaction History (" + account.getAccountId() + ") ===");
        if (history.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        for (Transaction tx : history) {
            System.out.println(tx);
        }
    }

    private void handleWithdraw(Account account) {
        BigDecimal amount = readPositiveAmount("Enter withdrawal amount: ");
        if (amount == null) {
            return;
        }
        if (account.withdraw(amount)) {
            System.out.println("Withdrawal successful. New balance: " + account.getBalance().toPlainString());
        } else {
            System.out.println("Insufficient balance. Current balance: " + account.getBalance().toPlainString());
        }
    }

    private void handleDeposit(Account account) {
        BigDecimal amount = readPositiveAmount("Enter deposit amount: ");
        if (amount == null) {
            return;
        }
        account.deposit(amount);
        System.out.println("Deposit successful. New balance: " + account.getBalance().toPlainString());
    }

    private void handleTransfer(Account account) {
        System.out.print("Enter recipient User ID: ");
        String recipientId = scanner.nextLine().trim();

        BigDecimal amount = readPositiveAmount("Enter transfer amount: ");
        if (amount == null) {
            return;
        }

        String error = bank.transfer(account, recipientId, amount);
        if (error == null) {
            System.out.println("Transfer successful! New balance: " + account.getBalance().toPlainString());
        } else {
            System.out.println("Transfer failed: " + error);
        }
    }

    private BigDecimal readPositiveAmount(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        BigDecimal amount;
        try {
            amount = new BigDecimal(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount! Please enter a valid numeric value.");
            return null;
        }

        amount = amount.setScale(2, RoundingMode.HALF_UP);
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Amount must be greater than zero.");
            return null;
        }
        return amount;
    }
}
