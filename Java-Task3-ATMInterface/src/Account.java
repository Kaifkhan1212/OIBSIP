import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a bank account with balance and in-memory transaction history.
 */
public class Account {
    private final String accountId;
    private final String pin;
    private final String accountHolderName;
    private BigDecimal balance;
    private final ArrayList<Transaction> transactions;
    private int transactionCounter;

    public Account(String accountId, String pin, String accountHolderName, BigDecimal initialBalance) {
        this.accountId = accountId;
        this.pin = pin;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance.setScale(2, RoundingMode.HALF_UP);
        this.transactions = new ArrayList<>();
        this.transactionCounter = 1000;
    }

    public String getAccountId() {
        return accountId;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    public boolean verifyPin(String inputPin) {
        return pin.equals(inputPin);
    }

    public void deposit(BigDecimal amount) {
        BigDecimal normalized = normalizeAmount(amount);
        if (normalized == null || normalized.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }
        balance = balance.add(normalized).setScale(2, RoundingMode.HALF_UP);
        recordTransaction("DEPOSIT", normalized, "Cash deposit");
    }

    public boolean withdraw(BigDecimal amount) {
        BigDecimal normalized = normalizeAmount(amount);
        if (normalized == null || normalized.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }
        if (balance.compareTo(normalized) < 0) {
            return false;
        }
        balance = balance.subtract(normalized).setScale(2, RoundingMode.HALF_UP);
        recordTransaction("WITHDRAW", normalized, "Cash withdrawal");
        return true;
    }

    public boolean transferOut(BigDecimal amount, String recipientId) {
        BigDecimal normalized = normalizeAmount(amount);
        if (normalized == null || normalized.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }
        if (balance.compareTo(normalized) < 0) {
            return false;
        }
        balance = balance.subtract(normalized).setScale(2, RoundingMode.HALF_UP);
        recordTransaction("TRANSFER_OUT", normalized, "Transferred to " + recipientId);
        return true;
    }

    public void transferIn(BigDecimal amount, String senderId) {
        BigDecimal normalized = normalizeAmount(amount);
        if (normalized == null || normalized.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Transfer amount must be greater than zero.");
        }
        balance = balance.add(normalized).setScale(2, RoundingMode.HALF_UP);
        recordTransaction("TRANSFER_IN", normalized, "Received from " + senderId);
    }

    private BigDecimal normalizeAmount(BigDecimal amount) {
        return amount == null ? null : amount.setScale(2, RoundingMode.HALF_UP);
    }

    private void recordTransaction(String type, BigDecimal amount, String description) {
        transactionCounter++;
        String txId = "TXN-" + transactionCounter;
        transactions.add(new Transaction(txId, type, amount, balance, description));
    }
}
