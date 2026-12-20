public class Parameters {

    // One Parameter: String name
    static void greet(String name) {
        System.out.println("Hello " + name);
    }

    // Two Parameters: the Arguments must come in the same order and types
    static void showInfo(String name, int age) {
        System.out.println("name : " + name);
        System.out.println("Age :" + age);
    }

    static void printSum(int number1, int number2) {
        System.out.println("Sum is : " + (number1 + number2));
    }

    static void printSub(int number1, int number2) {
        System.out.println("Sub is : " + (number1 - number2));
    }

    // Never divide by zero: check number2 first
    static void printDiv(int number1, int number2) {
        if (number2 == 0)
            System.out.println("No");
        else
            System.out.println("Div is : " + (number1 / number2));
    }

    public static void main(String[] args) {
        greet("Ahmed Darwish");
        greet("Mona");

        showInfo("Ahmed Darwish", 22);
        showInfo("Mona", 33);

        printSum(2, 5);
        printSub(5, 2);
        printDiv(10, 0);
        printDiv(10, 2);
    }
}
