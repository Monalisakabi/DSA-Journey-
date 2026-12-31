import java.util.Arrays;

public class MinimumCostToCutAStick {

    public static int minCost(int n, int[] cuts) {

        int c = cuts.length;

        int[] points = new int[c + 2];

        points[0] = 0;
        points[c + 1] = n;

        for (int i = 0; i < c; i++) {
            points[i + 1] = cuts[i];
        }

        Arrays.sort(points);

        int[][] dp = new int[c + 2][c + 2];

        for (int len = 2; len <= c + 1; len++) {

            for (int i = 0; i + len <= c + 1; i++) {

                int j = i + len;
                dp[i][j] = Integer.MAX_VALUE;

                for (int k = i + 1; k < j; k++) {

                    int cost = points[j] - points[i]
                            + dp[i][k]
                            + dp[k][j];

                    dp[i][j] = Math.min(dp[i][j], cost);
                }

                if (dp[i][j] == Integer.MAX_VALUE) {
                    dp[i][j] = 0;
                }
            }
        }

        return dp[0][c + 1];
    }

    public static void main(String[] args) {

        int n = 7;
        int[] cuts = {1, 3, 4, 5};

        System.out.println("Minimum Cost: " + minCost(n, cuts));
    }
}