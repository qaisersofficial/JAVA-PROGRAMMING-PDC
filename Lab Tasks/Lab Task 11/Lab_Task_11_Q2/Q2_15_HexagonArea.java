import java.util.Scanner;

public class Q2_15_HexagonArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter side length: ");
        double s = sc.nextDouble();
        double area = (6 * s * s) / (4 * Math.tan(Math.PI / 6));
        System.out.println("The area of the hexagon is: " + area);
        sc.close();
    }
}
