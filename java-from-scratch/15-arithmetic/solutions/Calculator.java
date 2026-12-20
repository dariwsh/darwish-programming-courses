// Lesson 11 homework solution (as solved in the video)
import java.util.Scanner;

void main() {
    Scanner input = new Scanner(System.in);

    System.out.print("Enter the first number: ");
    int num1 = input.nextInt();

    System.out.print("Enter the second number: ");
    int num2 = input.nextInt();

    System.out.println("Addition: " + (num1 + num2));
    System.out.println("Subtraction: " + (num1 - num2));
    System.out.println("Multiplication: " + (num1 * num2));
    System.out.println("Division: " + ((double) num1 / num2));
    System.out.println("Modulus: " + (num1 % num2));

    System.out.println("Even or Odd check:");
    System.out.println("Remainder when divided by 2: " + (num1 % 2));

    input.close();
}
