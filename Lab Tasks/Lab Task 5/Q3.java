
import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.*;

public class Q3 {

    static final int THRESHOLD = 1000;

    static class MergeTask extends RecursiveAction {
        int[] arr;
        int left, right;

        MergeTask(int[] arr, int left, int right) {
            this.arr = arr;
            this.left = left;
            this.right = right;
        }

        protected void compute() {
            if (right - left <= THRESHOLD) {
                Arrays.sort(arr, left, right);
                return;
            }

            int mid = (left + right) / 2;

            MergeTask first = new MergeTask(arr, left, mid);
            MergeTask second = new MergeTask(arr, mid, right);

            invokeAll(first, second);
            merge(arr, left, mid, right);
        }
    }

    static void merge(int[] arr, int left, int mid, int right) {
        int[] temp = new int[right - left];
        int i = left, j = mid, k = 0;

        while (i < mid && j < right) {
            if (arr[i] <= arr[j])
                temp[k++] = arr[i++];
            else
                temp[k++] = arr[j++];
        }

        while (i < mid)
            temp[k++] = arr[i++];

        while (j < right)
            temp[k++] = arr[j++];

        System.arraycopy(temp, 0, arr, left, temp.length);
    }
    static void sequentialSort(int[] arr, int left, int right) {
        if (right - left <= 1)
            return;

        int mid = (left + right) / 2;

        sequentialSort(arr, left, mid);
        sequentialSort(arr, mid, right);
        merge(arr, left, mid, right);
    }
    static int[] createArray(int n) {
        int[] arr = new int[n];
        Random random = new Random(10);

        for (int i = 0; i < n; i++)
            arr[i] = random.nextInt(100000);

        return arr;
    }

    static void test(int n, ForkJoinPool pool) {
        int[] original = createArray(n);
        int[] sequential = original.clone();
        int[] parallel = original.clone();

        long start = System.currentTimeMillis();
        sequentialSort(sequential, 0, n);
        long seqTime = System.currentTimeMillis() - start;

        start = System.currentTimeMillis();
        pool.invoke(new MergeTask(parallel, 0, n));
        long parTime = System.currentTimeMillis() - start;

        System.out.println("\nArray Size: " + n);
        System.out.println("Sequential Time: " + seqTime + " ms");
        System.out.println("Parallel Time: " + parTime + " ms");
        System.out.println("Correct: " + Arrays.equals(sequential, parallel));
    }
    public static void main(String[] args) {
        ForkJoinPool pool = new ForkJoinPool();

        test(10000, pool);
        test(10000000, pool);

        pool.shutdown();
    }
}
