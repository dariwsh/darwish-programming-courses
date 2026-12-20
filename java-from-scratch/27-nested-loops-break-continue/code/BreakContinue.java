void main() {
    // break: stop the loop at 3
    for (int i = 1; i <= 5; i++) {
        if (i == 3) {
            break;
        }
        System.out.println(i);          // 1 2
    }

    // continue: skip 3 only
    for (int i = 1; i <= 5; i++) {
        if (i == 3) {
            continue;
        }
        System.out.println(i);          // 1 2 4 5
    }
}
