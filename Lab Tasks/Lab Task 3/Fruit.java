import java.time.LocalTime;

public class Fruit extends Thread {
    String fruitName;
    int sleepTime;

    Fruit(String fruitName, int sleepTime) {
        this.fruitName = fruitName;
        this.sleepTime = sleepTime;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 4; i++) {
            try {
                Thread.sleep(sleepTime * 1000L);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println(LocalTime.now() + " " + fruitName + " " + i);
        }
    }

    public static void main(String[] args) {
        Fruit f1 = new Fruit("Apple", 1);
        Fruit f2 = new Fruit("Mango", 2);
        Fruit f3 = new Fruit("Orange", 3);
        f1.start();
        f2.start();
        f3.start();
    }
}
