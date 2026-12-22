public class TriangleMinimumPathSum {

    public static int minimumTotal(int[][] triangle) {

        int n = triangle.length;

        int[] dp = new int[n];

        // Initialize with the last row
        for (int j = 0; j < n; j++) {
            dp[j] = triangle[n - 1][j];
        }

        // Move from bottom to top
        for (int i = n - 2; i >= 0; i--) {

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

        System.out.println("Minimum path sum: "
                + minimumTotal(triangle));
    }
}