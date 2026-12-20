
import java.util.Scanner;

public class Main {

    static void showMenu() {
        System.out.println("\n===== Personal Expense Tracker =====");
        System.out.println("1. Add Expense");
        System.out.println("2. View Expenses");
        System.out.println("3. Show Statistics");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
    }

    static void addExpense(double[] expenses, int count, double amount) {
        expenses[count] = amount;
        System.out.println("Expense added successfully!");
    }

    static void viewExpenses(double[] expenses, int count) {
        if (count == 0) {
            System.out.println("No expenses recorded yet.");
            return;
        }

        System.out.println("\n----- All Expenses -----");

        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + expenses[i]);
        }
    }

    static double calculateTotal(double[] expenses, int count) {
        double total = 0;

        for (int i = 0; i < count; i++) {
            total += expenses[i];
        }

        return total;
    }

    static double calculateAverage(double[] expenses, int count) {
        if (count == 0) {
            return 0;
        }

        return calculateTotal(expenses, count) / count;
    }

    static double findHighest(double[] expenses, int count) {
        double highest = expenses[0];

        for (int i = 1; i < count; i++) {
            if (expenses[i] > highest) {
                highest = expenses[i];
            }
        }

        return highest;
    }

    static double findLowest(double[] expenses, int count) {
        double lowest = expenses[0];

        for (int i = 1; i < count; i++) {
            if (expenses[i] < lowest) {
                lowest = expenses[i];
            }
        }

        return lowest;
    }

    static void showStatistics(double[] expenses, int count) {
        if (count == 0) {
            System.out.println("No expenses to calculate.");
            return;
        }

        System.out.println("\n----- Expense Statistics -----");
        System.out.println("Total Expenses: " + calculateTotal(expenses, count));
        System.out.println("Average Expense: " + calculateAverage(expenses, count));
        System.out.println("Highest Expense: " + findHighest(expenses, count));
        System.out.println("Lowest Expense: " + findLowest(expenses, count));
        System.out.println("Number of Expenses: " + count);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[] expenses = new double[100];
        int count = 0;
        int choice;

        do {
            showMenu();
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    if (count == expenses.length) {
                        System.out.println("Expense list is full!");
                        break;
                    }

                    System.out.print("Enter expense amount: ");
                    double amount = input.nextDouble();

                    if (amount < 0) {
                        System.out.println("Amount must be greater than zero.");
                        break;
                    }

                    addExpense(expenses, count, amount);
                    count++;
                    break;

                case 2:
                    viewExpenses(expenses, count);
                    break;

                case 3:
                    showStatistics(expenses, count);
                    break;

                case 4:
                    System.out.println("Thank you for using Expense Tracker!");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }

        } while (choice != 4);

        input.close();
    }
}
