import java.util.Random;

public class Q1 {
    public static void main(String[] args) {
        final int SIZE = 2048;
        
        System.out.println("Initializing 2D matrices of size " + SIZE + " x " + SIZE + "...");
        
        int[][] A = new int[SIZE][SIZE];
        int[][] B = new int[SIZE][SIZE];
        int[][] C = new int[SIZE][SIZE]; // Initialized to 0 by default in Java
        
        Random rand = new Random(42); // Fixed seed for reproducible benchmarks
        
        // Populate A and B with random integers (range 0 to 9)
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                A[i][j] = rand.nextInt(10);
                B[i][j] = rand.nextInt(10);
            }
        }
        
        System.out.println("Starting matrix multiplication (i -> j -> k)...");
        
        // Measure start time using System.nanoTime()
        long startTime = System.nanoTime();
        
        // Standard Matrix Multiplication (i -> j -> k)
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                for (int k = 0; k < SIZE; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        
        // Measure end time
        long endTime = System.nanoTime();
        
        // Convert elapsed time from nanoseconds to seconds
        double durationInSeconds = (endTime - startTime) / 1_000_000_000.0;
        
        System.out.printf("Multiplication completed successfully.%n");
        System.out.printf("Total Execution Time (i -> j -> k): %.4f seconds%n", durationInSeconds);
        System.out.println("Sample element check C[0][0] = " + C[0][0]);
    }
}