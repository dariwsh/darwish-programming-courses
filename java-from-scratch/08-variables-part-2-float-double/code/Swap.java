// Lesson 07 Part 2 - Swap two variables with a temp variable
public class Swap {
    public static void main(String[] args) {
        int cup1 = 1;
        int cup2 = 2;
        System.out.println("Before: " + cup1 + " " + cup2);

        int temp = cup1;   // 1. save cup1, so we don't lose it
        cup1 = cup2;       // 2. cup1 takes the value of cup2
        cup2 = temp;       // 3. cup2 takes the saved value

        System.out.println("After: " + cup1 + " " + cup2);
    }
}
