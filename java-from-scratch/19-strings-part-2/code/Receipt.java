// Lesson 14 Part 2 - printf: a template with holes, filled in order
public class Receipt {
    public static void main(String[] args) {
        String item1 = "Tea";
        double price1 = 12.5;
        String item2 = "Sandwich";
        double price2 = 35.75;

        System.out.printf("%s: %.2f EGP%n", item1, price1);    // Tea: 12.50 EGP
        System.out.printf("%s: %.2f EGP%n", item2, price2);    // Sandwich: 35.75 EGP
        System.out.printf("Total: %.2f EGP%n", price1 + price2);

        // String.format gives you the text instead of printing it
        String total = String.format("%.2f", price1 + price2);
        System.out.println("Saved as text: " + total);

        // %d for whole numbers, %c for one character
        System.out.printf("Items: %d, Grade: %c%n", 2, 'A');
    }
}
