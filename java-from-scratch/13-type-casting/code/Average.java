// Lesson 09 - Casting in division, and parsing text into numbers
public class Average {
    public static void main(String[] args) {
        int sum = 10;
        int count = 4;
        System.out.println(sum / count);              // 2: int / int drops the decimal
        System.out.println((double) sum / count);     // 2.5: cast BEFORE dividing
        System.out.println((double) (sum / count));   // 2.0: too late, already divided

        // Text is not a number. Casting can't fix that: parse it.
        int age = Integer.parseInt("25");
        double rate = Double.parseDouble("9.5");
        System.out.println(age + 1);                  // 26
        System.out.println(rate * 2);                 // 19.0

        // Number -> text
        String text = String.valueOf(25);
        System.out.println(text + 1);                 // 251: text + number = text
    }
}
