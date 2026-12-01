import java.util.Random;
import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int targetNumber = random.nextInt(100) + 1; // Generates 1 to 100
        int guess = 0;
        int attempts = 0;

        System.out.println("I have picked a number between 1 and 100. Can you guess it?");

        while (guess != targetNumber) {
            System.out.print("Enter your guess: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                scanner.next(); 
                continue;
            }

            guess = scanner.nextInt();
            attempts++;

            if (guess < targetNumber) {
                System.out.println("Too low! Try again.");
            } else if (guess > targetNumber) {
                System.out.println("Too high! Try again.");
            } else {
                System.out.println("Correct! You got it in " + attempts + " attempts.");
            }
        }
        scanner.close();
    }
}
