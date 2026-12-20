import java.util.Arrays;

public class ArrayAlgorithms {
    public static void main(String[] args) {
        // Maximum
        int[] numbers = {15, 8, 25, 10, 20};
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        System.out.println(max);                              // 25
        System.out.println(Arrays.stream(numbers).max());     // OptionalInt[25]

        // Minimum
        int min = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }
        System.out.println(min);                              // 8
        System.out.println(Arrays.stream(numbers).min());     // OptionalInt[8]

        // Average
        int[] grades = {10, 20, 30, 40, 50};
        int sum = 0;
        for (int number : grades) {
            sum += number;
        }
        double average = (double) sum / grades.length;
        System.out.println(average);                          // 30.0

        // Linear Search
        int target = 20;
        boolean found = false;
        for (int number : grades) {
            if (number == target) {
                found = true;
                break;
            }
        }
        System.out.println(found);                            // true
    }
}
