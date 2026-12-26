// Copy-paste experiment: the same discount rule written three times.
// The rule: 10 items or more = 10% off.
public class Copies {

    // Copy 1: the cart (this is the one that got fixed)
    static double cartTotal(double price, int qty) {
        double total = price * qty;
        if (qty >= 10) total = total * 0.90;
        return total;
    }

    // Copy 2: the invoice (still has the old bug: > instead of >=)
    static double invoiceTotal(double price, int qty) {
        double total = price * qty;
        if (qty > 10) total = total * 0.90;
        return total;
    }

    // Copy 3: the email receipt (same old bug)
    static double receiptTotal(double price, int qty) {
        double total = price * qty;
        if (qty > 10) total = total * 0.90;
        return total;
    }

    public static void main(String[] args) {
        double price = 100;
        int qty = 10;
        System.out.println("Cart:    " + cartTotal(price, qty));
        System.out.println("Invoice: " + invoiceTotal(price, qty));
        System.out.println("Receipt: " + receiptTotal(price, qty));
    }
}
