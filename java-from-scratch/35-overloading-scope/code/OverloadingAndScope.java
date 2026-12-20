public class OverloadingAndScope {

    // Method Overloading: same name, different Parameters
    static int add(int a, int b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return a + b + c;
    }

    static double add(double a, double b) {
        return a + b;
    }

    // a static field: visible to every method in the class
    static int x = 11;

    static void showScore() {
        int score2 = 11;              // local variable: only inside showScore
        System.out.println(score2);
    }

    public static void main(String[] args) {
        System.out.println(add(3, 4));     // 7
        System.out.println(add(1, 2, 3));  // 6
        System.out.println(add(1.5, 2));   // 3.5

        int score = 90;                    // local variable of main
        System.out.println(score);         // 90
        System.out.println(x);             // 11 (the static field)

        int x = 1000;                      // shadows the static field x
        System.out.println(x);             // 1000
        showScore();                       // 11
    }
}
