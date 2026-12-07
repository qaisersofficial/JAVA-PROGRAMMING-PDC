import java.util.Random;

public class Question3 {
    public static void main(String[] args) {
        int[] sizes = {128, 256, 512, 1024, 1536, 2048};
        Random rand = new Random(42);
        long dummySum = 0;

        System.out.println("--- Matrix Scaling Benchmark (Best Loop Order: i -> k -> j) ---");
        System.out.printf("%-15s | %-20s | %-20s\n", "Matrix Size", "Memory Usage (MB)", "Execution Time (s)");
        System.out.println("-----------------------------------------------------------------");

        for (int n : sizes) {
            int[][] A = new int[n][n];
            int[][] B = new int[n][n];
            int[][] C = new int[n][n];

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    A[i][j] = rand.nextInt(10);
                    B[i][j] = rand.nextInt(10);
                }
            }

            long startTime = System.nanoTime();

            // Best loop order from Lab Task 7: i -> k -> j
            for (int i = 0; i < n; i++) {
                for (int k = 0; k < n; k++) {
                    int r = A[i][k];
                    for (int j = 0; j < n; j++) {
                        C[i][j] += r * B[k][j];
                    }
                }
            }

            long endTime = System.nanoTime();
            double duration = (endTime - startTime) / 1_000_000_000.0;
            // 3 matrices of size n x n, 4 bytes per int
            double memoryMB = (3.0 * n * n * 4) / (1024 * 1024);
            dummySum += C[0][0];

            System.out.printf("%-15s | %-20.2f | %-20.4f\n", n + "x" + n, memoryMB, duration);
        }

        if (dummySum == -1) System.out.println(dummySum);
    }
}