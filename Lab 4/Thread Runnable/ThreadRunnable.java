public class ThreadRunnable implements Runnable {
    public void run() {
        System.out.println("Now Thread is running.");
    }

    public static void main(String[] args) {
        Runnable thread = new ThreadRunnable();
        Thread th1 = new Thread(thread, "My new Thread");
       
        th1.start();

        String str = th1.getName();
        System.out.println("Thread name is: " + str); 
    }
}