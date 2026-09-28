public class ThreadStringName
{ 
// Main method 
public static void main(String argvs[]) 
{ 
// creating an object of the Thread class using the constructor 
    Thread t = new Thread("thread 1"); 
 
    // the start() method moves the thread to the active state 
        t.start(); 
// getting the thread name by invoking the getName() method 
    String str = t.getName(); 
        System.out.println(str); 
} 
}