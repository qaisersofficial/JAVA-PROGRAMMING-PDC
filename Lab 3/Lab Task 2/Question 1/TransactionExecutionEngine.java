public class TransactionExecutionEngine {

    static class ArrayStack {
        private final int[] stack;
        private int top;
        private final int capacity;

        public ArrayStack(int capacity) {
            this.capacity = capacity;
            this.stack = new int[capacity];
            this.top = -1;
        }

        public void push(int transactionId) {
            if (top == capacity - 1) {
                System.out.println("Stack Overflow: Unable to log transaction " + transactionId);
                return;
            }
            stack[++top] = transactionId;
            System.out.println("Logged Transaction ID: " + transactionId);
        }

        public int pop() {
            if (top == -1) {
                System.out.println("Stack Underflow: Memory empty");
                return -1;
            }
            return stack[top--];
        }

        public void unwindAndDisplay() {
            System.out.println("\n--- Unwinding Transaction Log (LIFO Trace) ---");
            while (top != -1) {
                System.out.println("Inspecting Transaction ID: " + pop());
            }
        }
    }

    public static void main(String[] args) {
        ArrayStack executionEngine = new ArrayStack(5);

        // Simulate pushing transaction IDs into memory
        executionEngine.push(3520);
        executionEngine.push(3521);
        executionEngine.push(3522);
        executionEngine.push(3523);

        // Display contents by unwinding the stack
        executionEngine.unwindAndDisplay();
    }
}