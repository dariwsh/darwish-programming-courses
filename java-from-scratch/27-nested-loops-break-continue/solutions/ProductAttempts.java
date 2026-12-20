void main() {
    for (int product = 1; product <= 3; product++) {
        for (int attempt = 1; attempt <= 3; attempt++) {
            if (attempt == 2) {
                continue;
            }
            if (attempt == 3) {
                break;
            }
            System.out.println("Product " + product + ", Attempt " + attempt);
        }
    }
}
