import java.util.Scanner;
// import java.security.SecureRandom;

public class Initial {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        /*
         * System.out.println("Java is a popular programming language, created in 1995."
         * );
         * String initialString =
         * "Java is a popular programming language, created in 1995.";
         * System.out.println("The content of String Variable->(initialString) is: " +
         * initialString);
         * System.out.print(initialString);
         * System.out.
         * println("print() and println()   methods in Java are used to print the output to the console. The difference between print() and println() is that print() prints the output on the same line, whereas println() prints the output on a new line."
         * );
         */
        // System.out.print("Enter first number: ");

        // int num1 = scanner.nextInt();
        // System.out.print("Enter second number: ");
        // int num2 = scanner.nextInt();
        // int addition = num1 + num2;
        // // int num3 = 4;
        // // int num3 = scanner.nextInt();
        // int multiplication = num1 * num2;
        // // int num4 = 10, num5 = 5;
        // int subtraction = num1 - num2;
        // int division = num1 / num2;
        // int modulo = num1 % num2;
        // System.out.println("The two number addition is: " + addition);
        // System.out.println("The two number multiplication is: " + multiplication);
        // System.out.println("The two number subtraction is: " + subtraction);
        // System.out.println("The two number division is: " + division);
        // System.out.println("The two number modulo is: " + modulo);
        // String UpperCaseAlphabets = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        // String lowerCaseAlphabets = "abcdefghijklmnopqrstuvwxyz";
        // System.out.println("The content of String Variable->(UpperCaseAlphabets) is:
        // " + UpperCaseAlphabets);
        // System.out.println("The length of String Variable->(UpperCaseAlphabets) is: "
        // + UpperCaseAlphabets.length());
        // System.out.println("The character at index 5 of String
        // Variable->(UpperCaseAlphabets) is: " + UpperCaseAlphabets.charAt(5));
        // System.out.println("The character at index 10 of String
        // Variable->(UpperCaseAlphabets) is: " + UpperCaseAlphabets.charAt(10));
        // System.out.println("The character at index 15 of String
        // Variable->(UpperCaseAlphabets) is: " + UpperCaseAlphabets.charAt(15));
        // System.out.println("The lower case of string Variable->(UpperCaseAlphabets)
        // is: " + UpperCaseAlphabets.toLowerCase());
        // System.out.println("The index of the first occurrence of 'A' in the string
        // Variable->(UpperCaseAlphabets) is: " + UpperCaseAlphabets.indexOf('A'));
        // System.out.println("The content of String Variable->(lowerCaseAlphabets) is:
        // " + lowerCaseAlphabets);
        // System.out.println("The length of String Variable->(lowerCaseAlphabets) is: "
        // + lowerCaseAlphabets.length());
        // System.out.println("The character at index 5 of String
        // Variable->(lowerCaseAlphabets) is: " + lowerCaseAlphabets.charAt(16));
        // System.out.println("The character at index 10 of String
        // Variable->(lowerCaseAlphabets) is: " + lowerCaseAlphabets.charAt(8));
        // System.out.println("The character at index 15 of String
        // Variable->(lowerCaseAlphabets) is: " + lowerCaseAlphabets.charAt(25));
        // System.out.println("The upper case of string Variable->(lowerCaseAlphabets)
        // is: " + lowerCaseAlphabets.toUpperCase());
        // System.out.println("The index of the first occurrence of 'a' in the string
        // Variable->(lowerCaseAlphabets) is: " + lowerCaseAlphabets.indexOf('d'));

        // System.out.println("The result of comparing the two strings is: " +
        // UpperCaseAlphabets.equals(lowerCaseAlphabets));

        // System.out.println(UpperCaseAlphabets + " " + lowerCaseAlphabets); // string
        // concatenation
        // System.out.println(UpperCaseAlphabets.concat(" " + lowerCaseAlphabets)); //
        // string concatenation using concat() method

        // System.out.println("\f We are\n coding in \t Java \t programming\r
        // language.");

        // String message = "We are coding in Java programming language.";
        // System.out.println("message variable contains: " + message);

        // System.out.print("Enter first number: ");
        // int a = scanner.nextInt();
        // System.out.print("Enter second number: ");
        // int b = scanner.nextInt();
        // System.out.println("The max of both value entered is: " + Math.max(a, b));
        // System.out.println("The min of both value entered is: " + Math.min(a, b));
        // System.out.println("The square root of first value entered is: " +
        // Math.sqrt(a));
        // System.out.println("The square root of second value entered is: " +
        // Math.sqrt(b));
        // System.out.println("The power of first value entered to the second value
        // entered is: " + Math.pow(a, b));
        // System.out.println("The absolute value of first value entered is: " +
        // Math.abs(a));
        // System.out.println("The absolute value of second value entered is: " +
        // Math.abs(b));
        // System.out.println("The random number generated is: " + Math.random());
        // System.out.println("The random number generated between 0 and 100 is: " +
        // (int)(Math.random() * 100));
        // System.out.println("The random number generated between 0 and 1000 is: " +
        // (int)(Math.random() * 1000));
        // System.out.println("The random number generated between 0 and 10000 is: " +
        // (int)(Math.random() * 10000));
        // System.out.println("The random number generated between 0 and 100000 is: " +
        // (int)(Math.random() * 100000));

