import java.util.Arrays;

public class Q4_06_OddsBeforeEvens {
    public static void main(String[] args) {
        int[] a = {2, 5, 8, 1, 4, 7, 6};
        int[] result = new int[a.length];
        int index = 0;
        for (int n : a) if (n % 2 != 0) result[index++] = n;
        for (int n : a) if (n % 2 == 0) result[index++] = n;
        System.out.println("Rearranged array: " + Arrays.toString(result));
    }
}
