public class Q4_05_TenOrTwentyPairsNotBoth {
    public static void main(String[] args) {
        int[] a = {1, 10, 10, 3, 20, 4};
        boolean pair10 = false, pair20 = false;
        for (int i = 0; i < a.length - 1; i++) {
            if (a[i] == 10 && a[i + 1] == 10) pair10 = true;
            if (a[i] == 20 && a[i + 1] == 20) pair20 = true;
        }
        System.out.println((pair10 ^ pair20)
                ? "True: exactly one type of pair is present."
                : "False: both or neither pair is present.");
    }
}
