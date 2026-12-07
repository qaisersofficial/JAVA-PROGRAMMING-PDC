import java.util.Random;

public class Question1 {
    private static final int N = 2048;
    private static final int BLOCK_SIZE = 64;

    public static void main(String[] args) {
        int[][] A = new int[N][N];
        int[][] B = new int[N][N];
        int[][] C = new int[N][N];
        Random rand = new Random(42);

        System.out.println("Initializing " + N + "x" + N + " matrices...");
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                A[i][j] = rand.nextInt(10);
                B[i][j] = rand.nextInt(10);
            }
        }

        System.out.println("Running Blocked Matrix Multiplication (Block Size = " + BLOCK_SIZE + ")...");
        long startTime = System.nanoTime();

        // Outer loops iterate over blocks (tiles)
        for (int ii = 0; ii < N; ii += BLOCK_SIZE) {
            for (int kk = 0; kk < N; kk += BLOCK_SIZE) {
                for (int jj = 0; jj < N; jj += BLOCK_SIZE) {
                    // Inner loops multiply sub-matrices using optimal i -> k -> j order
                    for (int i = ii; i < Math.min(ii + BLOCK_SIZE, N); i++) {
                        for (int k = kk; k < Math.min(kk + BLOCK_SIZE, N); k++) {
                            int r = A[i][k];
                            for (int j = jj; j < Math.min(jj + BLOCK_SIZE, N); j++) {
                                C[i][j] += r * B[k][j];
                            }
                        }
                    }
                }
            }
        }

        long endTime = System.nanoTime();
        double elapsedSeconds = (endTime - startTime) / 1_000_000_000.0;

        System.out.printf("Execution Time (2048x2048, Block Size 64): %.4f seconds\n", elapsedSeconds);
        
        // Consume result to prevent dead-code elimination
        if (C[0][0] == -1) System.out.println(C[0][0]);
    }
}