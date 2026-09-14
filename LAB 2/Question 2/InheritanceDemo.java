// Superclass: Animal
class Animal {
    String name; // Instance variable to store animal's name

    // Method to display eating behavior
    void eat() {
        System.out.println(name + " is eating.");
    }
}
// Subclass: Dog (inherits from Animal using 'extends')
class Dog extends Animal {
    
    // Method specific to Dog that uses the inherited 'name' variable
    void display() {
        System.out.println("Dog's Name: " + name);
    }
}
// Main Driver Class
public class InheritanceDemo {
    public static void main(String[] args) {
        // Create an object of the subclass (Dog)
        Dog myDog = new Dog();

        // Assign a value to the inherited 'name' variable
        myDog.name = "Max";

        // Call the method inherited from the Animal superclass
        myDog.eat();

        // Call the method defined inside the Dog subclass
        myDog.display();
    }
}