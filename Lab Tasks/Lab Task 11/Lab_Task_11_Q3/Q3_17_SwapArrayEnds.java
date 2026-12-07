import java.util.Arrays;

public class Q3_17_SwapArrayEnds {
    public static void main(String[] args) {
        int[] original = {20, 30, 40};
        int[] result = original.clone();
        if (result.length > 1) {
            int temp = result[0];
            result[0] = result[result.length - 1];
            result[result.length - 1] = temp;
        }
        System.out.println("Original Array: " + Arrays.toString(original));
        System.out.println("New array after swapping: " + Arrays.toString(result));
    }
}
