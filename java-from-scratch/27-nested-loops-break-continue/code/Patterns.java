// Lesson 21 - Nested loops: the outer loop counts rows, the inner loop fills one row
public class Patterns {
    public static void main(String[] args) {
        // Rectangle: 3 rows, 5 stars each
        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 5; col++) {
                System.out.print("*");        // same line
            }
            System.out.println();             // end the row
        }
        System.out.println();

        // Triangle: the inner loop depends on the row
        for (int row = 1; row <= 4; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();

        // Times table grid: %4d keeps the columns lined up
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }
    }
}
