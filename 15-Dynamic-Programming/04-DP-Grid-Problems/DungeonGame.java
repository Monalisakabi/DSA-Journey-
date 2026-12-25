public class DungeonGame {
    public static int solve(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] dp = new int[rows + 1][cols + 1];

        for (int[] row : dp) {
            java.util.Arrays.fill(row, Integer.MAX_VALUE);
        }
        dp[rows][cols - 1] = 1;
        dp[rows - 1][cols] = 1;

        for (int i = rows - 1; i >= 0; i--) {
            for (int j = cols - 1; j >= 0; j--) {
                int next = Math.min(dp[i + 1][j], dp[i][j + 1]);
                dp[i][j] = Math.max(1, next - grid[i][j]);
            }
        }

        return dp[0][0];
    }

    public static void main(String[] args) {
        int[][] grid = {
            {-2, -3, 3},
            {-5, -10, 1},
            {10, 30, -5}
        };
        System.out.println(solve(grid));
    }
}