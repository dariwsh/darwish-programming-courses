// 14 - Strings Part 1 homework solution (as in the video)
void main() {
    String firstName = "Ahmed";
    String lastName = "Darwish";
    String city = "Cairo";
    String fullName = firstName + " " + lastName;

    System.out.println("Full name: " + fullName);
    System.out.println("City: " + city);
    System.out.println("First letter: " + firstName.charAt(0));
    System.out.println("Name length: " + firstName.length());
    System.out.println(fullName.toUpperCase());
    System.out.println(fullName.toLowerCase());

    // String = text (many characters) between " "
    // char = one character between ' '
}
