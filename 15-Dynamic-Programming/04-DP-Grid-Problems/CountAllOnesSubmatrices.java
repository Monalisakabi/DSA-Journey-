public class CountAllOnesSubmatrices {
    public static int solve(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int total = 0;

        for (int top = 0; top < rows; top++) {
            boolean[] valid = new boolean[cols];
            java.util.Arrays.fill(valid, true);

            for (int bottom = top; bottom < rows; bottom++) {
                int run = 0;
                for (int col = 0; col < cols; col++) {
                    valid[col] = valid[col] && grid[bottom][col] == 1;
                    run = valid[col] ? run + 1 : 0;
                    total += run;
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