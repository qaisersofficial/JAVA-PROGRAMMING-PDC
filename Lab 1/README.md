# Lab 1: Java Development Setup

## Install JDK 21 LTS on Windows 11

JDK 21 LTS is recommended for this lab and works well with parallel-computing libraries such as MPJ Express.

1. Open **Command Prompt as Administrator**.
2. Check that Windows Package Manager is available:

	```cmd
	winget --version
	```

3. Search for the latest JDK package:

	```cmd
	winget search Microsoft.OpenJDK
	```

4. Install JDK 21:

	```cmd
	winget install --id Microsoft.OpenJDK.21 --source winget
	```

	Replace the package ID with a newer version if one is shown by the search command. Alternatively, install Eclipse Temurin 21:

	```cmd
	winget install EclipseAdoptium.Temurin.21.JDK
	```

## Configure Environment Variables

1. Search Windows for **Edit the system environment variables** and open it.
2. Select **Environment Variables...**.
3. Under **System variables**, select **New...** and create:

	- **Variable name:** `JAVA_HOME`
	- **Variable value:** Your JDK installation folder, for example `C:\Program Files\Microsoft\jdk-21`.

4. Select the system `Path` variable, choose **Edit**, select **New**, and add:

	```text
	%JAVA_HOME%\bin
	```

5. Select **OK** on all dialogs.

##  Verify the Installation

Close and reopen Command Prompt, then run:

```cmd
java -version
javac -version
```

Both commands should display JDK 21.

## Configure Visual Studio Code

1. Open VS Code and select **Extensions** (`Ctrl+Shift+X`).
2. Install **Extension Pack for Java** by Microsoft.
3. Press `Ctrl+Shift+P`, run **Java: Configure Java Runtime**, and confirm that JDK 21 is detected.

## Test Your Setup

1. Create and open a folder such as `PDC_Lab_Week01` in VS Code.
2. Create `LabTask1.java` with this program:

```java
public class LabTask1 {
	 public static void main(String[] args) {
		  String original = "Parallel Computing";
		  String reversed = new StringBuilder(original).reverse().toString();
		  System.out.println("Reversed: " + reversed);
	 }
}
```

3. Select **Run** above `main()` or press `F5` to execute the program.

## What Is the JDK?

The **Java Development Kit (JDK)** is a collection of tools for developing, compiling, testing, and running Java applications. It includes the Java compiler (`javac`), the Java Virtual Machine (JVM), standard libraries, and tools such as `jar` and `javadoc`.

The compiler converts Java source code into bytecode. The JVM then runs that bytecode, allowing the same program to work on different operating systems. This is the basis of Java's principle: **“Write Once, Run Anywhere.”**

## History and Popularity of Java

Java was created at Sun Microsystems in the early 1990s by a team led by James Gosling. It was originally called **Oak** and was designed for embedded devices. Sun Microsystems released Java publicly in 1995.

Java became popular because it is portable, secure, object-oriented, and suitable for networked and multithreaded applications. Its automatic memory management, extensive standard libraries, large developer community, and support for enterprise software also contributed to its success. Oracle acquired Sun Microsystems in 2010 and continued Java's development. Today, OpenJDK is the main open-source Java project, and JDK distributions are provided by organizations such as Oracle, Microsoft, and Eclipse Adoptium.

## Real-Time Example: Online Banking

An online banking system can use Java to manage logins, account balances, fund transfers, and transaction history. Developers write the application using the JDK, compile it with `javac`, and run it on servers using the JVM.

When a customer transfers money, the Java application can verify the request, update the database, and send a confirmation. At the same time, the JVM can serve many other customers. This demonstrates why Java is useful for reliable, secure, and scalable applications.

