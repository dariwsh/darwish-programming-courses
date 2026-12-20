// Lesson 18 - A small menu: read a choice, then switch on it
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("1) Say hello");
        System.out.println("2) Show the time of day");
        System.out.println("3) Exit");
        System.out.print("Your choice: ");
        int choice = input.nextInt();

        switch (choice) {
            case 1 -> System.out.println("Hello!");
            case 2 -> System.out.println("Good morning!");
            case 3 -> System.out.println("Bye!");
            default -> System.out.println("Choose 1, 2 or 3");
        }

        input.close();
    }
}
