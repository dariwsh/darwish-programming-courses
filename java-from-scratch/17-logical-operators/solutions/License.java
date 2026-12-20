// Lesson 13 homework solution (as solved in the video)
void main() {
    int age = 22;
    boolean hasLicense = true;

    System.out.println(age >= 18 && hasLicense);   // true
    System.out.println(age < 18 || hasLicense);    // true
    System.out.println(!hasLicense);               // false

    hasLicense = false;
    System.out.println(hasLicense);                // false (the lines above are not changed)
}
