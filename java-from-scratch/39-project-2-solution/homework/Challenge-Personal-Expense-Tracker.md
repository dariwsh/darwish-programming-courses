# Java Project 02: Personal Expense Tracker (Challenge)

Build a small console program that records your daily expenses and shows simple statistics.

## The menu

```text
===== Personal Expense Tracker =====
1. Add Expense
2. View Expenses
3. Show Statistics
4. Exit
Choose an option:
```

1. **Add Expense**: read an amount and store it.
2. **View Expenses**: print every expense you added.
3. **Show Statistics**: total, average, highest, lowest and number of expenses.
4. **Exit**: print `Thank you for using Expense Tracker!` and stop.

## Sample run (from the video)

```text
Choose an option: 3
No expenses to calculate.

Choose an option: 1
Enter expense amount: 24
Expense added successfully!

Choose an option: 3

----- Expense Statistics -----
Total Expenses: 24.0
Average Expense: 24.0
Highest Expense: 24.0
Lowest Expense: 24.0
Number of Expenses: 1

Choose an option: 4
Thank you for using Expense Tracker!
```

Second run: `50` gives `Invalid option. Please try again.`; adding `40` and `60` then option 2 prints:

```text
----- All Expenses -----
1. 40.0
2. 60.0
```

and option 3 prints Total 100.0, Average 50.0, Highest 60.0, Lowest 40.0, Number of Expenses: 2.

## Hint shown in the video (main)

`Scanner input`, `double[] expenses = new double[100];`, `int count = 0;`, `int choice;` and a `do { ... } while (choice != 4);` loop that shows the menu and reads the choice. See `code/Main.java`.

Make sure your program handles the case where there are no expenses yet.

Pause, try it yourself, then watch the solution video.
