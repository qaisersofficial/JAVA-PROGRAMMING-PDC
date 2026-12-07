class Animal {

    String name;

    void eat() {
        System.out.println(name + " is eating.");
    }
}

class Dog extends Animal {

    void display() {
        System.out.println("My dog's name is " + name);
    }
}

public class Task2 {
    public static void main(String[] args) 
    {

        Dog d = new Dog();

        d.name = "Buddy";

        d.eat();
        d.display();
    }
}