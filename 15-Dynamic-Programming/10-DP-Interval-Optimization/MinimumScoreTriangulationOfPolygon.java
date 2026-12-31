public class MinimumScoreTriangulationOfPolygon {

    public static int minScoreTriangulation(int[] values) {

        int n = values.length;

        int[][] dp = new int[n][n];

        for (int len = 3; len <= n; len++) {

            for (int i = 0; i + len <= n; i++) {

                int j = i + len - 1;

                dp[i][j] = Integer.MAX_VALUE;

                for (int k = i + 1; k < j; k++) {

                    int score = values[i] * values[k] * values[j]
                            + dp[i][k]
                            + dp[k][j];

                    dp[i][j] = Math.min(dp[i][j], score);
                }
            }
        }

        return dp[0][n - 1];
    }

    public static void main(String[] args) {

        int[] values = {1, 3, 1, 4, 1};

        System.out.println(
                "Minimum Triangulation Score: "
                + minScoreTriangulation(values)
        );
    }
}