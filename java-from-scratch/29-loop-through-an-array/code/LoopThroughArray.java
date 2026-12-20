void main() {
    int[] grades = {80, 90, 75, 100, 85};

    // print every element
    for (int i = 0; i < grades.length; i++) {
        System.out.println(grades[i]);
    }

    // names with their number
    String[] names = {"Ahmed", "Mohamed", "Darwish"};
    for (int i = 0; i < names.length; i++) {
        System.out.println("name " + (i + 1) + " " + names[i]);
    }

    // sum
    int sum = 0;
    for (int i = 0; i < grades.length; i++) {
        sum = sum + grades[i];
    }
    System.out.println(sum);            // 430

    // for each
    for (int g : grades) {
        System.out.println(g);
    }
}
