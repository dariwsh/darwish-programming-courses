// Lesson 11 - Split seconds into hours, minutes and seconds with / and %
public class Time {
    public static void main(String[] args) {
        int seconds = 3725;
        int h = seconds / 3600;           // how many full hours fit
        int m = (seconds % 3600) / 60;    // what's left, in full minutes
        int s = seconds % 60;             // what's left after the minutes
        System.out.println(h + "h " + m + "m " + s + "s");   // 1h 2m 5s
    }
}
