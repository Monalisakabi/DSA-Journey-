public class TriangleMinimumPathSum {
    public static int solve(int[][] triangle) {
        int last = triangle.length - 1;
        int[] dp = triangle[last].clone();

        for (int i = last - 1; i >= 0; i--) {
            for (int j = 0; j <= i; j++) {
                dp[j] = triangle[i][j]
                    + Math.min(dp[j], dp[j + 1]);
            }
        }

        return dp[0];
    }

    public static void main(String[] args) {
        int[][] triangle = {
            {2},
            {3, 4},
            {6, 5, 7},
            {4, 1, 8, 3}
        };
        System.out.println(solve(triangle));
    }
}