// Lesson 12 - Compound assignment: change a variable and store it in one step
public class Wallet {
    public static void main(String[] args) {
        int money = 100;
        money += 50;      // money = money + 50 -> 150
        money -= 30;      // money = money - 30 -> 120
        money *= 2;       // money = money * 2  -> 240
        System.out.println(money);
        money /= 4;       // money = money / 4  -> 60
        money %= 7;       // money = money % 7  -> 4
        System.out.println(money);

        // Compound operators cast for you:
        int b = 10;
        b += 2.7;         // works: b becomes 12
        // b = b + 2.7;   // error: possible lossy conversion from double to int
        System.out.println(b);
    }
}
