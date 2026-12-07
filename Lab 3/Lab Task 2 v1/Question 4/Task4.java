import java.util.Stack;

public class Task4 {
    public static void main(String[] args) {
        String name = "Qaiser Ali";
        Stack<Character> nameStack = new Stack<>();

        // Store each letter of the name into the stack
        for (int i = 0; i < name.length(); i++) {
            nameStack.push(name.charAt(i));
        }

        // Display characters from the stack (prints in reverse order due to LIFO)
        System.out.print("Displaying alphabets from stack: ");
        while (!nameStack.isEmpty()) {
            System.out.print(nameStack.pop());
        }
    }
}