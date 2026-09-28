class Fruit extends Thread
{
    String fruit;
    int seconds;

    Fruit(String fruit, int seconds)
    {
        this.fruit = fruit;
        this.seconds = seconds;
    }

    public void run()
    {
        for (int i = 1; i <= 10; i++)
        {
            try
            {
                Thread.sleep(seconds * 1000);
            }
            catch (Exception e)
            {
                System.out.println(e);
            }

            System.out.println("Time: " + seconds +
                               " seconds, Fruit: " + fruit +
                               ", Loop: " + i);
        }
    }
}

public class ThreadQuestion3
{
    public static void main(String[] args)
    {
        Fruit t1 = new Fruit("Apple", 1);
        Fruit t2 = new Fruit("Banana", 2);
        Fruit t3 = new Fruit("Mango", 3);

        t1.start();
        t2.start();
        t3.start();
    }
}