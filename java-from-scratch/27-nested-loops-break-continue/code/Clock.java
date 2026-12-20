// Lesson 21 - A clock: for every hour, the minutes run all the way
public class Clock {
    public static void main(String[] args) {
        int count = 0;
        for (int hour = 0; hour < 2; hour++) {
            for (int minute = 0; minute < 60; minute += 15) {
                System.out.printf("%02d:%02d%n", hour, minute);   // %02d adds a leading 0
                count++;
            }
        }
        System.out.println("Times printed: " + count);   // 2 x 4 = 8
    }
}
