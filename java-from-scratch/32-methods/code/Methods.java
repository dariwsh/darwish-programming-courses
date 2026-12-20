public class Methods {

    // A Method: written once, outside main
    static void sayHello() {
        System.out.println("Hello!");
    }

    static void welcome() {
        System.out.println("Welcome!");
    }

    public static void main(String[] args) {
        // Defining a Method is not enough: it runs only when we call it
        sayHello();

        // Reuse: call it as many times as you need
        sayHello();
        sayHello();

        welcome();
        sayHello();
    }
}
