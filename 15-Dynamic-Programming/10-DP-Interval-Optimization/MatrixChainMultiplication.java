public class MatrixChainMultiplication {

    public static int matrixMultiplication(int[] arr) {

        int n = arr.length;

        int[][] dp = new int[n][n];

        for (int len = 2; len < n; len++) {

            for (int i = 1; i + len - 1 < n; i++) {

                int j = i + len - 1;
                dp[i][j] = Integer.MAX_VALUE;

                for (int k = i; k < j; k++) {

                    int cost = arr[i - 1] * arr[k] * arr[j]
                            + dp[i][k]
                            + dp[k + 1][j];

                    dp[i][j] = Math.min(dp[i][j], cost);
                }
            }
        }

        return dp[1][n - 1];
    }

    public static void main(String[] args) {

        int[] arr = {40, 20, 30, 10, 30};

        System.out.println(
                "Minimum Multiplication Cost: "
                + matrixMultiplication(arr)
        );
    }
}