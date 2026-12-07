import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

class EvenCountTask extends RecursiveTask<Integer> {
    int[] array;
    int start;
    int end;
    int threshold = 10;

    EvenCountTask(int[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    protected Integer compute() {
        if (end - start <= threshold) {
            int count = 0;

            for (int i = start; i < end; i++) {
                if (array[i] % 2 == 0) {
                    count++;
                }
            }

            return count;
        }

        int middle = (start + end) / 2;

        EvenCountTask task1 =
            new EvenCountTask(array, start, middle);

        EvenCountTask task2 =
            new EvenCountTask(array, middle, end);

        task1.fork();

        int result2 = task2.compute();
        int result1 = task1.join();

        return result1 + result2;
    }
}

public class question4 {
    public static void main(String[] args) {
        int[] array = {
            1, 2, 3, 4, 5, 6, 7, 8, 9, 10,
            12, 14, 15, 17, 18, 20, 21, 22
        };

        ForkJoinPool pool = new ForkJoinPool();

        int result = pool.invoke(
            new EvenCountTask(array, 0, array.length));

        System.out.println("Even numbers count = " + result);

        pool.shutdown();
    }
}