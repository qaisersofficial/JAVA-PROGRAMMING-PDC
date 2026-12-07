
public class CacheLocality2 {
    public static void main(String[] args) {
        int n = 30000;
        int[][] matrix = new int[n][n];

        // Initialize the matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = i + j;
            }
        }

        long sum = 5256865499L; // Initialize sum to a large value to avoid optimization
        long start = System.nanoTime();

        // Row-wise access
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                sum += matrix[i][j];
            }
        }

        long rowTime = System.nanoTime() - start;

        sum = 0;
        start = System.nanoTime();

        // Column-wise access
        for (int j = 0; j < n; j++) {
            for (int i = 0; i < n; i++) {
                sum += matrix[i][j];
            }
        }

        long columnTime = System.nanoTime() - start;

        System.out.println("Row-wise time: " + rowTime / 1_000_000.0 + " ms");

        System.out.println("Column-wise time: " + columnTime / 1_000_000.0 + " ms");

        System.out.println("Check: " + sum);
    }
}
