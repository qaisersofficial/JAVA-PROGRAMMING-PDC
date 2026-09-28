import java.util.Random;

class NumberThread extends Thread {
    public void run() {
        Random r = new Random();

        for (int i = 1; i <= 10; i++) {
            int number = r.nextInt(10) + 1;

            System.out.println("Thread ID: " + Thread.currentThread().getId()
                    + ", Generated number: " + number);

            if (number % 2 == 0) {
                SquareThread t2 = new SquareThread(number);
                t2.start();
            } else {
                CubeThread t3 = new CubeThread(number);
                t3.start();
            }

            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}

class SquareThread extends Thread {
    int number;

    SquareThread(int number) {
        this.number = number;
    }

    public void run() {
        System.out.println("Thread ID: " + Thread.currentThread().getId()
                + ", Square of " + number + " = " + (number * number));
    }
}

class CubeThread extends Thread {
    int number;

    CubeThread(int number) {
        this.number = number;
    }

    public void run() {
        System.out.println("Thread ID: " + Thread.currentThread().getId()
                + ", Cube of " + number + " = " +
                (number * number * number));
    }
}

public class threadQuestion4 {
    public static void main(String[] args) {
        NumberThread t1 = new NumberThread();

        t1.start();

    }
}