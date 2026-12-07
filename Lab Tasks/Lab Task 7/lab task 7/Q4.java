import java.util.Random;

public class Q4{
    private static final int ROWS = 8000;
    private static final int COLS = 8000;
    private static final int TRIALS = 5;

    public static void main(String[] args) {
        System.out.println("Initializing " + ROWS + " x " + COLS + " matrix...");
        int[][] matrix = new int[ROWS][COLS];
        Random rand = new Random(42);

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                matrix[i][j] = rand.nextInt(100);
            }
        }

        System.out.println("Starting Benchmark across " + TRIALS + " iterations...\n");

        double totalRowTime = 0;
        double totalColTime = 0;

        // Warmup & Iterations
        for (int t = 1; t <= TRIALS; t++) {
            // 1. Row-wise Traversal
            long startRow = System.nanoTime();
            long rowSum = 0;
            for (int i = 0; i < ROWS; i++) {
                for (int j = 0; j < COLS; j++) {
                    rowSum += matrix[i][j];
                }
            }
            long endRow = System.nanoTime();
            double rowTimeSec = (endRow - startRow) / 1_000_000_000.0;
            totalRowTime += rowTimeSec;

            // 2. Column-wise Traversal
            long startCol = System.nanoTime();
            long colSum = 0;
            for (int j = 0; j < COLS; j++) {
                for (int i = 0; i < ROWS; i++) {
                    colSum += matrix[i][j];
                }
            }
            long endCol = System.nanoTime();
            double colTimeSec = (endCol - startCol) / 1_000_000_000.0;
            totalColTime += colTimeSec;

            System.out.printf("Trial %d: Row-Wise = %.5f s | Column-Wise = %.5f s | Checksum Match: %b%n",
                    t, rowTimeSec, colTimeSec, (rowSum == colSum));
        }

        double avgRowTime = totalRowTime / TRIALS;
        double avgColTime = totalColTime / TRIALS;
        double speedup = avgColTime / avgRowTime;

        System.out.println("\n================ AVERAGE RESULTS ================");
        System.out.printf("Average Row-Wise Time   : %.5f seconds%n", avgRowTime);
        System.out.printf("Average Column-Wise Time: %.5f seconds%n", avgColTime);
        System.out.printf("Row-Wise is %.2fx FASTER than Column-Wise traversal%n", speedup);
    }
}