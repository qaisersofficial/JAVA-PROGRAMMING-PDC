
import java.util.Random;
import java.util.concurrent.*;

public class Q2 {

    static class SumTask extends RecursiveTask<Long> {
        int[] arr;
        int start, end, threshold;

        SumTask(int[] arr, int start, int end, int threshold) {
            this.arr = arr;
            this.start = start;
            this.end = end;
            this.threshold = threshold;
        }

        protected Long compute() {
            if (end - start <= threshold) {
                long sum = 0;
                for (int i = start; i < end; i++)
                    sum += arr[i];
                return sum;
            }

            int mid = (start + end) / 2;
            SumTask left = new SumTask(arr, start, mid, threshold);
            SumTask right = new SumTask(arr, mid, end, threshold);

            left.fork();
            long rightSum = right.compute();
            return left.join() + rightSum;
        }
    }

    public static void main(String[] args) {
        int n = 50_000_000;
        int[] arr = new int[n];
        Random random = new Random(10);

        for (int i = 0; i < n; i++)
            arr[i] = random.nextInt(100);

        long start = System.currentTimeMillis();
        long expected = 0;

        for (int x : arr)
            expected += x;

        System.out.println("Sequential Sum: " + expected);
        System.out.println("Sequential Time: "
                + (System.currentTimeMillis() - start) + " ms");

        int processors = Runtime.getRuntime().availableProcessors();
        int dynamicThreshold = Math.max(1, n / (processors * 4));

        int[] thresholds = {
            1000, 50000, 1000000, dynamicThreshold
        };

        ForkJoinPool pool = new ForkJoinPool();

        for (int t : thresholds) {
            start = System.currentTimeMillis();

            long result = pool.invoke(
                new SumTask(arr, 0, n, t)
            );

            long time = System.currentTimeMillis() - start;

            System.out.println("\nThreshold: " + t);
            System.out.println("Sum: " + result);
            System.out.println("Time: " + time + " ms");
            System.out.println("Correct: " + (result == expected));
        }

        pool.shutdown();
    }
}
