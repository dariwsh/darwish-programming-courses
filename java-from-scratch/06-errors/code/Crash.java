// Lesson 06 - Runtime errors and logic errors
public class Crash {
    public static void main(String[] args) {
        // Runtime error: the code is fine, but it crashes while running.
        // Remove the // on the next line, run it, and read the message.
        // System.out.println(10 / 0);

        // Logic error: no message, but the answer is wrong.
        // We want the result 8.
        System.out.println("5 + 3");   // wrong: prints the text 5 + 3
        System.out.println(5 + 3);     // right: prints 8
    }
}
