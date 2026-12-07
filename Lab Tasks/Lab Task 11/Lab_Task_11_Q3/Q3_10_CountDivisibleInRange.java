import java.util.Scanner;

public class Q3_10_CountDivisibleInRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter range start, end, and divisor: ");
        int x = sc.nextInt(), y = sc.nextInt(), p = sc.nextInt();
        if (p == 0) {
            System.out.println("Divisor cannot be zero.");
        } else {
            int count = 0;
            for (int i = x; i <= y; i++) if (i % p == 0) count++;
            System.out.println("Count = " + count);
        }
        sc.close();
    }
}
