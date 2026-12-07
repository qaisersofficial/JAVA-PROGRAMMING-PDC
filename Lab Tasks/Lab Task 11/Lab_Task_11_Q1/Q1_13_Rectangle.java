import java.util.Scanner;

public class Q1_13_Rectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter height: ");
        double h = sc.nextDouble();
        System.out.print("Enter width: ");
        double w = sc.nextDouble();
        System.out.println("Area = " + (h * w));
        System.out.println("Perimeter = " + (2 * (h + w)));
        sc.close();
    }
}
