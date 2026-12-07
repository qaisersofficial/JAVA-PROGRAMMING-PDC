import java.util.Scanner;

public class Q4_08_SquareRoot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input a positive integer: ");
        double n = sc.nextDouble();
        if (n < 0) System.out.println("A real square root is not defined for negative numbers.");
        else System.out.println("Square root of " + n + " is: " + Math.sqrt(n));
        sc.close();
    }
}
