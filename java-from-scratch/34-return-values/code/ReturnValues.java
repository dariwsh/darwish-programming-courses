public class ReturnValues {

    // void: prints the result directly, returns nothing
    static void printSum(int a, int b) {
        System.out.println(a + b);
    }

    // int: returns the result to the caller
    static int getSum(int a, int b) {
        return a + b;
    }

    // return; ends a void method early
    static void checkNumber(int number) {
        if (number < 0) {
            System.out.println("Negative number");
            return;
        }

        System.out.println("Valid number");
    }

    public static void main(String[] args) {
        printSum(22, 2);                      // 24

        int sum = getSum(22, 2);              // store the returned value
        System.out.println(sum);              // 24
        System.out.println(getSum(22, 2));    // use it directly: 24

        int total = (sum * 22) - 5;           // reuse it in another operation
        System.out.println(total);            // 523

        checkNumber(22);                      // Valid number
        checkNumber(-5);                      // Negative number
    }
}
