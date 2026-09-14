// public class Basic {
//     public static void main(String[] args) {
//         String name = "Qaiser Ali";
//         System.out.println("The name of the user: " +name );
//     }
// }
public class Dog{
    String Bread;
    int Age;
    String Color;
    
    void barking(){
    }
    void hungry(){
    }
    void sleeping(){
    }

    public static void main(String[] args) {
        Dog dog1 = new Dog();
        dog1.Bread = "German Shepherd";
        dog1.Age = 5;
        dog1.Color = "Black";

        System.out.println("Dog Breed: " + dog1.Bread);
        System.out.println("Dog Age: " + dog1.Age);
        System.out.println("Dog Color: " + dog1.Color);
}
}