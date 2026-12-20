// Lesson 23 - Arrays: many values, one name
import java.util.Arrays;

public class Grades {
    public static void main(String[] args) {
        // Create with values: index 0, 1, 2
        int[] scores = {90, 75, 60};
        System.out.println(scores[0]);           // 90: the first
        System.out.println(scores.length);       // 3: no ( ) for arrays

        // Change one element
        scores[1] = 80;

        // The last element is always at length - 1
        System.out.println(scores[scores.length - 1]);   // 60

        // Print the whole array the right way
        System.out.println(Arrays.toString(scores));     // [90, 80, 60]

        // An empty array: default values until we fill it
        double[] prices = new double[2];
        System.out.println(prices[0]);           // 0.0
        prices[0] = 9.99;
        System.out.println(Arrays.toString(prices));     // [9.99, 0.0]
    }
}
