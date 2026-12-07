import java.util.Arrays;
import java.util.concurrent.RecursiveAction;

public class MergeSortTask extends RecursiveAction {
    private int[] nums;

    public MergeSortTask(int[] nums) {
        this.nums = nums;
    }

    @Override
    protected void compute() {
        if (nums.length <= 1000) { // Small chunk limit
            SequentialMergesort sequential = new SequentialMergesort(nums);
            sequential.mergeSort(nums);
            return;
        }

        int middleIndex = nums.length / 2;
        int[] left = Arrays.copyOfRange(nums, 0, middleIndex);
        int[] right = Arrays.copyOfRange(nums, middleIndex, nums.length);

        MergeSortTask leftTask = new MergeSortTask(left);
        MergeSortTask rightTask = new MergeSortTask(right);

        // dono sub-tasks ko parallel run kar re hain
        invokeAll(leftTask, rightTask);

        // Sort hone ke baad merge karo
        SequentialMergesort merger = new SequentialMergesort(nums);
        merger.merge(left, right, nums);
    }
}