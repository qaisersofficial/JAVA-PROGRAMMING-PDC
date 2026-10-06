import java.util.concurrent.RecursiveAction;

public class SimpleRecursionAction extends RecursiveAction {

    private int simulatework;

    public SimpleRecursionAction(int simulatework) {
        this.simulatework = simulatework;
    }

    @Override
    protected void compute() {

        if (simulatework > 100) {

            System.out.println("Parallel execution and split task " + simulatework);

            SimpleRecursionAction simplerecursaction1 = new SimpleRecursionAction(simulatework / 2);

            SimpleRecursionAction simplerecursaction2 = new SimpleRecursionAction(simulatework / 2);

            simplerecursaction1.fork();
            simplerecursaction2.fork();

        } else {

            System.out.println("No need of parallel execution.. sequential execution is ok...");
        }
    }
}