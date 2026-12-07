import java.util.Scanner;

public class Q2_17_ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input a string: ");
        String s = sc.nextLine();
        System.out.println("Reverse string: " + new StringBuilder(s).reverse());
        sc.close();
    }
}
