// Lesson 19 - Ask until the user guesses the number
import java.util.Scanner;

public class Guess {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int secret = 7;
        int guess;
        int tries = 0;

        // do / while: we must ask at least once
        do {
            System.out.print("Guess (1-10): ");
            guess = input.nextInt();
            tries++;
            if (guess < secret) {
                System.out.println("Higher!");
            } else if (guess > secret) {
                System.out.println("Lower!");
            }
        } while (guess != secret);

        System.out.println("Correct! Tries: " + tries);
        input.close();
    }
}
