package Task1;

import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int totalScore = 0;
        int round = 1;
        int maxRounds = 3;
        int maxAttempts = 7;
        System.out.println();
        System.out.println(" ******************************************" +
                " Welcome to 'Guess the Number' Game!" +
                " ******************************************");
        System.out.println("You have " + maxAttempts + " attempts to guess the number between 1 and 100.");
        System.out.println("There are " + maxRounds + " rounds. Let's begin!\n");

        while (round <= maxRounds) {
            int numberToGuess = random.nextInt(100) + 1;
            int attemptsLeft = maxAttempts;
            boolean guessedCorrectly = false;
            System.out.println("Round " + round + " starts!");

            while (attemptsLeft > 0) {
                System.out.print("Enter your guess (1–100): ");
                int userGuess = scanner.nextInt();

                if (userGuess < 1 || userGuess > 100) {
                    System.out.println("Invalid input. Guess must be between 1 and 100.");
                    continue;
                }
                attemptsLeft--;

                if (userGuess == numberToGuess) {
                    guessedCorrectly = true;
                    int roundScore = 10 * (maxAttempts - attemptsLeft);
                    totalScore += roundScore;
                    System.out.println("Correct! You've guessed the number in " + (maxAttempts - attemptsLeft) + " attempts.");
                    System.out.println("Round Score: " + roundScore);
                    break;
                } else if (userGuess < numberToGuess) {
                    System.out.println("Too low! Try again.");
                } else {
                    System.out.println("Too high! Try again.");
                }

                System.out.println("Attempts left: " + attemptsLeft);
            }

            if (!guessedCorrectly) {
                System.out.println("You've used all your attempts. The number was: " + numberToGuess);
            }

            round++;
            System.out.println("---------------------------\n");
        }

        System.out.println("*********************** Game Over! *******************8");
        System.out.println("Your Final Score: " + totalScore);
        scanner.close();
    }
}
