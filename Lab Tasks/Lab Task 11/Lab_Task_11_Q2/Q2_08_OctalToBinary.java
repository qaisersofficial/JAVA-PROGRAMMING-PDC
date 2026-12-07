import java.util.Scanner;

public class Q2_08_OctalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an octal number: ");
        String octal = sc.next();
        int decimal = Integer.parseInt(octal, 8);
        System.out.println("Binary = " + Integer.toBinaryString(decimal));
        sc.close();
    }
}
