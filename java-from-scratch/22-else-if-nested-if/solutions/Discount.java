import java.util.Scanner;

public class Discount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter order amount: ");
        double amount = input.nextDouble();

        double discountRate;
        if (amount >= 1000) {
            discountRate = 0.20;
        } else if (amount >= 500) {
            discountRate = 0.10;
        } else {
            discountRate = 0;
        }

        double discount = amount * discountRate;
        double finalPrice = amount - discount;
        String orderType = (amount >= 1000) ? "Big order" : "Normal order";

        System.out.println("Discount: " + discount);
        System.out.println("Final price: " + finalPrice);
        System.out.println("Order type: " + orderType);
        input.close();
    }
}
