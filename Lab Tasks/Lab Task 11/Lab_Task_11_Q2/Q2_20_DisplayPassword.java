import java.util.Scanner;

public class Q2_20_DisplayPassword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter password: ");
        String password = sc.nextLine();
        System.out.println("Password: " + password);
        sc.close();
    }
}
