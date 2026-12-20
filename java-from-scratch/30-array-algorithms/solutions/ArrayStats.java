public class ArrayStats {
    public static void main(String[] args) {

        int[] numbers = {12, 5, 30, 8, 20};

        int max = numbers[0];
        int min = numbers[0];
        int sum = 0;
        boolean found = false;

        for (int number : numbers) {
            if (number > max) {
                max = number;
            }

            if (number < min) {
                min = number;
            }

            sum += number;

            if (number == 8) {
                found = true;
            }
        }

        System.out.println("Max = " + max);
        System.out.println("Min = " + min);
        System.out.println("Sum = " + sum);
        System.out.println("Found = " + found);
    }
}
