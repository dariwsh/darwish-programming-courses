// Lesson 12 homework solution (as solved in the video)
import java.util.Scanner;

void main() {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter the first number: ");
    int num1 = input.nextInt();

    System.out.print("Enter the second number: ");
    int num2 = input.nextInt();

    num1 += 5;
    System.out.println("After adding 5: " + num1);

    num1 -= 2;
    System.out.println("After subtracting 2: " + num1);

    System.out.println("Equal: " + (num1 == num2));
    System.out.println("Not Equal: " + (num1 != num2));
    System.out.println("Greater Than: " + (num1 > num2));
    System.out.println("Less Than or Equal: " + (num1 <= num2));

    input.close();
}
