
public class CacheLocality1 {
    public static void main(String[] args) {
        int size = 1_000_000_000; 
        int[] arr = new int[size];

        // here i am adding array elements from 0.
        for (int i = 0; i < size; i++) {
            arr[i] = i;
        }

        // Sequential access
        long sum1 = 0;
        long start = System.nanoTime();

        for (int i = 0; i < size; i++) {
            sum1 += arr[i];
        }

        long sequentialTime = System.nanoTime() - start;

        // strided access
        long sum2 = 0;
        start = System.nanoTime();

        for (int i = 0; i < size; i += 999999999) {
            sum2 += arr[i];
        }

        long stridedTime = System.nanoTime() - start;

        System.out.println("Sequential sum: " + sum1);
        System.out.println("Sequential time: " + sequentialTime / 1_000_000.0 + " ms");

        System.out.println("Strided sum: " + sum2);
        System.out.println("Strided time: "+ stridedTime / 1_000_000.0 + " ms");
    }
}
