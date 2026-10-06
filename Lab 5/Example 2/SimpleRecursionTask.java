import java.util.concurrent.RecursiveTask;

public class SimpleRecursionTask extends RecursiveTask<Integer> {

    private int simulatework;

    public SimpleRecursionTask(int simulatework) {
        this.simulatework = simulatework;
    }

    @Override
    protected Integer compute() {

        if (simulatework > 100) {

            SimpleRecursionTask task1 = new SimpleRecursionTask(simulatework / 2);

            SimpleRecursionTask task2 = new SimpleRecursionTask(simulatework / 2);

            task1.fork();
            task2.fork();

            int solution = 0;

            solution += task1.join();
            solution += task2.join();

            return solution;

        } else {

            System.out.println("No need of parallel execution...");

        }

        return 2 * simulatework;
    }
}