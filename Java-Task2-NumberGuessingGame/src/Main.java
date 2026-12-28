import java.util.Scanner;

/**
 * Entry point for the Number Guessing Game application.
 */
public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            NumberGuessingGame game = new NumberGuessingGame(scanner);
            game.start();
        }
    }
}
