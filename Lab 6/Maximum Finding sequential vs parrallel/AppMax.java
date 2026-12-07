import java.util.Random;
import java.util.concurrent.ForkJoinPool;

public class AppMax {
    public static int THRESHOLD = 0;

    public static void main(String[] args) {
        long[] nums = initializeNums();
        
        // dynamic Threshold based on available CPU Cores
        THRESHOLD = nums.length / Runtime.getRuntime().availableProcessors();

        //sequential Approach Test
        SequentialMaxFind normalMaxFind = new SequentialMaxFind();
        long start = System.currentTimeMillis();
        System.out.println("Sequential Max: " + normalMaxFind.sequentialMaxFinding(nums, nums.length));
        System.out.println("Time taken with sequential approach: " + (System.currentTimeMillis() - start) + "ms");

        //prallel Approach Test (ForkJoinPool)
        ForkJoinPool forkJoinPool = new ForkJoinPool(Runtime.getRuntime().availableProcessors());
        MaximumFindTask findTask = new MaximumFindTask(nums, 0, nums.length);

        start = System.currentTimeMillis();
        System.out.println("Parallel Max: " + forkJoinPool.invoke(findTask));
        System.out.println("Time taken with parallel approach: " + (System.currentTimeMillis() - start) + "ms");
    }

    private static long[] initializeNums() {
        Random random = new Random();
        long[] nums = new long[10000]; // increase this value upto 30 Million numbers
        for (int i = 0; i < nums.length; ++i) {
            nums[i] = random.nextInt(10000000);
        }
        return nums;
    }
}

