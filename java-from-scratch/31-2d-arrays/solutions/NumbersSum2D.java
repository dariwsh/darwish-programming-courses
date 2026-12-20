public class NumbersSum2D {
    public static void main(String[] args) {
        int[][] numbers = {
                {10, 20, 30},
                {40, 50, 60}
        };
        int sum = 0;
        System.out.println(numbers[1][1]);
        for (int r = 0; r < numbers.length; r++) {
            for (int c = 0; c < numbers[r].length; c++) {
                System.out.println(" Numbers " + numbers[r][c]);
                sum += numbers[r][c];
            }
        }
        System.out.println("Sum: " + sum);
    }
}
