// Lesson 14 Part 2 - Compare, replace, empty vs blank, immutability
public class StringTools {
    public static void main(String[] args) {
        // Comparing text
        String typed = "JAVA";
        System.out.println(typed.equals("java"));             // false: capitals matter
        System.out.println(typed.equalsIgnoreCase("java"));   // true
        System.out.println("apple".compareTo("banana"));      // negative: apple comes first
        System.out.println("b".compareTo("a"));               // positive: b comes after
        System.out.println("a".compareTo("a"));               // 0: the same

        // replace changes every match and gives a NEW String
        String s = "I love Python";
        System.out.println(s.replace("Python", "Java"));       // I love Java
        System.out.println("banana".replace('a', 'o'));        // bonono

        // Empty vs blank
        System.out.println("".isEmpty());       // true
        System.out.println("   ".isEmpty());    // false: it has 3 spaces
        System.out.println("   ".isBlank());    // true: only spaces

        // Strings are immutable: save the result or it's lost
        String name = "ahmed";
        name.toUpperCase();                     // the new String is thrown away
        System.out.println(name);               // ahmed
        name = name.toUpperCase();
        System.out.println(name);               // AHMED
    }
}
