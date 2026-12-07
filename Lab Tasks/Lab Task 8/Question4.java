public class Question4 {
    public static void main(String[] args) {
        int N = 2048;
        int B = 64;

        int[][] A = new int[N][N];
        int[][] BMat = new int[N][N];
        int[][] C1 = new int[N][N];
        int[][] C2 = new int[N][N];

        // Initialize both matrices with identical input values
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                A[i][j] = 1;
                BMat[i][j] = 1;
            }
        }

        // 1. Best Loop Order from Lab Task 7 (i -> k -> j)
        long t1 = System.nanoTime();
        for (int i = 0; i < N; i++) {
            for (int k = 0; k < N; k++) {
                for (int j = 0; j < N; j++) {
                    C1[i][j] += A[i][k] * BMat[k][j];
                }
            }
        }
        double unblockedTime = (System.nanoTime() - t1) / 1e9;

        // 2. Blocked Matrix Multiplication from Question 1 (Block Size = 64)
        long t2 = System.nanoTime();
        for (int ii = 0; ii < N; ii += B) {
            for (int kk = 0; kk < N; kk += B) {
                for (int jj = 0; jj < N; jj += B) {
                    for (int i = ii; i < ii + B; i++) {
                        for (int k = kk; k < kk + B; k++) {
                            for (int j = jj; j < jj + B; j++) {
                                C2[i][j] += A[i][k] * BMat[k][j];
                            }
                        }
                    }
                }
            }
        }
        double blockedTime = (System.nanoTime() - t2) / 1e9;

        System.out.println("Unblocked (i -> k -> j) Time: " + unblockedTime + " s");
        System.out.println("Blocked (Block Size 64) Time: " + blockedTime + " s");
    }
}