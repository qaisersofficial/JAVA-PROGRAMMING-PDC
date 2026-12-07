import java.util.Scanner;

public class Q2_07_OctalToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an octal number: ");
        String octal = sc.next();
        System.out.println("Decimal = " + Integer.parseInt(octal, 8));
        sc.close();
    }
}
