public class Same {
    public static void main(String[] args) {
        Integer i = 1, j = 1;
        Integer x = 1996, y = 1996;
        System.out.println("1 == 1       -> " + (i == j));
        System.out.println("1996 == 1996 -> " + (x == y));
        System.out.println("equals       -> " + x.equals(y));
    }
}
