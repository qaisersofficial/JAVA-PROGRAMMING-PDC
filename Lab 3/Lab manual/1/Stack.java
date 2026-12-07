public class Stack {
    private int[] elements;
    private int top;

    public Stack() {
        elements = new int[10]; // Initial capacity of the stack
        top = -1;
    }

    public void push(int value) {
        elements[++top] = value;
    }

    public int pop() {
        int value = elements[top];
        elements[top--] = 0;
        return value;
    }

    public String toString() {
        return "Stack: " + java.util.Arrays.toString(java.util.Arrays.copyOf(elements, top + 1));
    }

    static void showPush(Stack stack, int value) {
        stack.push(value);
        System.out.println("Pushed: " + value);
        System.out.println("Stack: " + stack);
    }

    static void showPop(Stack stack) {
        int value = stack.pop();
        System.out.println("Popped: " + value);
        System.out.println("Stack: " + stack);
    }

    public static void main(String[] args) {
        Stack stack = new Stack();
        showPush(stack, 9);
        showPush(stack, 14);
        showPush(stack, 4);
        showPush(stack, 2);

        showPop(stack);
        showPop(stack);
    }
}