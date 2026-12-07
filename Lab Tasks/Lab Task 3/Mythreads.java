class MyThreads extends Thread {
    MyThreads(String name) {
        super(name);
    }

    public void run() {
        System.out.println("Thread Name: " + getName());
    }

    public static void main(String[] args) {
        System.out.println("Main Thread: " + Thread.currentThread().getName());

        for (int i = 1; i <= 10; i++) {
            MyThreads t = new MyThreads("" + i);
            t.start();
        }
    }
}