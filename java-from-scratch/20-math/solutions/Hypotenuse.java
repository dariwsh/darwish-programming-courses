// 15 - Math homework solution (as in the video)
import java.util.Scanner;

void main() {
    Scanner input = new Scanner(System.in);

    System.out.print("Enter the first side: ");
    double a = input.nextDouble();
    System.out.print("Enter the second side: ");
    double b = input.nextDouble();

    double hypotenuse = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));

    System.out.println("Hypotenuse: " + hypotenuse);
    System.out.println("Rounded Hypotenuse: " + Math.round(hypotenuse));
    System.out.println("Cube root of 27: " + Math.cbrt(27));

    input.close();
}
