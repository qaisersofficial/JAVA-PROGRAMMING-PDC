public class Q4_03_ExecutionTimeNanos {
    public static void main(String[] args) {
        long start = System.nanoTime();

        // Code whose execution time is being measured
        long sum = 0;
        for (int i = 1; i <= 1_000_000; i++) sum += i;

        long end = System.nanoTime();
        System.out.println("Sum = " + sum);
        System.out.println("Execution time = " + (end - start) + " nanoseconds");
    }
}
