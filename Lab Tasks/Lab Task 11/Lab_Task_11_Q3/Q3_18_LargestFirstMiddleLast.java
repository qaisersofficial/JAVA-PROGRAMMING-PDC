public class Q3_18_LargestFirstMiddleLast {
    public static void main(String[] args) {
        int[] a = {20, 30, 40, 50, 67};
        int middle = a[a.length / 2];
        int largest = Math.max(a[0], Math.max(a[a.length - 1], middle));
        System.out.println("Largest element between first, last, and middle values: " + largest);
    }
}
