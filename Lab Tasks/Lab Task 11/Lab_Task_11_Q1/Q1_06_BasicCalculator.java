import java.util.Scanner;

public class Q1_06_BasicCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        double a = sc.nextDouble(), b = sc.nextDouble();
        System.out.println("Addition = " + (a + b));
        System.out.println("Multiplication = " + (a * b));
        System.out.println("Subtraction = " + (a - b));
        if (b != 0) {
            System.out.println("Division = " + (a / b));
            System.out.println("Remainder = " + (a % b));
        } else {
            System.out.println("Division and remainder by zero are undefined.");
        }
        sc.close();
    }
}
