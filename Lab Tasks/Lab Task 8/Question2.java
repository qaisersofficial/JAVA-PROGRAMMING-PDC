import java.util.Random;

public class Question2 {
    private static final int N = 2048;

    public static void main(String[] args) {
        int[][] A = new int[N][N];
        int[][] B = new int[N][N];
        Random rand = new Random(42);

        System.out.println("Initializing " + N + "x" + N + " matrices...");
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                A[i][j] = rand.nextInt(10);
                B[i][j] = rand.nextInt(10);
            }
        }

        int[] blockSizes = {16, 32, 64, 128, 256};
        long dummySum = 0;

        System.out.println("\n--- Block Size Benchmark Results (2048x2048) ---");
        System.out.printf("%-15s | %-20s\n", "Block Size", "Execution Time (s)");
        System.out.println("---------------------------------------");

        for (int blockSize : blockSizes) {
            int[][] C = new int[N][N];
            long startTime = System.nanoTime();

            for (int ii = 0; ii < N; ii += blockSize) {
                for (int kk = 0; kk < N; kk += blockSize) {
                    for (int jj = 0; jj < N; jj += blockSize) {
                        for (int i = ii; i < Math.min(ii + blockSize, N); i++) {
                            for (int k = kk; k < Math.min(kk + blockSize, N); k++) {
                                int r = A[i][k];
                                for (int j = jj; j < Math.min(jj + blockSize, N); j++) {
                                    C[i][j] += r * B[k][j];
                                }
                            }
                        }
                    }
                }
            }

            long endTime = System.nanoTime();
            double duration = (endTime - startTime) / 1_000_000_000.0;
            dummySum += C[0][0];

            System.out.printf("%-15d | %-20.4f\n", blockSize, duration);
        }

        if (dummySum == -1) System.out.println(dummySum);
    }
}