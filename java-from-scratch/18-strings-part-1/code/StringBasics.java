// Lesson 14 Part 1 - String basics: index, length, charAt, case, trim, substring
public class StringBasics {
    public static void main(String[] args) {
        String s = "Hello Java";

        // Indexes start at 0. The last index is length() - 1
        System.out.println(s.length());                 // 10 (the space counts)
        System.out.println(s.charAt(0));                // H
        System.out.println(s.charAt(s.length() - 1));   // a

        // Methods give you a NEW String. s itself never changes
        System.out.println(s.toUpperCase());            // HELLO JAVA
        System.out.println(s.toLowerCase());            // hello java
        System.out.println(s);                          // Hello Java

        // trim() removes spaces at the start and end. Methods can be chained
        String answer = "   YES  ";
        System.out.println("[" + answer.trim().toLowerCase() + "]");   // [yes]

        // substring(start) and substring(start, end): end is NOT included
        System.out.println(s.substring(6));             // Java
        System.out.println(s.substring(0, 5));          // Hello

        // Searching
        System.out.println(s.indexOf("Java"));          // 6
        System.out.println(s.indexOf("Python"));        // -1: not found
        System.out.println(s.contains("Java"));         // true
        System.out.println(s.startsWith("He"));         // true
        System.out.println("photo.png".endsWith(".png"));   // true
    }
}
