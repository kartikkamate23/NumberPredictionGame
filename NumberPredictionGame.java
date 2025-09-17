import java.util.Random;
import java.util.Scanner;

public class NumberPredictionGame {

    // Method to play the game
    public static void playGame(Scanner sc) {
        Random random = new Random();
        int numberToGuess = random.nextInt(100) + 1;  // Random number between 1-100
        int userGuess = 0;
        int attempts = 0;

        System.out.println("🎯 Welcome to the Number Prediction Game!");
        System.out.println("I have chosen a number between 1 and 100. Can you guess it?");

        // Loop until the user guesses correctly
        while (userGuess != numberToGuess) {
            System.out.print("Enter your guess: ");
            userGuess = sc.nextInt();
            attempts++;

            if (userGuess < numberToGuess) {
                System.out.println("Too low! Try again.");
            } else if (userGuess > numberToGuess) {
                System.out.println("Too high! Try again.");
            } else {
                System.out.println("✅ Correct! You guessed it in " + attempts + " attempts.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String playAgain;

        do {
            playGame(sc); // Play one round
            System.out.print("Do you want to play again? (yes/no): ");
            playAgain = sc.next().toLowerCase();
        } while (playAgain.equals("yes"));

        System.out.println("👋 Thanks for playing! Goodbye.");
        sc.close();
    }
}
