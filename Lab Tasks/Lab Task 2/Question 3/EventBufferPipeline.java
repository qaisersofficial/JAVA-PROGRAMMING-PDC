import java.util.LinkedList;
import java.util.Queue;

public class EventBufferPipeline {

    public static void processEventBatch(int[] rawEvents) {
        Queue<java.lang.Integer> eventQueue = new LinkedList<>();

        System.out.println("--- Phase 1: Ingesting Raw Event Batch into Queue Buffer ---");
        for (int eventId : rawEvents) {
            eventQueue.add(java.lang.Integer.valueOf(eventId));
            System.out.println("Enqueued Event ID: " + eventId);
        }

        System.out.println("\n--- Phase 2: Dequeuing and Processing Tasks (FIFO) ---");
        while (!eventQueue.isEmpty()) {
            int currentEvent = eventQueue.poll().intValue();
            System.out.println("Dequeued & Executed Event ID: " + currentEvent);
        }
    }

    public static void main(String[] args) {
        int[] incomingBatch = { 8001, 8002, 8003, 8004, 8005 };
        processEventBatch(incomingBatch);
    }
}