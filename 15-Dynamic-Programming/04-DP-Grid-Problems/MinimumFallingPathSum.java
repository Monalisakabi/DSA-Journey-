public class MinimumFallingPathSum {
    public static int solve(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[] prev = grid[0].clone();

        for (int i = 1; i < rows; i++) {
            int[] curr = new int[cols];
            for (int j = 0; j < cols; j++) {
                int best = prev[j];
                if (j > 0) best = Math.min(best, prev[j - 1]);
                if (j + 1 < cols) best = Math.min(best, prev[j + 1]);
                curr[j] = grid[i][j] + best;
            }
            prev = curr;
        }

        int answer = prev[0];
        for (int value : prev) answer = Math.min(answer, value);
        return answer;
    }

    public static void main(String[] args) {
        int[][] grid = {
            {2, 1, 3},
            {6, 5, 4},
            {7, 8, 9}
        };
        System.out.println(solve(grid));
    }
}