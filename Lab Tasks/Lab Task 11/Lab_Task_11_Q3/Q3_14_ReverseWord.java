import java.util.Scanner;

public class Q3_14_ReverseWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = sc.nextLine();
        System.out.println(new StringBuilder(word).reverse());
        sc.close();
    }
}
