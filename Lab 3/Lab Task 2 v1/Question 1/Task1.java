// Push Numbers into a Stack and Print Using Arrays
public class Task1 {
    static class ArrayStack {
        int[] stack = new int[5]; // fixed size array
        int top = -1;             // stack pointer initialized to -1

        // push method to add an element to the stack
        void push(int value) {
            if (top == stack.length - 1) {
                System.out.println("Stack Overflow!");
                return;
            }
            top++;
            stack[top] = value;
            System.out.println(value + " pushed onto the stack at top " + top);
        }

        // display stack elements
        void printStack() {
            if (top == -1) {
                System.out.println("Stack is empty.");
                return;
            }
            System.out.println("\nStack Elements (Top to Bottom):");
            for (int i = top; i >= 0; i--) {
                System.out.println("top " + i + ": " + stack[i]);
            }
        }
    }

    public static void main(String[] args) {
        ArrayStack stack_a = new ArrayStack();

        // pushing numbers into the stack
        System.out.println("Pushing numbers into the stack:");
        stack_a.push(10);
        stack_a.push(20);
        stack_a.push(30);
        stack_a.push(40);
        System.out.println();

        // Printing stack elements
        System.out.println("Printing stack elements:");
        stack_a.printStack();
    }
}