import java.util.Scanner;

public class Q2_09_HexToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a hexadecimal number: ");
        String hex = sc.next();
        System.out.println("Decimal = " + Integer.parseInt(hex, 16));
        sc.close();
    }
}