        /*
         * Generate a secure random OTP
         * SecureRandom secureRandom = new SecureRandom();
         * String alphabet =
         * "AB67CDEFGHIJKLMNOPQRSTUVWXYZ12345abcdefghijklmnopqrstuvwxyz089";
         * StringBuilder otpBuilder = new StringBuilder(6);
         * for (int i = 0; i < 6; i++) {
         * otpBuilder.append(alphabet.charAt(secureRandom.nextInt(alphabet.length())));
         * }
         * String otp = otpBuilder.toString();
         * System.out.println("Your OTP is: " + otp);
         */

        /* Calculate electricity bill */
        /*
         * The electricity bill is calculated based on the following slab rates:
         * - First 100 units: Rs. 5/unit
         * - Next 100 units (101-200): Rs. 7/unit
         * - Next 100 units (201-300): Rs. 10/unit
         * - Beyond 300 units: Rs. 15/unit
         */
        // System.out.print("Enter your units: ");
        // int ElectricityUnits = scanner.nextInt();

        // double ElectricityBill = 0.0;
        // if (ElectricityUnits <= 100) {
        // ElectricityBill = ElectricityUnits * 5.0;
        // } else if (ElectricityUnits <= 200) {
        // ElectricityBill = (100 * 5.0) + ((ElectricityUnits - 100) * 7.0);
        // } else if (ElectricityUnits <= 300) {
        // ElectricityBill = (100 * 5.0) + (100 * 7.0) + ((ElectricityUnits - 200) *
        // 10.0);
        // } else {
        // ElectricityBill = (100 * 5.0) + (100 * 7.0) + (100 * 10.0) +
        // ((ElectricityUnits - 300) * 15.0);
        // }
        // double ElectricityBill = ElectricityUnits <= 100 ? ElectricityUnits * 5.0
        // : ElectricityUnits <= 200 ? 500 + (ElectricityUnits - 100) * 7.0
        // : ElectricityUnits <= 300 ? 1200 + (ElectricityUnits - 200) * 10.0
        // : 2200 + (ElectricityUnits - 300) * 15.0;

        // double ElectricityBill;

        // switch (Integer.compare(ElectricityUnits, 100)) {
        // case 0:
        // case 1:
        // ElectricityBill = ElectricityUnits * 5.0;
        // break;
        // default:
        // switch (Integer.compare(ElectricityUnits, 200)) {
        // case 0:
        // case 1:
        // ElectricityBill = 500 + (ElectricityUnits - 100) * 7.0;
        // break;
        // default:
        // switch (Integer.compare(ElectricityUnits, 300)) {
        // case 0:
        // case 1:
        // ElectricityBill = 1200 + (ElectricityUnits - 200) * 10.0;
        // break;
        // default:
        // ElectricityBill = 2200 + (ElectricityUnits - 300) * 15.0;
        // break;
        // }
        // break;
        // }
        // break;
        // }
        // System.out.println("Your electricity bill is: " + ElectricityBill);

        System.out.print("Enter a number to print its table: ");
        int number = scanner.nextInt();
        System.out.print("how much times the table of " + number + " you wanted to  print: ");
        int times = scanner.nextInt();
        for (int i = 1; i <= times; i++) {
        System.out.println(number + " x " + i + " = " + (number * i));
        }

        /* problem: prepare a shop's daily sales report using arrays. */
        // String[] products = new String[] { "Bread", "Milk", "Eggs", "Rice", "Apples" };
        // double[] prices = { 120.0, 180.0, 300.0, 250.0, 220.0 };
        // int[] quantitiesSold = { 8, 12, 5, 7, 10 };
        // double totalSales = 0.0;
        // int bestSellingIndex = 0;

        // System.out.println("Daily Shop Sales Report");
        // System.out.println("-".repeat(50));
        // for (int i = 0; i < products.length; i++) {
        //     double productSales = prices[i] * quantitiesSold[i];
        //     totalSales += productSales;

        //     if (quantitiesSold[i] > quantitiesSold[bestSellingIndex]) {
        //         bestSellingIndex = i;
        //     }

        //     System.out.printf("%-10s Quantity: %2d  Sales: Rs. %.2f%n",
        //             products[i], quantitiesSold[i], productSales);
        // }

        // System.out.printf("Total sales: Rs. %.2f%n", totalSales);
        // System.out.println("Best-selling product: " + products[bestSellingIndex]);

    }
}
