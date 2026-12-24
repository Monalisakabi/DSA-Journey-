public class MatrixChainMultiplication {
    public static long minCost(int[] dims) {
        int n = dims.length - 1;
        if (n <= 1) {
            return 0;
        }

        long[][] dp = new long[n][n];

        for (int length = 2; length <= n; length++) {
            for (int i = 0; i + length <= n; i++) {
                int j = i + length - 1;
                dp[i][j] = Long.MAX_VALUE;

                for (int k = i; k < j; k++) {
                    long cost = dp[i][k] + dp[k + 1][j]
                            + (long) dims[i] * dims[k + 1] * dims[j + 1];
                    dp[i][j] = Math.min(dp[i][j], cost);
                }
            }
        }

        return dp[0][n - 1];
    }

    public static void main(String[] args) {
        int[] dims = {10, 30, 5, 60};
        System.out.println("Minimum Cost: " + minCost(dims));
    }
}