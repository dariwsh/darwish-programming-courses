// Lesson 11 - Arithmetic operators and the order of operations
public class Arithmetic {
    public static void main(String[] args) {
        System.out.println(7 + 2);      // 9
        System.out.println(7 - 2);      // 5
        System.out.println(7 * 2);      // 14
        System.out.println(7 / 2);      // 3: int / int drops the decimal
        System.out.println(7 / 2.0);    // 3.5: one double gives a real result
        System.out.println(7 % 2);      // 1: the remainder

        // % is useful: even/odd, last digit
        System.out.println(10 % 2);     // 0 -> even
        System.out.println(1234 % 10);  // 4 -> last digit
        System.out.println(1234 / 10);  // 123 -> drop the last digit

        // Precedence: ( ) first, then * / %, then + -. Same level: left to right
        System.out.println(2 + 3 * 4);      // 14
        System.out.println((2 + 3) * 4);    // 20
        System.out.println(20 / 4 * 2);     // 10

        // + with text: left to right, once there is text + joins
        System.out.println("Sum: " + 2 + 3);    // Sum: 23
        System.out.println("Sum: " + (2 + 3));  // Sum: 5

        // ++ and --
        int x = 5;
        x++;                            // 6
        x--;                            // 5 again
        System.out.println(x);
    }
}
