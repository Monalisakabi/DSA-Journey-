public class MinimumFallingPathSum {

    public static int minFallingPathSum(int[][] matrix) {

        int n = matrix.length;

        int[][] dp = new int[n][n];

        // Copy the first row
        for (int j = 0; j < n; j++) {
            dp[0][j] = matrix[0][j];
        }

        // Calculate minimum falling path sum
        for (int i = 1; i < n; i++) {

            for (int j = 0; j < n; j++) {

                int up = dp[i - 1][j];

                int leftDiagonal = Integer.MAX_VALUE;
                int rightDiagonal = Integer.MAX_VALUE;

                if (j > 0) {
                    leftDiagonal = dp[i - 1][j - 1];
                }

                if (j < n - 1) {
                    rightDiagonal = dp[i - 1][j + 1];
                }

                dp[i][j] = matrix[i][j]
                        + Math.min(up,
                        Math.min(leftDiagonal, rightDiagonal));
            }
        }

        // Find minimum value in the last row
        int minimum = Integer.MAX_VALUE;

        for (int j = 0; j < n; j++) {
            minimum = Math.min(minimum, dp[n - 1][j]);
        }

        return minimum;
    }

    public static void main(String[] args) {

        int[][] matrix = {
                {2, 1, 3},
                {6, 5, 4},
                {7, 8, 9}
        };

        System.out.println("Minimum falling path sum: "
                + minFallingPathSum(matrix));
    }
}