import java.util.Scanner;

public class Q3_16_FirstHalfEvenString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an even-length string: ");
        String s = sc.nextLine();
        if (s.length() % 2 == 0)
            System.out.println("First half = " + s.substring(0, s.length() / 2));
        else
            System.out.println("The string length must be even.");
        sc.close();
    }
}
