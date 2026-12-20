// Lesson 10 - User Input: read a name and greet the user
import java.util.Scanner;                     // 1. import Scanner

public class Hello {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);   // 2. create ONE Scanner (System.in = keyboard)

        System.out.print("What's your name? ");    // 3. prompt: print, so the cursor stays on the line
        String name = input.nextLine();            // 4. read the whole line

        System.out.println("Hello, " + name + "!");
    }
}
