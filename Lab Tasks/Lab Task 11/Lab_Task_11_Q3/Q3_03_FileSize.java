import java.io.File;
import java.util.Scanner;

public class Q3_03_FileSize {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter file path: ");
        File file = new File(sc.nextLine());
        if (file.exists() && file.isFile())
            System.out.println("File size = " + file.length() + " bytes");
        else
            System.out.println("File does not exist.");
        sc.close();
    }
}
