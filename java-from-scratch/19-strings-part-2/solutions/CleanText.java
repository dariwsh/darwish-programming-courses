// 14 - Strings Part 2 homework solution (as in the video)
void main() {
    String text = "   Learn Java Programming   ";
    String cleanText = text.trim();

    System.out.println(cleanText);
    System.out.println(cleanText.length());
    System.out.println(cleanText.charAt(0));
    System.out.println(cleanText.contains("Java"));
    System.out.println(cleanText.indexOf("Programming"));
    System.out.println(cleanText.substring(6, 10));
    System.out.println(cleanText.replace("Java", "Python"));
    System.out.println(cleanText.equalsIgnoreCase("learn java programming"));
}
