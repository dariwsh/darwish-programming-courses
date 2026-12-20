// Lesson 10 - Read numbers, and the nextInt + nextLine trap
import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("First number: ");
        double a = input.nextDouble();
        System.out.print("Second number: ");
        double b = input.nextDouble();
        System.out.println("Sum: " + (a + b));     // brackets: add first, then join

        System.out.print("Your age: ");
        int age = input.nextInt();
        input.nextLine();                          // eat the Enter that nextInt leaves behind
        System.out.print("Your name: ");
        String name = input.nextLine();            // without the line above, this would be empty
        System.out.println(name + " is " + age);

        input.close();                             // done reading
    }
}
