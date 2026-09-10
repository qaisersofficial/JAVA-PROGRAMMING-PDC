/**
 *  example of Java data types.
 *
 * Java is called "write once, run everywhere" because the Java compiler
 * converts this source code into platform-independent bytecode. A compatible
 * Java Virtual Machine (JVM) can run that bytecode on Windows, Linux, macOS,
 * or another supported platform.
 */
public class Types {
	public static void main(String[] args) {
		// A variable is a named place for a value. Its data type describes the
		// kind of value it can hold. These represent a food-delivery order.
		int orderId = 426;              // whole number: order identifier
		double price = 1499.50;         // decimal number: order price
		int quantity = 2;               // whole number: items ordered
		boolean delivered = false;      // true or false: delivery status
		char customerInitial = 'A';     // one character: customer initial
		String customerName = "Ayeshaa"; // text: customer's name (reference type)

		System.out.println("Java data types, size, and range");
		System.out.println("byte    : 8 bits   | -128 to 127");
		System.out.println("short   : 16 bits  | -32,768 to 32,767");
		System.out.println("int     : 32 bits  | -2^31 to 2^31 - 1");
		System.out.println("long    : 64 bits  | -2^63 to 2^63 - 1");
		System.out.println("float   : 32 bits  | approximately +/-3.4E38");
		System.out.println("double  : 64 bits  | approximately +/-1.7E308");
		System.out.println("char    : 16 bits  | 0 to 65,535 (UTF-16 character)");
		System.out.println("boolean : true or false (size is JVM-dependent)");
		System.out.println("String  : reference type; size depends on its text");

		// Java provides exact limits through wrapper classes.
		System.out.println("\nExact numeric limits:");
		System.out.println("byte: " + Byte.MIN_VALUE + " to " + Byte.MAX_VALUE);
		System.out.println("short: " + Short.MIN_VALUE + " to " + Short.MAX_VALUE);
		// System.out.println("int: " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);
		System.out.println("long: " + Long.MIN_VALUE + " to " + Long.MAX_VALUE);
		System.out.println("float: " + -Float.MAX_VALUE + " to " + Float.MAX_VALUE);
		System.out.println("double: " + -Double.MAX_VALUE + " to " + Double.MAX_VALUE);

		System.out.println("\nOrder: " + orderId + ", " + customerName
				+ ", " + quantity + " item(s), Rs. " + price
				+ ", delivered: " + delivered + ", initial: " + customerInitial);
	}
}