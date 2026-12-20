import java.util.Scanner;

void main() {
    Scanner input = new Scanner(System.in);
    int number;
    do {
        System.out.print("Enter a number > 10: ");
        number = input.nextInt();
    } while (number <= 10);
    System.out.println("You entered: " + number);
}
