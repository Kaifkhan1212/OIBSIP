import java.util.Scanner;

/**
 * Entry point for the console-based ATM Interface application.
 */
public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        try (Scanner scanner = new Scanner(System.in)) {
            ATM atm = new ATM(bank, scanner);
            atm.start();
        }
    }
}
