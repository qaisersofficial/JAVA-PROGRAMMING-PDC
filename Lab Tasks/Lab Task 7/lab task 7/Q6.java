import java.util.Random;

public class Q6 {
    public static void main(String[] args) {
        // Matrix sizes to evaluate
        int[] sizes = {128, 256, 512, 1024};
        
        System.out.println("=====================================================================");
        System.out.println("  Matrix Multiplication Scaling Benchmark (i -> j -> k Loop Order)");
        System.out.println("=====================================================================\n");
        System.out.printf("| %-12s | %-16s | %-15s | %-16s |%n", 
                "Matrix Size", "Operations (N^3)", "Execution Time", "Memory Footprint");
        System.out.println("---------------------------------------------------------------------");

        for (int N : sizes) {
            // Benchmark execution for size N
            benchmarkMatrixMultiplication(N);
        }
        
        System.out.println("---------------------------------------------------------------------");
    }

    private static void benchmarkMatrixMultiplication(int N) {
        int[][] A = new int[N][N];
        int[][] B = new int[N][N];
        int[][] C = new int[N][N];

        Random rand = new Random(42); // Fixed seed for fair comparison

        // Populate input matrices
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                A[i][j] = rand.nextInt(10);
                B[i][j] = rand.nextInt(10);
            }
        }

        // Measure execution time using System.nanoTime()
        long startTime = System.nanoTime();

        // Standard i -> j -> k loop order
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                for (int k = 0; k < N; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        long endTime = System.nanoTime();
        double timeInSeconds = (endTime - startTime) / 1_000_000_000.0;

        long ops = (long) N * N * N;
        // Total RAM memory for 3 integer matrices (4 bytes per element)
        double memoryMB = (3.0 * N * N * 4) / (1024 * 1024);

        System.out.printf("| %-12s | %-16d | %12.4f s | %13.2f MB |%n", 
                N + " x " + N, ops, timeInSeconds, memoryMB);
    }
}