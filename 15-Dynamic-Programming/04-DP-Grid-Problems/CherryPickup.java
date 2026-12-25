import java.util.Arrays;

public class CherryPickup {
    public static int solve(int[][] grid) {
        int n = grid.length;
        if (n == 0 || grid[0][0] == -1) return 0;

        int[][] dp = new int[n][n];
        for (int[] row : dp) Arrays.fill(row, -1);
        dp[0][0] = grid[0][0];

        for (int step = 1; step <= 2 * n - 2; step++) {
            int[][] next = new int[n][n];
            for (int[] row : next) Arrays.fill(row, -1);

            for (int r1 = 0; r1 < n; r1++) {
                for (int r2 = 0; r2 < n; r2++) {
                    int c1 = step - r1;
                    int c2 = step - r2;

                    if (c1 < 0 || c1 >= n || c2 < 0 || c2 >= n
                            || grid[r1][c1] == -1 || grid[r2][c2] == -1) {
                        continue;
                    }

                    int best = dp[r1][r2];
                    if (r1 > 0) best = Math.max(best, dp[r1 - 1][r2]);
                    if (r2 > 0) best = Math.max(best, dp[r1][r2 - 1]);
                    if (r1 > 0 && r2 > 0) {
                        best = Math.max(best, dp[r1 - 1][r2 - 1]);
                    }

                    if (best < 0) continue;
                    next[r1][r2] = best + grid[r1][c1];
                    if (r1 != r2) next[r1][r2] += grid[r2][c2];
                }
            }
            dp = next;
        }

        return Math.max(0, dp[n - 1][n - 1]);
    }

    public static void main(String[] args) {
        int[][] grid = {
            {0, 1, -1},
            {1, 0, -1},
            {1, 1, 1}
        };
        System.out.println(solve(grid));
    }
}