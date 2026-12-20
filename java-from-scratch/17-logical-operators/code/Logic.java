// Lesson 13 - Logical operators: && (AND), || (OR), ! (NOT)
public class Logic {
    public static void main(String[] args) {
        // The truth table
        System.out.println(true && true);     // true: both are true
        System.out.println(true && false);    // false
        System.out.println(true || false);    // true: at least one is true
        System.out.println(false || false);   // false
        System.out.println(!true);            // false: ! flips it

        // Range check: two comparisons joined with &&
        int score = 85;
        boolean valid = score >= 0 && score <= 100;
        System.out.println(valid);            // true

        // Short-circuit: the right side never runs, so no division by zero
        int n = 0;
        boolean ok = n != 0 && 10 / n > 1;
        System.out.println(ok);               // false

        // Mixing && and ||: use brackets so nobody has to guess
        boolean a = true, b = false, c = false;
        System.out.println(a || b && c);      // true: && runs first
        System.out.println((a || b) && c);    // false
    }
}
