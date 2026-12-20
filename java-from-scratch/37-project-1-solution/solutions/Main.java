
public class Main {

    // Print all grades
    static void printGrades(int[] grades) {
        System.out.print("All Grades: ");

        for (int grade : grades) {
            System.out.print(grade + " ");
        }

        System.out.println();
    }

    // Calculate total
    static int calculateTotal(int[] grades) {
        int total = 0;

        for (int grade : grades) {
            total += grade;
        }

        return total;
    }

    // Calculate average
    static double calculateAverage(int[] grades) {
        return (double) calculateTotal(grades) / grades.length;
    }

    // Find highest grade
    static int findHighest(int[] grades) {
        int highest = grades[0];

        for (int grade : grades) {
            if (grade > highest) {
                highest = grade;
            }
        }

        return highest;
    }

    // Find lowest grade
    static int findLowest(int[] grades) {
        int lowest = grades[0];

        for (int grade : grades) {
            if (grade < lowest) {
                lowest = grade;
            }
        }

        return lowest;
    }

    public static void main(String[] args) {

        int[] grades = {80, 95, 70, 88, 60};

        printGrades(grades);

        System.out.println("Total = " + calculateTotal(grades));
        System.out.println("Average = " + calculateAverage(grades));
        System.out.println("Highest = " + findHighest(grades));
        System.out.println("Lowest = " + findLowest(grades));
    }
}
