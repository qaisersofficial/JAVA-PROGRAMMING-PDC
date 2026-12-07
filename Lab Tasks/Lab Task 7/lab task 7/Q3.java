public class Q3 {
    public static void main(String[] args) {
        int rows = 4;
        int cols = 4;
        int[][] matrix = new int[rows][cols];

        // Populate matrix with values from 1 to 16
        int value = 1;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = value++;
            }
        }

        // Display the matrix row by row
        System.out.println("=== 4x4 Matrix Output ===");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }

        // Demonstrate Java's Array-of-Arrays model via object reference identities
        System.out.println("\n=== Java Array-of-Arrays Reference Inspection ===");
        System.out.println("Top-level array reference (matrix): " + matrix);
        for (int i = 0; i < rows; i++) {
            System.out.println("Row [" + i + "] reference (matrix[" + i + "]): " + System.identityHashCode(matrix[i]) 
                               + " -> Hash: " + Integer.toHexString(System.identityHashCode(matrix[i])));
        }
    }
}