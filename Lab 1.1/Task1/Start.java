import java.util.Scanner;
import java.security.SecureRandom;

public class Start {
    public static void main(String[] args) {
        // int x = 15;
        // String name = "Qaiser";
        // System.out.println("The square root of x: " + Math.sqrt(x));
        // System.out.println(name.charAt(3) );
        // System.out.println(5+3);
        // System.out.println(5-3);
        // System.out.println(5*3);
        //
        //
        // System.out.print("Enter 1st Number: " );
        // int value1 = scanner.nextInt();

        // System.out.print("Enter 2nd Number: " );
        // int value2 = scanner.nextInt();
        // int addition = value1 + value2;
        // System.out.println("The addition of " + value1 + " and " + value2 + " is: " +
        // addition );

        // int subtraction = value1 - value2;
        // System.out.println("The subtraction of " + value1 + " and " + value2 + " is:
        // " + subtraction );

        // int subtraction = value1 + value2;
        // System.out.println("The subtraction of " + value1 + " and " + value2 + " is:
        // " + subtraction );

        // 2*1 = 2
        // 2*2 =4
        // Scanner scanner = new Scanner(System.in);
        // System.out.print("Enter Multiplier: " );
        // int Multiplier = scanner.nextInt();
        // System.out.print("Enter Multiplicant: " );
        // int Multiplicant =scanner.nextInt() ;

        // for(int i = 1; i<=Multiplicant; i++ ){
        // int TableAnswer = Multiplier * i;
        // System.out.println(Multiplier + " * " + i + " = " + (TableAnswer));
        // }

        SecureRandom secureRandom = new SecureRandom();
        String alphabetsString = "12345abcdefgcigklpnoptrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ9876";

        StringBuilder otpBuilder = new StringBuilder(6);

        for (int i = 0; i < 6; i++) {
            otpBuilder.append(alphabetsString.charAt(secureRandom.nextInt(alphabetsString.length())));
        }
        String otp = otpBuilder.toString();

        System.out.println("This is your OTP: " + otp + "\n Don't share it with Hamza!");
    }
}
