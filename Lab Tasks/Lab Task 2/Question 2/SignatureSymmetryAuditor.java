import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class SignatureSymmetryAuditor {

    public static boolean verifyPayloadSymmetry(String payload) {
        Stack<Character> stack = new Stack<>();
        Queue<Character> queue = new LinkedList<>();

        // Sanitize string to focus strictly on alphanumeric characters
        String cleanedPayload = payload.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        // Populate both LIFO (Stack) and FIFO (Queue) data structures concurrently
        for (char ch : cleanedPayload.toCharArray()) {
            stack.push(ch);
            queue.add(ch);
        }

        // Compare elements simultaneously
        while (!stack.isEmpty() && !queue.isEmpty()) {
            if (!stack.pop().equals(queue.poll())) {
                return false; // Character mismatch found
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String testPayload1 = "Rotator";
        String testPayload2 = "EnterpriseSystem";

        System.out.println("Payload: '" + testPayload1 + "' | Valid Symmetric Signature: " 
                           + verifyPayloadSymmetry(testPayload1));
        System.out.println("Payload: '" + testPayload2 + "' | Valid Symmetric Signature: " 
                           + verifyPayloadSymmetry(testPayload2));
    }
}