import java.util.Stack;

public class HeaderByteReversalModule {

    public static void reverseAndDisplayIdentifier(String identifier) {
        Stack<Character> charStack = new Stack<>();

        // Push each character onto the execution stack
        for (char ch : identifier.toCharArray()) {
            charStack.push(ch);
        }

        StringBuilder reversedIdentifier = new StringBuilder();

        // Pop characters off the stack to reconstruct the string in reverse order
        while (!charStack.isEmpty()) {
            reversedIdentifier.append(charStack.pop());
        }

        System.out.println("Original Identifier String : " + identifier);
        System.out.println("Reversed Output Header     : " + reversedIdentifier.toString());
    }

    public static void main(String[] args) {
        String userHandle = "Qaiser Ali";
        reverseAndDisplayIdentifier(userHandle);
    }
}