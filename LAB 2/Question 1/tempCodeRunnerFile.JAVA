// Superclass P
class P {
    int a = 30; // Superclass instance variable
}

// Child class Q extending P
class Q extends P {
    int a = 50; // Shadowing superclass instance variable
}

// Main Class
public class VariableShadowingDemo {
    public static void main(String[] args) {
        // Step 1: Create an object of child class Q using reference variable q
        Q q = new Q();

        // Step 2: Assign child class object reference to superclass reference variable
        P p = q;

        // Step 3: Print the values accessed via both references
        System.out.println("Value accessed via child reference (q.a): " + q.a);
        System.out.println("Value accessed via superclass reference (p.a): " + p.a);
    }
}