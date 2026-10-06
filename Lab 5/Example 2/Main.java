import java.util.concurrent.ForkJoinPool;

public class Main {

    public static void main(String args[]) {

        ForkJoinPool pool = new ForkJoinPool();

        SimpleRecursionTask simplerecursivetask =
                new SimpleRecursionTask(20);

        pool.invoke(simplerecursivetask);
        
    }
}