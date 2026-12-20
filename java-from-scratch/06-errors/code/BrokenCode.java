// Lesson 06 - Compile errors: break the code on purpose, then read the error
public class BrokenCode {
    public static void main(String[] args) {
        // Try 1: delete the ; at the end of the next line and run.
        //        Read the error: file, line, message, and the ^ arrow.
        System.out.println("Hello");

        // Try 2: change println to Println (capital P) and run.
        //        Java is case-sensitive, so it can't find Println.
        System.out.println("Java is case-sensitive");

        // Try 3: delete the closing " in the next line and run.
        System.out.println("Strings need two quotes");
    }
}
