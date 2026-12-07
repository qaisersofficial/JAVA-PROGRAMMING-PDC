import java.util.Scanner;

public class Q2_02_BinaryAddMultiply {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first binary number: ");
        String x = sc.next();
        System.out.print("Enter second binary number: ");
        String y = sc.next();
        long a = Long.parseLong(x, 2);
        long b = Long.parseLong(y, 2);
        System.out.println("Binary addition = " + Long.toBinaryString(a + b));
        System.out.println("Binary multiplication = " + Long.toBinaryString(a * b));
        sc.close();
    }
}
