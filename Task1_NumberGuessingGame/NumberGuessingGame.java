import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int roundsPlayed = 0;
        int roundsWon = 0;
        int totalScore = 0;
        boolean playAgain = true;
        
        // This variable controls whether we create a new target number or keep the old one
        boolean generateNewNumber = true;
        int targetNumber = 0;

        System.out.println("Welcome to the Number Guessing Game!");

        while (playAgain) {
            // Only generate a new number and increment the round if they want a fresh game
            if (generateNewNumber) {
                roundsPlayed++;
                targetNumber = random.nextInt(1000) + 1;
                System.out.println("\n--- Round " + roundsPlayed + " ---");
                System.out.println("I have selected a NEW number between 1 and 1000.");
            } else {
                System.out.println("\n--- Retry! ---");
                System.out.println("The secret number remains the EXACT SAME.");
            }

            int maxAttempts = 10;
            int attemptsLeft = maxAttempts;
            boolean roundWon = false;
            
            System.out.println("You have " + maxAttempts + " attempts to guess it.");

            // The guessing loop
            while (attemptsLeft > 0) {
                System.out.print("\nAttempts remaining: " + attemptsLeft + ". Enter your guess: ");
                
                String userInput = scanner.next();
                int userGuess = 0;

                try {
                    userGuess = Integer.parseInt(userInput);
                } catch (NumberFormatException e) {
                    System.out.println("⚠️ Invalid input! Please enter a valid number.");
                    continue; 
                }

                attemptsLeft--;

                if (userGuess < targetNumber) {
                    System.out.println("Too low!");
                } else if (userGuess > targetNumber) {
                    System.out.println("Too high!");
                } else {
                    System.out.println("🎉 Correct! You guessed the right number!");
                    roundWon = true;
                    
                    int pointsEarned = 10 + (attemptsLeft * 5);
                    totalScore += pointsEarned;
                    System.out.println("You earned " + pointsEarned + " points this round!");
                    break;
                }
            }

            // Post-game choices change depending on whether they won or lost
            if (roundWon) {
                roundsWon++;
                generateNewNumber = true; // They won, so the next game must be a new number
                
                System.out.print("\nDo you want to play a new round? (yes/no): ");
                String response = scanner.next(); 
                if (!response.equalsIgnoreCase("yes") && !response.equalsIgnoreCase("y")) {
                    playAgain = false;
                }
            } else {
                System.out.println("\n💀 Out of attempts!");
                boolean validChoice = false;
                
                // Keep asking until they provide a valid choice (retry, new, or quit)
                while (!validChoice) {
                    System.out.print("Type 'retry' (same number), 'new' (new number), or 'quit': ");
                    String response = scanner.next().toLowerCase();
                    
                    if (response.equals("retry")) {
                        generateNewNumber = false; // Keep the same number
                        validChoice = true;
                    } else if (response.equals("new")) {
                        generateNewNumber = true; // Generate a new number
                        System.out.println("The previous correct number was: " + targetNumber);
                        validChoice = true;
                    } else if (response.equals("quit")) {
                        playAgain = false; // End the game
                        validChoice = true;
                        System.out.println("The correct number was: " + targetNumber);
                    } else {
                        System.out.println("⚠️ Invalid choice.");
                    }
                }
            }
        }

        // Display final statistics
        System.out.println("\n=== Final Statistics ===");
        System.out.println("Rounds Started: " + roundsPlayed);
        System.out.println("Rounds Won:     " + roundsWon);
        System.out.println("Total Score:    " + totalScore);
        System.out.println("Thanks for playing!");

        scanner.close();
    }
}