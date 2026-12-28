/**
 * Stores the outcome and statistics of a single game round.
 */
public class RoundResult {
    private final int roundNumber;
    private final Difficulty difficulty;
    private final int targetNumber;
    private final int attemptsUsed;
    private final int maxAttempts;
    private final boolean won;

    public RoundResult(
            int roundNumber,
            Difficulty difficulty,
            int targetNumber,
            int attemptsUsed,
            int maxAttempts,
            boolean won) {
        this.roundNumber = roundNumber;
        this.difficulty = difficulty;
        this.targetNumber = targetNumber;
        this.attemptsUsed = attemptsUsed;
        this.maxAttempts = maxAttempts;
        this.won = won;
    }

    public int getRoundNumber() {
        return roundNumber;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public int getTargetNumber() {
        return targetNumber;
    }

    public int getAttemptsUsed() {
        return attemptsUsed;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

    public boolean isWon() {
        return won;
    }

    @Override
    public String toString() {
        String status = won ? "WON" : "LOST";
        return String.format(
                "Round %d | %-6s | Status: %-4s | Attempts: %d/%d | Number: %d",
                roundNumber,
                difficulty.getLabel(),
                status,
                attemptsUsed,
                maxAttempts,
                targetNumber);
    }
}
