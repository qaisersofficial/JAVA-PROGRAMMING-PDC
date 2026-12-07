
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;

class IncrementTask extends RecursiveAction {
    int[] array;
    int start, end;

    IncrementTask(int[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    protected void compute() {
        if (end - start <= 10) {
            for (int i = start; i < end; i++) {
                array[i] = array[i] + 1;
            }
        } else {
            int mid = (start + end) / 2;

            IncrementTask t1 = new IncrementTask(array, start, mid);
            IncrementTask t2 = new IncrementTask(array, mid, end);

            invokeAll(t1, t2);
        }
    }
}

public class question2 {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12};

        ForkJoinPool pool = new ForkJoinPool();
        pool.invoke(new IncrementTask(array, 0, array.length));

        int sum = 0;

        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
            sum = sum + array[i];
        }

        System.out.println("\nSum = " + sum);
        pool.shutdown();
    }
}
