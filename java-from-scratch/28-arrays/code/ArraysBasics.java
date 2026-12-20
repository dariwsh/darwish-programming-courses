void main() {
    int[] grades = {80, 90, 75, 100, 85, 100};
    System.out.println(grades[0]);       // 80
    System.out.println(grades[3]);       // 100

    grades[0] = 1000;
    System.out.println(grades[0]);       // 1000
    System.out.println(grades.length);   // 6

    // System.out.println(grades[9]);   // ArrayIndexOutOfBoundsException
}
