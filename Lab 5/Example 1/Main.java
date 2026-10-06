import java.util.concurrent.ForkJoinPool;
public class Main {

    public static void main(String args[]) {

        ForkJoinPool pool = new ForkJoinPool();

        SimpleRecursionAction simplerecursiveaction = new SimpleRecursionAction(300);

        pool.invoke(simplerecursiveaction);
    }
}