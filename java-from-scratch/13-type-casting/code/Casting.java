// Lesson 09 - Type Casting: widening and narrowing
public class Casting {
    public static void main(String[] args) {
        // Widening (implicit): small type -> big type, Java does it for you
        int x = 7;
        double d = x;
        System.out.println(d);              // 7.0

        // Narrowing (explicit): big type -> small type, you write (type)
        double price = 9.99;
        int whole = (int) price;            // cuts the decimal, does NOT round
        System.out.println(whole);          // 9

        // A value too big for the smaller type wraps around
        int big = 300;
        byte small = (byte) big;
        System.out.println(small);          // 44

        // char <-> int: every character has a number (Unicode)
        char letter = 'A';
        int code = letter;                  // widening: 65
        System.out.println(code);
        System.out.println((char) 66);      // narrowing: B
        System.out.println((char) (letter + 1));   // B
    }
}
