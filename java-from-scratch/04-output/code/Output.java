// Lesson 04 - Output: println vs print
public class Output {
    public static void main(String[] args) {
        // println: prints the text, then moves to a new line
        System.out.println("Hello");
        System.out.println("Ahmed");
        System.out.println("Java");

        // print: prints the text and stays on the same line
        System.out.print("Hello");
        System.out.print("Ahmed");
        System.out.print("Java");
        System.out.println();

        // Add the space yourself inside the text
        System.out.print("Hello ");
        System.out.print("Ahmed");
        System.out.println();

        // Numbers: without quotes Java does the math
        System.out.println(5 + 3);     // 8
        // With quotes it is just text
        System.out.println("5 + 3");   // 5 + 3
    }
}
