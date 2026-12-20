void main() {
    for (int day = 1; day <= 2; day++) {
        System.out.println("Day " + day);

        for (int task = 1; task <= 3; task++) {
            if (task == 2) {
                continue;
            }
            if (task == 3) {
                break;
            }
            System.out.println("Task " + task);
        }
    }
}
