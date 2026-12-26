// The same program after refactoring: the rule lives in ONE place.
public class OneRule {

    static double total(double price, int qty) {
        double total = price * qty;
        if (qty >= 10) total = total * 0.90;
        return total;
    }

    public static void main(String[] args) {
        double price = 100;
        int qty = 10;
        System.out.println("Cart:    " + total(price, qty));
        System.out.println("Invoice: " + total(price, qty));
        System.out.println("Receipt: " + total(price, qty));
    }
}
