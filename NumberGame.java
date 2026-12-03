import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    // Get valid integer input from user
    public static int getInput(Scanner sc, String message,
                                int min, int max) {

        while (true) {
            System.out.print(message);
            String input = sc.nextLine();

            try {
                int number = Integer.parseInt(input);

                if (number >= min && number <= max) {
                    return number;
                } else {
                    System.out.println(
                        "Please enter a number between "
                        + min + " and " + max
                    );
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter numbers only.");
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        String playAgain;

        System.out.println("================================");
        System.out.println("       NUMBER GUESSING GAME");
        System.out.println("================================");

        do {
            int computerNumber = random.nextInt(100) + 1;
            int attempts = 7;
            boolean guessed = false;

            System.out.println("\nGuess a number between 1 and 100");
            System.out.println("You have 7 attempts.");

            while (attempts > 0) {

                int guess = getInput(
                    sc, "Enter your guess: ", 1, 100
                );

                attempts--;

                if (guess == computerNumber) {

                    System.out.println("Correct Guess!");
                    System.out.println("Congratulations!");
                    guessed = true;
                    score++;

                    break;
                }
                else if (guess > computerNumber) {

                    System.out.println("Too High! Try again.");
                }
                else {

                    System.out.println("Too Low! Try again.");
                }

                System.out.println("Attempts left: " + attempts);
            }

            if (!guessed) {
                System.out.println("\nGame Over!");
                System.out.println(
                    "Correct number was: " + computerNumber
                );
            }

            System.out.println("Your total score: " + score);

            System.out.print(
                "\nDo you want to play again? (yes/no): "
            );

            playAgain = sc.nextLine().trim();

            while (!playAgain.equalsIgnoreCase("yes")
                    && !playAgain.equalsIgnoreCase("no")) {

                System.out.print(
                    "Please enter yes or no: "
                );

                playAgain = sc.nextLine().trim();
            }

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("\nThank you for playing!");
        System.out.println("Final Score: " + score);

        sc.close();
    }
}