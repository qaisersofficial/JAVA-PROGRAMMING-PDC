import java.util.Random;
class Square extends Thread 
{
    int number;

    Square(int number) 
    {
        this.number = number;
    }

    public void run()
 {
       System.out.println("Square of " + number + " = " + (number * number));
    }
}

class Cube extends Thread 
{
    int number;

    Cube(int number) 
    {
        this.number = number;
    }

    public void run() 
    {
        System.out.println("Cube of " + number + " = " + (number * number * number));
    }
}

class RandomNumber extends Thread
{
    public void run() 
    {
        Random r = new Random();

        for (int i = 1; i <= 4; i++) 
            {
            int number = r.nextInt(100);

            System.out.println("Random Number: " + number);

            if (number % 2 == 0) 
                {
                new Square(number).start();
            } else {
                new Cube(number).start();
            }

            try 
            {
                Thread.sleep(1000);
            } catch (InterruptedException e) 
            {
                
            }
        }
    }

    public static void main(String[] args) 
    {
        RandomNumber t = new RandomNumber();
        t.start();
    }
}