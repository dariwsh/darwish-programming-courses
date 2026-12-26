public class Points {
    record Point(int x, int y) {}
    public static void main(String[] args) {
        int n = 10_000_000;
        Point[] arr = new Point[n];
        for (int i = 0; i < n; i++) arr[i] = new Point(i, i);
        Runtime rt = Runtime.getRuntime();
        for (int k = 0; k < 3; k++) System.gc();
        long used = rt.totalMemory() - rt.freeMemory();
        System.out.printf("10M Point objects -> heap used: %d MB%n", used / (1024 * 1024));
        System.out.println(arr[n - 1]);
    }
}
