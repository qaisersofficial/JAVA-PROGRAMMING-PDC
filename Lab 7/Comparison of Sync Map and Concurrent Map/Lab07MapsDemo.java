
import java.util.Collections;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Lab07MapsDemo {

    static final int THREAD_COUNT = 100;
    static final long OPERATIONS = 100000; 

    public static void main(String[] args)
            throws InterruptedException {

        Map<String, Integer> hashTable = new Hashtable<>();

        Map<String, Integer> synchronizedMap = Collections.synchronizedMap(new HashMap<String, Integer>());

        Map<String, Integer> concurrentMap = new ConcurrentHashMap<>();

        testMap("Hashtable", hashTable);
        testMap("Synchronized Map", synchronizedMap);
        testMap("ConcurrentHashMap", concurrentMap);
    }

    public static void testMap(
            String name, Map<String, Integer> map)
            throws InterruptedException {

        ExecutorService executor = Executors.newFixedThreadPool(THREAD_COUNT);

        long startTime = System.nanoTime();

        for (int t = 0; t < THREAD_COUNT; t++) {

            final int threadNumber = t;

            executor.execute(() -> {

                for (int i = 0; i < OPERATIONS; i++) {

                    String key = "Student-" + threadNumber + "-" + i;

                    map.put(key, i);

                    Integer value = map.get(key);
                }
            });
        }

        executor.shutdown();

        boolean finished = executor.awaitTermination(1, TimeUnit.MINUTES);

        long endTime = System.nanoTime();

        if (!finished) {
            executor.shutdownNow();
            System.out.println(name + ": Tasks timed out.");
            return;
        }

        long timeTakenMs = (endTime - startTime) / 1_000_000;

        System.out.println("\nMap: " + name);
        System.out.println("Threads: " + THREAD_COUNT);
        System.out.println("Expected entries: " + (THREAD_COUNT * OPERATIONS));
        System.out.println("Actual entries: " + map.size());
        System.out.println("Time taken: " + timeTakenMs + " ms");
    }
}