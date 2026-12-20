// Lesson 15 - Java's Math toolbox (built in, no import needed)
public class MathTools {
    public static void main(String[] args) {
        System.out.println(Math.max(3, 7));        // 7
        System.out.println(Math.min(3, 7));        // 3
        System.out.println(Math.abs(-5));          // 5
        System.out.println(Math.pow(2, 10));       // 1024.0 (a double)
        System.out.println(Math.sqrt(16));         // 4.0
        System.out.println(Math.cbrt(27));         // 3.0 (cube root)
        int cube = (int) Math.pow(2, 3);           // cast to get an int: 8
        System.out.println(cube);

        // Rounding
        System.out.println(Math.round(2.5));       // 3   nearest (gives a long)
        System.out.println(Math.ceil(2.1));        // 3.0 always up
        System.out.println(Math.floor(2.9));       // 2.0 always down
        System.out.println(Math.floor(-2.1));      // -3.0 down means further from 0
        System.out.println((int) -2.1);            // -2  a cast just cuts

        // Round to 2 decimals
        double price = 3.14159;
        System.out.println(Math.round(price * 100) / 100.0);    // 3.14 as a number
        System.out.println(String.format("%.2f", price));       // 3.14 as text

        // Compare decimals: is the difference tiny?
        double a = 0.1 + 0.2;
        System.out.println(a == 0.3);                            // false
        System.out.println(Math.abs(a - 0.3) < 0.000001);        // true

        System.out.println(Math.PI);               // 3.141592653589793
    }
}
