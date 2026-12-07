import java.util.Scanner;

public class Q3_09_SecondsToTime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input seconds: ");
        int total = sc.nextInt();
        int h = total / 3600;
        int m = (total % 3600) / 60;
        int s = total % 60;
        System.out.printf("%02d:%02d:%02d%n", h, m, s);
        sc.close();
    }
}
