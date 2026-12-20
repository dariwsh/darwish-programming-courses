// Lesson 15 - Random numbers: (int) (Math.random() * count) + start
public class Dice {
    public static void main(String[] args) {
        System.out.println(Math.random());              // 0.0 up to (not including) 1.0

        int dice = (int) (Math.random() * 6) + 1;       // 1 to 6
        System.out.println("You rolled: " + dice);

        int min = 10, max = 20;
        int r = (int) (Math.random() * (max - min + 1)) + min;   // 10 to 20
        System.out.println("Between 10 and 20: " + r);
    }
}
