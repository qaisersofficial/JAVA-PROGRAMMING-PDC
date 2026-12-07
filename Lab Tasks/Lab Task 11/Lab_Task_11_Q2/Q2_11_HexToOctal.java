import java.util.Scanner;

public class Q2_11_HexToOctal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a hexadecimal number: ");
        String hex = sc.next();
        int decimal = Integer.parseInt(hex, 16);
        System.out.println("Octal = " + Integer.toOctalString(decimal));
        sc.close();
    }
}
