public class CalculateTotal {

    static void calculateTotal(double price, int quantity) {
        double total = price * quantity;
        System.out.println("Total = " + total);
    }

    public static void main(String[] args) {
        calculateTotal(25.5, 4);
    }
}
