// Lesson 13 - Read the user's age and ID, then decide with &&
import java.util.Scanner;

public class Club {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Your age: ");
        int age = input.nextInt();
        System.out.print("Do you have an ID? (true/false): ");
        boolean hasId = input.nextBoolean();

        boolean canEnter = age >= 18 && hasId;
        System.out.println("Can enter: " + canEnter);

        input.close();
    }
}
