// Lesson 19 - while loops: count up, count down, add up
public class Counter {
    public static void main(String[] args) {
        // Count up: start, check, update
        int i = 1;
        while (i <= 5) {
            System.out.println(i);
            i++;                    // without this, the loop never ends
        }

        // Count down
        int n = 3;
        while (n >= 1) {
            System.out.println(n);
            n--;
        }
        System.out.println("Go!");

        // Add up 1 to 100 with an accumulator
        int k = 1;
        int sum = 0;
        while (k <= 100) {
            sum += k;
            k++;
        }
        System.out.println("Sum: " + sum);   // 5050

        // do / while: the body runs at least once
        int x = 10;
        do {
            System.out.println("x is " + x);
            x++;
        } while (x <= 5);
    }
}
