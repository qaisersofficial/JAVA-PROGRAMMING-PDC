public class Main extends Thread {
    public void run() {
        System.out.println("Thread is running...");
    }

    public static void main(String[] args) {
        Main thread = new Main();
        thread.start();
        System.out.println("This code is running outside of the thread..."); 
           
    }
}