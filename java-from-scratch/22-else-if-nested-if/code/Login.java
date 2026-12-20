// Lesson 17 - Nested if: a message for each case
import java.util.Scanner;

public class Login {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Username: ");
        String user = input.nextLine();
        System.out.print("Password: ");
        String pass = input.nextLine();

        if (user.equals("admin")) {
            // We only check the password when the user is right
            if (pass.equals("1234")) {
                System.out.println("Welcome!");
            } else {
                System.out.println("Wrong password");
            }
        } else {
            System.out.println("No such user");
        }

        input.close();
    }
}
