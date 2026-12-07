import java.util.Scanner;

public class Q2_16_PolygonArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of sides: ");
        int n = sc.nextInt();
        System.out.print("Enter side length: ");
        double s = sc.nextDouble();
        if (n < 3) {
            System.out.println("A polygon must have at least 3 sides.");
        } else {
            double area = (n * s * s) / (4 * Math.tan(Math.PI / n));
            System.out.println("Area of polygon = " + area);
        }
        sc.close();
    }
}
