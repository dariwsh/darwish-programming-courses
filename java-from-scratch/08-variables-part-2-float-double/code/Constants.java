// Lesson 07 Part 2 - Copying, constants, names and var
public class Constants {
    public static void main(String[] args) {
        // Copying: b gets a copy of the value, not a link to a
        int a = 10;
        int b = a;
        a = 99;
        System.out.println(a + " " + b);   // 99 10

        // Constants: final means the value can never change
        final double PI = 3.14159;
        final int DAYS_IN_WEEK = 7;          // UPPER_SNAKE_CASE for constants
        System.out.println(PI);
        System.out.println(DAYS_IN_WEEK);
        // PI = 3;   // error: cannot assign a value to final variable PI

        // camelCase for variables: start small, every next word starts with a capital
        int totalPrice = 150;
        boolean isStudent = true;
        System.out.println(totalPrice + " " + isStudent);

        // var: Java finds the type from the value (the type stays fixed)
        var city = "Cairo";                  // String
        var count = 10;                      // int
        System.out.println(city + " " + count);
    }
}
