
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

class FactorialTask extends RecursiveTask<Integer> {
    int num;

    FactorialTask(int num) {
        this.num = num;
    }

    protected Integer compute() {
        if (num <= 1) {
            return 1;
        }

        FactorialTask t = new FactorialTask(num - 1);
        t.fork();

        return num * t.join();
    }
}

public class question3 {
    public static void main(String[] args) {
        ForkJoinPool pool = new ForkJoinPool();

        int answer = pool.invoke(new FactorialTask(5));

        System.out.println("Factorial = " + answer);

        pool.shutdown();
    }
}
