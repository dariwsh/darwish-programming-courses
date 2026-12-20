// Lesson 07 Part 1 - Variables: create them, use them, change them
public class Variables {
    public static void main(String[] args) {
        // Initialization: type + name + value in one line
        int age = 25;
        System.out.println(age);        // no quotes: prints the value 25
        System.out.println("age");      // quotes: prints the text age

        // Declaration first, assignment later
        int score;                      // declaration: the box exists, no value yet
        score = 90;                     // assignment: no type this time
        System.out.println(score);

        // Change the value: the old value is replaced
        score = 80;
        score = score + 10;             // read 80, add 10, store 90
        System.out.println(score);

        // + joins text and variables (concatenation)
        String name = "Ahmed";
        System.out.println("Name: " + name);
        System.out.println(name + " is " + age + " years old");
    }
}
