// Lesson 08 - Data Types: every type in action
public class Types {
    public static void main(String[] args) {
        // Whole numbers: int is the default
        byte level = 100;                     // -128 to 127
        short year = 2000;                    // -32,768 to 32,767
        int age = 25;                         // about +-2.1 billion
        long population = 8_000_000_000L;     // L means long. _ only helps reading

        // Decimals: double is the default
        double price = 9.99;
        float rate = 1.5f;                    // f means float
        System.out.println(0.1 + 0.2);        // 0.30000000000000004: decimals are not exact

        // One character and true/false
        char grade = 'A';                     // single quotes
        boolean isOpen = true;                // no quotes

        // Text (not a primitive)
        String name = "Ahmed";                // double quotes, capital S
        System.out.println("5" + 5);          // 55: text + number = text
        System.out.println(5 + 5);            // 10: number + number = math

        System.out.println(level + " " + year + " " + age + " " + population);
        System.out.println(price + " " + rate + " " + grade + " " + isOpen + " " + name);
    }
}
