public class Q5 {
    private static final int SIZE = 10_000_000;
    private static final int REPETITIONS = 100;

    public static void main(String[] args) {
        int[] data = new int[SIZE];
        for (int i = 0; i < SIZE; i++) {
            data[i] = i % 100;
        }

        System.out.println("=== Locality Demonstrations (Array Size: " + SIZE + ") ===\n");

        // 1. Temporal Locality Demonstration
        // Repeatedly accessing the exact same memory location (data[0]) 100 million times
        long startTemporal = System.nanoTime();
        long temporalSum = 0;
        for (int i = 0; i < SIZE * REPETITIONS; i++) {
            temporalSum += data[0]; // High Temporal Locality
        }
        long endTemporal = System.nanoTime();
        double temporalTimeSec = (endTemporal - startTemporal) / 1_000_000_000.0;

        // 2. Spatial Locality Demonstration
        // Accessing consecutive memory locations (data[0], data[1], data[2]...)
        long startSpatial = System.nanoTime();
        long spatialSum = 0;
        for (int r = 0; r < REPETITIONS; r++) {
            for (int i = 0; i < SIZE; i++) {
                spatialSum += data[i]; // High Spatial Locality (Stride-1)
            }
        }
        long endSpatial = System.nanoTime();
        double spatialTimeSec = (endSpatial - startSpatial) / 1_000_000_000.0;

        // 3. Poor Locality Demonstration (Strided access for contrast)
        // Accessing memory locations with large gaps (Stride-1024)
        long startNonLocal = System.nanoTime();
        long nonLocalSum = 0;
        for (int r = 0; r < REPETITIONS; r++) {
            for (int i = 0; i < SIZE; i += 1024) {
                nonLocalSum += data[i];
            }
        }
        long endNonLocal = System.nanoTime();
        double nonLocalTimeSec = (endNonLocal - startNonLocal) / 1_000_000_000.0;

        // Display Benchmark Results
        System.out.printf("1. Temporal Locality Execution Time : %.5f seconds (Sum: %d)%n", temporalTimeSec, temporalSum);
        System.out.printf("2. Spatial Locality Execution Time  : %.5f seconds (Sum: %d)%n", spatialTimeSec, spatialSum);
        System.out.printf("3. Large Stride (Poor Locality) Time: %.5f seconds (Sum: %d)%n", nonLocalTimeSec, nonLocalSum);
    }
}