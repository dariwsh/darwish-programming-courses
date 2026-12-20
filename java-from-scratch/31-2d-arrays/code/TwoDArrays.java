public class TwoDArrays {
    public static void main(String[] args) {
        int[][] grades = {
                {80, 90, 85}, // row 0
                {70, 75, 95}  // row 1
        };

        System.out.println(grades[0][0]); // 80
        System.out.println(grades[1][2]); // 95

        for (int row = 0; row < grades.length; row++) {
            for (int col = 0; col < grades[row].length; col++) {
                System.out.print(" Grades " + grades[row][col]);
            }
            System.out.println();
        }
    }
}
