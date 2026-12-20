// Lesson 16 - Read a score and decide: Pass or Fail
import java.util.Scanner;

public class PassFail {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Your score: ");
        int score = input.nextInt();

        if (score >= 50) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        input.close();
    }
}
