import java.util.Arrays;
import java.util.Random;

public class Q2 {
    private static final int SIZE = 2048;

    public static void main(String[] args) {
        System.out.println("Initializing input matrices (" + SIZE + " x " + SIZE + ")...");
        
        int[][] A = new int[SIZE][SIZE];
        int[][] B = new int[SIZE][SIZE];
        int[][] C = new int[SIZE][SIZE];

        Random rand = new Random(42); // Fixed seed for identical test conditions
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                A[i][j] = rand.nextInt(10);
                B[i][j] = rand.nextInt(10);
            }
        }

        System.out.println("Starting loop permutation benchmarks...\n");

        // Array of loop order names and benchmark execution
        runIJK(A, B, C);
        runIKJ(A, B, C);
        runJIK(A, B, C);
        runJKI(A, B, C);
        runKIJ(A, B, C);
        runKJI(A, B, C);
    }

    // Helper method to reset matrix C to zero before each test
    private static void resetC(int[][] C) {
        for (int i = 0; i < SIZE; i++) {
            Arrays.fill(C[i], 0);
        }
    }

    // 1. i -> j -> k Order
    public static void runIJK(int[][] A, int[][] B, int[][] C) {
        resetC(C);
        long startTime = System.nanoTime();
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                for (int k = 0; k < SIZE; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        long endTime = System.nanoTime();
        printResult("i -> j -> k", (endTime - startTime) / 1_000_000_000.0, C[0][0]);
    }

    // 2. i -> k -> j Order
    public static void runIKJ(int[][] A, int[][] B, int[][] C) {
        resetC(C);
        long startTime = System.nanoTime();
        for (int i = 0; i < SIZE; i++) {
            for (int k = 0; k < SIZE; k++) {
                int r = A[i][k];
                for (int j = 0; j < SIZE; j++) {
                    C[i][j] += r * B[k][j];
                }
            }
        }
        long endTime = System.nanoTime();
        printResult("i -> k -> j", (endTime - startTime) / 1_000_000_000.0, C[0][0]);
    }

    // 3. j -> i -> k Order
    public static void runJIK(int[][] A, int[][] B, int[][] C) {
        resetC(C);
        long startTime = System.nanoTime();
        for (int j = 0; j < SIZE; j++) {
            for (int i = 0; i < SIZE; i++) {
                for (int k = 0; k < SIZE; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        long endTime = System.nanoTime();
        printResult("j -> i -> k", (endTime - startTime) / 1_000_000_000.0, C[0][0]);
    }

    // 4. j -> k -> i Order
    public static void runJKI(int[][] A, int[][] B, int[][] C) {
        resetC(C);
        long startTime = System.nanoTime();
        for (int j = 0; j < SIZE; j++) {
            for (int k = 0; k < SIZE; k++) {
                int r = B[k][j];
                for (int i = 0; i < SIZE; i++) {
                    C[i][j] += A[i][k] * r;
                }
            }
        }
        long endTime = System.nanoTime();
        printResult("j -> k -> i", (endTime - startTime) / 1_000_000_000.0, C[0][0]);
    }

    // 5. k -> i -> j Order
    public static void runKIJ(int[][] A, int[][] B, int[][] C) {
        resetC(C);
        long startTime = System.nanoTime();
        for (int k = 0; k < SIZE; k++) {
            for (int i = 0; i < SIZE; i++) {
                int r = A[i][k];
                for (int j = 0; j < SIZE; j++) {
                    C[i][j] += r * B[k][j];
                }
            }
        }
        long endTime = System.nanoTime();
        printResult("k -> i -> j", (endTime - startTime) / 1_000_000_000.0, C[0][0]);
    }

    // 6. k -> j -> i Order
    public static void runKJI(int[][] A, int[][] B, int[][] C) {
        resetC(C);
        long startTime = System.nanoTime();
        for (int k = 0; k < SIZE; k++) {
            for (int j = 0; j < SIZE; j++) {
                int r = B[k][j];
                for (int i = 0; i < SIZE; i++) {
                    C[i][j] += A[i][k] * r;
                }
            }
        }
        long endTime = System.nanoTime();
        printResult("k -> j -> i", (endTime - startTime) / 1_000_000_000.0, C[0][0]);
    }

    private static void printResult(String order, double timeInSec, int checksum) {
        System.out.printf("| %-15s | %12.4f s | Checksum: %-8d |%n", order, timeInSec, checksum);
    }
}