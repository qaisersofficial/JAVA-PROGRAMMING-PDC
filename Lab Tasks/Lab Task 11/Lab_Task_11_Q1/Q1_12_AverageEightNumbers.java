import java.util.Scanner;

public class Q1_12_AverageEightNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double sum = 0;
        for (int i = 1; i <= 8; i++) {
            System.out.print("Enter number " + i + ": ");
            sum += sc.nextDouble();
        }
        System.out.println("Average = " + (sum / 8));
        sc.close();
    }
}
