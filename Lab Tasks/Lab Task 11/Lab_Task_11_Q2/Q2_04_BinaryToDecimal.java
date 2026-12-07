import java.util.Scanner;

public class Q2_04_BinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        String binary = sc.next();
        System.out.println("Decimal = " + Integer.parseInt(binary, 2));
        sc.close();
    }
}
