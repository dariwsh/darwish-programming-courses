// Lesson 17 - else if: read a score and print the grade
import java.util.Scanner;

public class Grades {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Your score: ");
        int score = input.nextInt();

        // The strictest check goes first. The first true block wins.
        if (score >= 90) {
            System.out.println("A");
        } else if (score >= 75) {
            System.out.println("B");
        } else if (score >= 50) {
            System.out.println("C");
        } else {
            System.out.println("Fail");
        }

        // Ternary: a short if that gives back a value
        String result = (score >= 50) ? "Passed" : "Try again";
        System.out.println(result);

        input.close();
    }
}
