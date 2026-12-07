public class Q3_11_CountDivisibleExample {
    public static void main(String[] args) {
        int x = 5, y = 20, p = 3, count = 0;
        for (int i = x; i <= y; i++) if (i % p == 0) count++;
        System.out.println("Output: " + count);
    }
}
