import java.util.Arrays;

public class Q4_07_MergeSortedArrays {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4};
        int[] b = {2, 5, 7, 8};
        int[] result = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) result[k++] = a[i++];
            else result[k++] = b[j++];
        }
        while (i < a.length) result[k++] = a[i++];
        while (j < b.length) result[k++] = b[j++];
        System.out.println("Merged sorted array: " + Arrays.toString(result));
    }
}
