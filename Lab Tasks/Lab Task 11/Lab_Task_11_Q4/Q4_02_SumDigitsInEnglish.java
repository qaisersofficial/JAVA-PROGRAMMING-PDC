import java.util.Scanner;

public class Q4_02_SumDigitsInEnglish {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] names = {"zero", "one", "two", "three", "four",
                "five", "six", "seven", "eight", "nine"};
        System.out.print("Enter an integer: ");
        long n = Math.abs(sc.nextLong());
        long temp = n;
        int sum = 0;
        while (temp > 0) {
            sum += temp % 10;
            temp /= 10;
        }
        System.out.println("Sum of digits = " + sum);
        String digits = String.valueOf(sum);
        System.out.print("In English: ");
        for (int i = 0; i < digits.length(); i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(names[digits.charAt(i) - '0']);
        }
        System.out.println();
        sc.close();
    }
}
