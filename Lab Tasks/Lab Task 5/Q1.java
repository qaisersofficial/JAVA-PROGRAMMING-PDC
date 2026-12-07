
import java.util.Random;
import java.util.concurrent.*;

public class Q1 {

    static class SumTask extends RecursiveTask<Long> {
        long[] arr;
        int start, end, threshold;

        SumTask(long[] arr, int start, int end, int threshold) {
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
        int n = 20_000_000;
        long[] arr = new long[n];
        Random random = new Random(10);

        for (int i = 0; i < n; i++)
            arr[i] = random.nextInt(100);

        long start = System.currentTimeMillis();
        long sum1 = 0;
        for (long x : arr)
            sum1 += x;
        long sequentialTime = System.currentTimeMillis() - start;

        int processors = Runtime.getRuntime().availableProcessors();
        int threshold = Math.max(1, n / processors);

        ForkJoinPool pool = new ForkJoinPool();
        start = System.currentTimeMillis();
        long sum2 = pool.invoke(new SumTask(arr, 0, n, threshold));
        long parallelTime = System.currentTimeMillis() - start;

        System.out.println("Sequential Sum: " + sum1);
        System.out.println("Sequential Time: " + sequentialTime + " ms");
        System.out.println("Parallel Sum: " + sum2);
        System.out.println("Parallel Time: " + parallelTime + " ms");
        System.out.println("Processors: " + processors);

        pool.shutdown();
    }
}
