import java.util.concurrent.ForkJoinPool;

public class Main {

    public static void main(String args[]) {

        ForkJoinPool pool = new ForkJoinPool();

        SimpleRecursionTask simplerecursivetask = new SimpleRecursionTask(100);

        // pool.invoke(simplerecursivetask);
        // We can wrap the pool.invoke  into  a variable to get the result of the computation

        int result = pool.invoke(simplerecursivetask);
        System.out.println("Result = " + result);
        

    }
}