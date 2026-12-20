// Lesson 16 - if and if / else
public class Decide {
    public static void main(String[] args) {
        // if: the block runs only when the condition is true
        int temperature = 35;
        if (temperature > 30) {
            System.out.println("It's hot. Drink water.");
        }
        System.out.println("Have a nice day!");   // runs every time

        // if / else: exactly one of the two blocks runs
        int number = 7;
        if (number % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }

        // A boolean variable is already a condition
        boolean isRaining = true;
        if (isRaining) {
            System.out.println("Take an umbrella");
        }

        // Join checks with && and ||. Compare text with equals()
        String pass = "java123";
        if (pass.equals("java123") && pass.length() >= 6) {
            System.out.println("Welcome!");
        }

        // Scope: declare msg before the if, so we can use it after
        int age = 20;
        String msg = "Minor";
        if (age >= 18) {
            msg = "Adult";
        }
        System.out.println(msg);   // Adult
    }
}
