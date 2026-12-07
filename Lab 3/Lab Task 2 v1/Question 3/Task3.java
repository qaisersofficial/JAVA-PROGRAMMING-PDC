import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int N = scanner.nextInt();
        int[] arr = new int[N];

        for (int i = 0; i < N; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = scanner.nextInt();
        }

        Queue<Integer> queue = new LinkedList<>();

        // 1. Enqueue array elements into the queue
        System.out.println("--- Enqueuing Elements ---");
        for (int i = 0; i < N; i++) {
            queue.add(Integer.valueOf(arr[i]));
            System.out.println("Enqueued: " + arr[i] + " at index " + i);
        }

        // 2. Dequeue elements from the queue
        System.out.println("\n--- Dequeuing Elements ---");
        while (!queue.isEmpty()) {
            int removedElement = queue.remove().intValue();
            System.out.println("Dequeued: " + removedElement + " from index " + (N - queue.size() - 1));
        }

        scanner.close();
    }
}