public class CherryPickupII {
    public static int solve(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] dp = new int[cols][cols];

        for (int x = 0; x < cols; x++) {
            for (int y = 0; y < cols; y++) {
                dp[x][y] = grid[rows - 1][x]
                    + (x == y ? 0 : grid[rows - 1][y]);
            }
        }

        for (int i = rows - 2; i >= 0; i--) {
            int[][] curr = new int[cols][cols];
            for (int x = 0; x < cols; x++) {
                for (int y = 0; y < cols; y++) {
                    int best = Integer.MIN_VALUE;
                    for (int dx = -1; dx <= 1; dx++) {
                        for (int dy = -1; dy <= 1; dy++) {
                            int nx = x + dx;
                            int ny = y + dy;
                            if (nx >= 0 && nx < cols && ny >= 0 && ny < cols) {
                                best = Math.max(best, dp[nx][ny]);
                            }
                        }
                    }
                    curr[x][y] = best + grid[i][x]
                        + (x == y ? 0 : grid[i][y]);
                }
            }
            dp = curr;
        }

        return dp[0][cols - 1];
    }

    public static void main(String[] args) {
        int[][] grid = {
            {3, 1, 1},
            {2, 5, 1},
            {1, 1, 5}
        };
        System.out.println(solve(grid));
    }
}