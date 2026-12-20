public class CalculateArea {

    static double calculateArea(double length, double width) {
        return length * width;
    }

    public static void main(String[] args) {
        double area = calculateArea(5.0, 3.0);
        System.out.println("Area = " + area);
    }
}
