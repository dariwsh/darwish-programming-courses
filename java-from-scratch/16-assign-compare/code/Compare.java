// Lesson 12 - Comparison operators always give true or false
import java.util.Scanner;

public class Compare {
    public static void main(String[] args) {
        int age = 20;
        boolean isAdult = age >= 18;           // store the answer in a boolean
        System.out.println(isAdult);           // true
        System.out.println(age == 21);         // false
        System.out.println(age != 21);         // true
        System.out.println(age < 18);          // false

        // Decimals: tiny errors make == unreliable
        System.out.println(0.1 + 0.2 == 0.3);  // false

        // Strings: compare the text with equals(), not ==
        Scanner input = new Scanner(System.in);
        String saved = "java123";
        System.out.print("Password: ");
        String typed = input.nextLine();
        System.out.println(typed == saved);        // false: not the same String in memory
        System.out.println(typed.equals(saved));   // true if the text matches
        input.close();
    }
}
