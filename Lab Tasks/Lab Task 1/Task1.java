class P {
    int a = 30;
}

class Q extends P {
    int a = 50;
}

public class Task1 {
    public static void main(String[] args) {

        Q q = new Q();

        P p = q;

        System.out.println("Value using q.a: " + q.a);
        System.out.println("Value using p.a: " + p.a);
    }
}