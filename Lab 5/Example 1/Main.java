import java.util.concurrent.ForkJoinPool;
public class Main {

    public static void main(String args[]) {

        ForkJoinPool pool = new ForkJoinPool();

        SimpleRecursionAction simplerecursiveaction = new SimpleRecursionAction(20);

        pool.invoke(simplerecursiveaction);
    }
}