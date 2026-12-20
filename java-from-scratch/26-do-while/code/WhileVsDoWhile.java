void main() {
    int x = 10;
    while (x < 5) {
        System.out.println("Hello");   // never runs
    }

    int y = 10;
    do {
        System.out.println("Hello");   // runs once
    } while (y < 5);
}
