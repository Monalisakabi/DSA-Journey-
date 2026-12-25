public class UniquePaths {
    public static int countPaths(int rows, int cols) {
        if (rows <= 0 || cols <= 0) return 0;

        int[][] dp = new int[rows][cols];

        for (int i = 0; i < rows; i++) dp[i][0] = 1;
        for (int j = 0; j < cols; j++) dp[0][j] = 1;

        for (int i = 1; i < rows; i++) {
            for (int j = 1; j < cols; j++) {
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }

        return dp[rows - 1][cols - 1];
    }

    public static void main(String[] args) {
        System.out.println(countPaths(3, 3));
    }
}