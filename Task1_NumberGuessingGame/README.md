# Number Guessing Game

A console-based Java game where the program randomly picks a number between 1 and 1000, and the player has a limited number of attempts to guess it — with scoring, replay options, and input validation.

## Features
- Random number generation between 1 and 1000
- Real-time feedback after each guess ("Too High" / "Too Low")
- Score system: 10 base points + 5 bonus points per attempt saved
- Tracks rounds played, rounds won, and total score across a session
- After running out of attempts, choose to:
  - Retry the same number with a fresh set of attempts
  - Get a new number
  - Quit and see the final score
- Graceful handling of non-numeric input (doesn't cost you an attempt)

## Concepts Used
- `Scanner` for input, `Random` for number generation
- Nested loops and boolean flags to manage game/round state
- `try`/`catch` for `NumberFormatException` (invalid input handling)

## How to Run
```bash
javac NumberGuessingGame.java
java NumberGuessingGame
```