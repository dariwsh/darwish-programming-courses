// Lesson 18 - switch: classic, fall-through, and the modern ->
public class Days {
    public static void main(String[] args) {
        int day = 3;

        // Classic switch: end every case with break
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            default:
                System.out.println("Another day");   // like else
        }

        // Grouped cases: empty cases fall into the next one on purpose
        switch (day) {
            case 1: case 2: case 3: case 4: case 5:
                System.out.println("Work day");
                break;
            case 6: case 7:
                System.out.println("Weekend!");
                break;
        }

        // Modern switch with -> : no break needed, never falls through
        switch (day) {
            case 1, 2, 3, 4, 5 -> System.out.println("Work day");
            case 6, 7 -> System.out.println("Weekend!");
            default -> System.out.println("Not a day");
        }

        // A switch expression gives back a value. default is a must here.
        String name = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            default -> "Unknown";
        };
        System.out.println(name);
    }
}
