import java.util.LinkedList;
import java.util.Queue;

public class Task3 {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50}; 
        // Array of size N
        int N = arr.length;

        Queue<Integer> queue = new LinkedList<>();

        // 1. Enqueue array elements into the queue
        System.out.println("--- Enqueuing Elements ---");
        for (int i = 0; i < N; i++) {
            queue.add(arr[i]);
            System.out.println("Enqueued: " + arr[i]);
        }

        // 2. Dequeue elements from the queue
        System.out.println("\n--- Dequeuing Elements ---");
        while (!queue.isEmpty()) {
            int removedElement = queue.remove();
            System.out.println("Dequeued: " + removedElement);
        }
    }
}