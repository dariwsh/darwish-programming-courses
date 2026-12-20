import java.util.Scanner;

void main() {
    Scanner input = new Scanner(System.in);
    int number;
    do {
        System.out.print("Enter a positive number: ");
        number = input.nextInt();
    } while (number <= 0);
    System.out.println("Accepted: " + number);
}
