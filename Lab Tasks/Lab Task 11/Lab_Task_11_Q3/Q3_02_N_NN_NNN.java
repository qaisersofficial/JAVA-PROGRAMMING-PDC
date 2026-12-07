import java.util.Scanner;

public class Q3_02_N_NN_NNN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input Number: ");
        String n = sc.next();
        int a = Integer.parseInt(n);
        int b = Integer.parseInt(n + n);
        int c = Integer.parseInt(n + n + n);
        System.out.println(a + " + " + b + " + " + c + " = " + (a + b + c));
        sc.close();
    }
}
