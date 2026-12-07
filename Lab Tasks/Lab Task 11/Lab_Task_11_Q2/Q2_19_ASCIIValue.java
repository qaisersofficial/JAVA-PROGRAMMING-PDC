import java.util.Scanner;

public class Q2_19_ASCIIValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any character: ");
        char c = sc.nextLine().charAt(0);
        System.out.println("The ASCII value of " + c + " is: " + (int)c);
        sc.close();
    }
}
