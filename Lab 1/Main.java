import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter your name: ");
            String name = scanner.nextLine();
            System.out.println("Hello, " + name + "!");
            System.out.println("The length of the Variable->(name) is: " + name.length());
            System.out.println("The upper case of the Variable->(name) is: " + name.toUpperCase());
            System.out.println("The lower case of the Variable->(name) is: " + name.toLowerCase());
            System.out.println("The character at index 5 of the Variable->(name) is: " + name.charAt(5));
            System.out.println(
                "The character at index 5 to upper case of the Variable->(name) is: " + name.toUpperCase().charAt(5));
        }
    }
}