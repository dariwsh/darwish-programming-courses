void main() {
    int[] numbers = {500, 1000, 1500, 2000, 2500};
    int sum = 0;

    for (int i = 0; i < numbers.length; i++) {
        System.out.println(numbers[i]);
        sum = sum + numbers[i];
    }
    System.out.println(sum);            // 7500

    for (int n : numbers) {
        System.out.println(n);
    }
}
