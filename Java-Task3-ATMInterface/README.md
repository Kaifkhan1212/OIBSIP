# ATM Interface (Oasis Infobyte — Task 3)

A console-based Java 21 ATM Interface developed as part of the **Oasis Infobyte Java Development Internship (OIBSIP)**.

## Features

- User ID and PIN authentication with **access lock after 3 failed attempts**.
- Menu-driven ATM operations using `switch-case`:
  1. **Transaction History** — Displays all recorded account transactions (`ArrayList<Transaction>`).
  2. **Withdraw** — Validates positive numeric amount and sufficient balance.
  3. **Deposit** — Validates positive numeric amount and updates balance.
  4. **Transfer** — Validates recipient existence, rejects self-transfers, checks balance, and updates both accounts' balances and transaction histories.
  5. **Quit** — Exits cleanly with a goodbye message.
- Monetary calculations powered by `BigDecimal` (`RoundingMode.HALF_UP`).
- All account data and transaction history remain in memory.

## Tech Stack

- **Java 21** (Standard Library only: `java.math.BigDecimal`, `java.util.ArrayList`, `java.util.HashMap`, `java.util.Scanner`, `java.time.LocalDateTime`)
- No GUI, no database, no external libraries

## Project Structure

```text
Java-Task3-ATMInterface/
├── .gitignore
├── README.md
└── src/
    ├── ATM.java
    ├── Account.java
    ├── Bank.java
    ├── Main.java
    └── Transaction.java
```

## Sample Accounts (In-Memory)

| User ID   | PIN    | Account Holder | Initial Balance |
|-----------|--------|----------------|-----------------|
| `user101` | `1234` | Alice Sharma   | `5000.00`       |
| `user102` | `5678` | Bob Verma      | `2500.00`       |
| `user103` | `9012` | Charlie Khan   | `10000.00`      |

## How to Compile and Run

From inside `Java-Task3-ATMInterface/`:

```powershell
javac -d out src\*.java
java -cp out Main
```

## Sample Console Output

```text
=========================================
          WELCOME TO THE ATM
=========================================

Enter User ID: user101
Enter PIN: 1234

Login successful! Welcome, Alice Sharma (user101).

-----------------------------------------
Current Balance: 5000.00
1. Transaction History
2. Withdraw
3. Deposit
4. Transfer
5. Quit
Select an option (1-5): 3
Enter deposit amount: 500
Deposit successful. New balance: 5500.00
```
