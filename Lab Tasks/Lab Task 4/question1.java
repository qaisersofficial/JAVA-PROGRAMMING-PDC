
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;

class MultiplyTask extends RecursiveAction {
    int[] array;
    int number;
    int start, end, threshold;

    MultiplyTask(int[] array, int number, int start, int end, int threshold) {
        this.array = array;
        this.number = number;
        this.start = start;
        this.end = end;
        this.threshold = threshold;
    }

    protected void compute() {
        if (end - start <= threshold) {
            for (int i = start; i < end; i++) {
                array[i] *= number;
            }
        } else {
            int mid = (start + end) / 2;

            MultiplyTask t1 = new MultiplyTask(array, number, start, mid, threshold);
            MultiplyTask t2 = new MultiplyTask(array, number, mid, end, threshold);

            invokeAll(t1, t2);
        }
    }
}

public class question1 {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8};
        int number = 3;
        int threshold = 2;

        ForkJoinPool pool = new ForkJoinPool();
        pool.invoke(new MultiplyTask(array, number, 0, array.length, threshold));

        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }

        pool.shutdown();
    }
}
