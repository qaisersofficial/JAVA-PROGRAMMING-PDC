import java.util.Random;
import java.util.concurrent.ForkJoinPool;

public class AppMerge {
    public static void main(String[] args) {
        int[] numsSeq = initializeNums();
        int[] numsPar = numsSeq.clone();

        // 1. Sequential Sort
        SequentialMergesort mergesort = new SequentialMergesort(numsSeq);
        long start = System.currentTimeMillis();
        mergesort.mergeSort(numsSeq);
        System.out.println("Time taken with sequential sort: " + (System.currentTimeMillis() - start) + "ms");

        // 2. Parallel Sort
        MergeSortTask rootTask = new MergeSortTask(numsPar);
        ForkJoinPool pool = new ForkJoinPool(Runtime.getRuntime().availableProcessors());
        start = System.currentTimeMillis();
        pool.invoke(rootTask);
        System.out.println("Time taken with parallel sort: " + (System.currentTimeMillis() - start) + "ms");
    }

    private static int[] initializeNums() {
        Random random = new Random();
        int[] nums = new int[90000000]; // 10 Million elements
        for (int i = 0; i < nums.length; ++i) {
            nums[i] = random.nextInt(1000);
        }
        return nums;
    }
}