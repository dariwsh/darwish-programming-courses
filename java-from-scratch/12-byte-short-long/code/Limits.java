// Lesson 08 - Every type has a range (a smallest and a biggest value)
public class Limits {
    public static void main(String[] args) {
        System.out.println(Integer.MAX_VALUE);   // 2147483647
        System.out.println(Integer.MIN_VALUE);   // -2147483648
        System.out.println(Long.MAX_VALUE);      // 9223372036854775807

        // Overflow: going past the biggest int wraps around. Java gives NO error.
        int big = Integer.MAX_VALUE;
        big = big + 1;
        System.out.println(big);                 // -2147483648

        // The fix: use long for big numbers
        long bigger = 2147483647L;
        bigger = bigger + 1;
        System.out.println(bigger);              // 2147483648
    }
}
