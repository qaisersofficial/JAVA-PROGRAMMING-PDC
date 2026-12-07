
import java.util.HashMap;
import java.util.Map;
import java.util.Collections;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class SynchronizedStudentMap {
    public static void main(String[] args) throws InterruptedException {

        Map<String, Integer> students =
                Collections.synchronizedMap(new HashMap<String, Integer>());

        ExecutorService executor = Executors.newFixedThreadPool(3);

        long startTime = System.currentTimeMillis();

        for (int t = 1; t <= 3; t++) {
            final int threadNumber = t;

            executor.execute(() -> {
                for (int i = 1; i <= 100; i++) {
                    String name = "Student" + threadNumber + "_" + i;
                    students.put(name, i);
                }
            });
        }

        executor.shutdown();

        // Wait for all threads to finish
        executor.awaitTermination(1, TimeUnit.MINUTES);

        long endTime = System.currentTimeMillis();

        // Display results
        System.out.println("Total Students: " + students.size());
        System.out.println("Expected Entries: 300");
        System.out.println("Actual Entries: " + students.size());
        System.out.println("Execution Time: "
                + (endTime - startTime) + " milliseconds");

        System.out.println("\nStudent Records:");
        synchronized (students) {
            for (String name : students.keySet()) {
                System.out.println(name + " : " + students.get(name));
            }
        }
    }
}
