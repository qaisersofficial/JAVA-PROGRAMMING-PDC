// import java.util.Scanner;

// public class Integer {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);

//         System.out.print("Enter your name: ");
//         String name = scanner.nextLine();

//         System.out.print("Enter your age: ");
//         int age = scanner.nextInt();

//         System.out.println("Hello, " + name + "! You are " + age + " years old.");

//         scanner.close();
//     }
// }

void main() {
    String className = "BSCYS-F24";
    IO.print("HAANJEE, " + className + "!");
}
// 1: Install JDK 25 using this command
// winget install --id EclipseAdoptium.Temurin.25.JDK --exact --source winget

// 2: Verify the installation

// java -version
// javac -version

// 3: If Java 21 is still active
// Get-ChildItem "C:\Program Files\Eclipse Adoptium"

// If you see a JDK 25 folder, temporarily switch the current VS Code terminal
// to it. Run:
// $env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-25"
// $env:Path = "$env:JAVA_HOME\bin;$env:Path"
// java -version

// write code in java as above then run it in your machine. If you see the
// output "Hello, World!", then you have successfully installed JDK 25 and can
// run Java programs.
