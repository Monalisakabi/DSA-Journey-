public class CountSquareSubmatrices {
    public static int solve(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] dp = new int[rows + 1][cols + 1];
        int total = 0;

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= cols; j++) {
                if (grid[i - 1][j - 1] == 1) {
                    dp[i][j] = 1 + Math.min(
                        dp[i - 1][j - 1],
                        Math.min(dp[i - 1][j], dp[i][j - 1])
                    );
                    total += dp[i][j];
                }
            }
        }

        return total;
    }

    public static void main(String[] args) {
        int[][] grid = {
            {1, 1},
            {1, 1}
        };
        System.out.println(solve(grid));
    }
}