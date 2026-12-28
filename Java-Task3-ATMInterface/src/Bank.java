import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

/**
 * Manages sample accounts, authentication, and inter-account transfers in memory.
 */
public class Bank {
    private final Map<String, Account> accounts;

    public Bank() {
        this.accounts = new HashMap<>();
        seedSampleAccounts();
    }

    private void seedSampleAccounts() {
        accounts.put("user101", new Account("user101", "1234", "Alice Sharma", new BigDecimal("5000.00")));
        accounts.put("user102", new Account("user102", "5678", "Bob Verma", new BigDecimal("2500.00")));
        accounts.put("user103", new Account("user103", "9012", "Charlie Khan", new BigDecimal("10000.00")));
    }

    public Account authenticate(String userId, String pin) {
        if (userId == null || pin == null) {
            return null;
        }
        Account account = accounts.get(userId);
        if (account != null && account.verifyPin(pin)) {
            return account;
        }
        return null;
    }

    public Account findAccount(String userId) {
        if (userId == null) {
            return null;
        }
        return accounts.get(userId);
    }

    /**
     * Transfers money from sender to recipient.
     *
     * @return null if successful, or an error message describing why the transfer failed.
     */
    public String transfer(Account sender, String recipientId, BigDecimal amount) {
        if (amount == null) {
            return "Transfer amount must be greater than zero.";
        }
        BigDecimal normalized = amount.setScale(2, RoundingMode.HALF_UP);
        if (normalized.compareTo(BigDecimal.ZERO) <= 0) {
            return "Transfer amount must be greater than zero.";
        }
        if (recipientId == null || recipientId.isEmpty()) {
            return "Recipient ID cannot be empty.";
        }
        if (sender.getAccountId().equals(recipientId)) {
            return "Cannot transfer money to your own account.";
        }

        Account recipient = findAccount(recipientId);
        if (recipient == null) {
            return "Recipient account not found: " + recipientId;
        }

        if (!sender.transferOut(normalized, recipientId)) {
            return "Insufficient balance for transfer. Current balance: " + sender.getBalance().toPlainString();
        }

        recipient.transferIn(normalized, sender.getAccountId());
        return null;
    }
}
