// Lesson 20 - Read a word and print it letter by letter
import java.util.Scanner;

public class Letters {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Word: ");
        String word = input.nextLine();

        // Indexes go from 0 to length() - 1, so we use <
        for (int i = 0; i < word.length(); i++) {
            System.out.println(i + ": " + word.charAt(i));
        }

        input.close();
    }
}
