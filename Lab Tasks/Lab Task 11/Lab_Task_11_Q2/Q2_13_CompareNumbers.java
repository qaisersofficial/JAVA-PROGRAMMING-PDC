import java.util.Scanner;

public class Q2_13_CompareNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first integer: ");
        int a = sc.nextInt();
        System.out.print("Enter second integer: ");
        int b = sc.nextInt();

        System.out.println(a + (a != b ? " is not equal to " : " is equal to ") + b);
        System.out.println(a + (a < b ? " is less than " : " is not less than ") + b);
        System.out.println(a + (a <= b ? " is less than or equal to " : " is greater than ") + b);
        System.out.println(a + (a > b ? " is greater than " : " is not greater than ") + b);
        System.out.println(a + (a >= b ? " is greater than or equal to " : " is less than ") + b);
        sc.close();
    }
}
