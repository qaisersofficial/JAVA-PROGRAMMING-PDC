public class Q4_04_CountEvenOddArray {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 6, 7};
        int even = 0, odd = 0;
        for (int n : a) {
            if (n % 2 == 0) even++;
            else odd++;
        }
        System.out.println("Even elements = " + even);
        System.out.println("Odd elements = " + odd);
    }
}
