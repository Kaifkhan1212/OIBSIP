import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * Core game controller for the console-based Number Guessing Game.
 */
public class NumberGuessingGame {
    private final Scanner scanner;
    private final Random random;
    private final List<RoundResult> roundHistory;

    public NumberGuessingGame(Scanner scanner) {
        this.scanner = scanner;
        this.random = new Random();
        this.roundHistory = new ArrayList<>();
    }

    /**
     * Starts the game loop and displays the final round summary upon exit.
     */
    public void start() {
        System.out.println("=========================================");
        System.out.println("    WELCOME TO NUMBER GUESSING GAME");
        System.out.println("=========================================");

        int roundNumber = 1;
        boolean playAgain;

        do {
            System.out.println("\n--- Round " + roundNumber + " ---");
            Difficulty difficulty = selectDifficulty();
            RoundResult result = playRound(roundNumber, difficulty);
            roundHistory.add(result);

            roundNumber++;
            playAgain = askPlayAgain();
        } while (playAgain);

        printSummary();
        System.out.println("\nThanks for playing! Goodbye.");
    }

    private Difficulty selectDifficulty() {
        while (true) {
            System.out.println("\nSelect Difficulty Level:");
            System.out.println("1. Easy   (1 - 50, 10 attempts)");
            System.out.println("2. Medium (1 - 100, 7 attempts)");
            System.out.println("3. Hard   (1 - 200, 5 attempts)");
            System.out.print("Enter your choice (1-3): ");

            String input = scanner.nextLine().trim();
            switch (input) {
                case "1":
                    return Difficulty.EASY;
                case "2":
                    return Difficulty.MEDIUM;
                case "3":
                    return Difficulty.HARD;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        }
    }

    private RoundResult playRound(int roundNumber, Difficulty difficulty) {
        int min = difficulty.getMin();
        int max = difficulty.getMax();
        int maxAttempts = difficulty.getMaxAttempts();
        int targetNumber = random.nextInt(max - min + 1) + min;

        int attemptsUsed = 0;
        boolean won = false;

        System.out.printf(
                "%nI have picked a number between %d and %d. You have %d attempts.%n",
                min, max, maxAttempts);

        while (attemptsUsed < maxAttempts) {
            System.out.printf("Attempt %d of %d - Enter your guess: ", attemptsUsed + 1, maxAttempts);
            String input = scanner.nextLine().trim();

            int guess;
            try {
                guess = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid whole number. (Attempt not consumed)");
                continue;
            }

            if (guess < min || guess > max) {
                System.out.printf(
                        "Out of range! Please enter a number between %d and %d. (Attempt not consumed)%n",
                        min, max);
                continue;
            }

            attemptsUsed++;

            if (guess == targetNumber) {
                System.out.printf("Correct! You guessed the number in %d attempt(s).%n", attemptsUsed);
                won = true;
                break;
            } else if (guess > targetNumber) {
                System.out.println("Too High!");
            } else {
                System.out.println("Too Low!");
            }
        }

        if (!won) {
            System.out.println("You Lost! The correct number was: " + targetNumber);
        }

        return new RoundResult(roundNumber, difficulty, targetNumber, attemptsUsed, maxAttempts, won);
    }

    private boolean askPlayAgain() {
        while (true) {
            System.out.print("\nPlay Again? (y/n): ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) {
                return true;
            }
            if (input.equals("n") || input.equals("no")) {
                return false;
            }
            System.out.println("Please enter 'y' for yes or 'n' for no.");
        }
    }

    private void printSummary() {
        System.out.println("\n=========================================");
        System.out.println("              GAME SUMMARY");
        System.out.println("=========================================");

        int wins = 0;
        for (RoundResult result : roundHistory) {
            System.out.println(result);
            if (result.isWon()) {
                wins++;
            }
        }

        int totalRounds = roundHistory.size();
        int losses = totalRounds - wins;
        System.out.println("-----------------------------------------");
        System.out.printf("Total Rounds: %d | Won: %d | Lost: %d%n", totalRounds, wins, losses);
        System.out.println("=========================================");
    }
}
