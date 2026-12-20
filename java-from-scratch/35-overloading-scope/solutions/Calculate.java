public class Calculate {

    static float calculate(float a, float b) {
        return a + b;
    }

    static double calculate(double a, double b) {
        return a + b;
    }

    static void showBonus(int value) {
        System.out.println("Bonus = " + value);
    }

    public static void main(String[] args) {
        int bonus = 10;

        System.out.println(calculate(3, 4));      // 7.0  -> float version
        System.out.println(calculate(2.5, 1.5));  // 4.0  -> double version

        showBonus(bonus);                         // Bonus = 10
    }
}
