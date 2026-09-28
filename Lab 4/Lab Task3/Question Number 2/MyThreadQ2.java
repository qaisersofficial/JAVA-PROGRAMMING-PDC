class MyThread extends Thread
{
    public MyThread(String name)
    {
        super(name);
    }

    public void run()
    {
        System.out.println("Thread name: " + getName());
    }
}

public class MyThreadQ2
{
    public static void main(String[] args)
    {
        System.out.println("Main thread: " + Thread.currentThread().getName());

        for (int i = 0; i < 10; i++)
        {
            MyThread t = new MyThread("" + i);
            t.start();
        }
    }
}