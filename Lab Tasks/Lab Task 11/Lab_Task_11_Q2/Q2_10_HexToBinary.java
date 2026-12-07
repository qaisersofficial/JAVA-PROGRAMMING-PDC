import java.util.Scanner;

public class Q2_10_HexToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a hexadecimal number: ");
        String hex = sc.next();
        int decimal = Integer.parseInt(hex, 16);
        System.out.println("Binary = " + Integer.toBinaryString(decimal));
        sc.close();
    }
}
