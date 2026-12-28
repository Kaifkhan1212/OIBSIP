# Number Guessing Game (Oasis Infobyte — Task 2)

A console-based Java 21 Number Guessing Game developed as part of the **Oasis Infobyte Java Development Internship (OIBSIP)**.

## Features

- Random target number generated for every round.
- Three difficulty levels:
  - **Easy**: 1–50, 10 attempts
  - **Medium**: 1–100, 7 attempts
  - **Hard**: 1–200, 5 attempts
- Clear feedback on every valid guess: `Too High!`, `Too Low!`, or `Correct!`.
- Live attempt counter (`Attempt X of Y`).
- Displays `You Lost!` and reveals the target number when attempts are exhausted.
- **Play Again (`y/n`)** loop across multiple rounds.
- **Round Summary** printed when exiting, showing every round's difficulty, outcome, attempts used, and target number.
- Robust input validation: non-numeric and out-of-range guesses are rejected without crashing and **do not consume attempts**.

## Tech Stack

- **Java 21** (Standard Library only: `java.util.Scanner`, `java.util.Random`, `java.util.ArrayList`, `java.util.List`)
- No GUI, no database, no external libraries

## Project Structure

```text
Java-Task2-NumberGuessingGame/
├── .gitignore
├── README.md
└── src/
    ├── Difficulty.java
    ├── Main.java
    ├── NumberGuessingGame.java
    └── RoundResult.java
```

## How to Compile and Run

From inside `Java-Task2-NumberGuessingGame/`:

```powershell
javac -d out src\*.java
java -cp out Main
```

## Sample Console Output

```text
=========================================
    WELCOME TO NUMBER GUESSING GAME
=========================================

--- Round 1 ---

Select Difficulty Level:
1. Easy   (1 - 50, 10 attempts)
2. Medium (1 - 100, 7 attempts)
3. Hard   (1 - 200, 5 attempts)
Enter your choice (1-3): 1

I have picked a number between 1 and 50. You have 10 attempts.
Attempt 1 of 10 - Enter your guess: abc
Invalid input! Please enter a valid whole number. (Attempt not consumed)
Attempt 1 of 10 - Enter your guess: 99
Out of range! Please enter a number between 1 and 50. (Attempt not consumed)
Attempt 1 of 10 - Enter your guess: 25
Too Low!
Attempt 2 of 10 - Enter your guess: 38
Too High!
Attempt 3 of 10 - Enter your guess: 31
Correct! You guessed the number in 3 attempt(s).

Play Again? (y/n): n

=========================================
              GAME SUMMARY
=========================================
Round 1 | Easy   | Status: WON  | Attempts: 3/10 | Number: 31
-----------------------------------------
Total Rounds: 1 | Won: 1 | Lost: 0
=========================================

Thanks for playing! Goodbye.
```
