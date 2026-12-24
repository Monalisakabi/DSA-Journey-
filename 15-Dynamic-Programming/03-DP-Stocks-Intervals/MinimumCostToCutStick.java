import java.util.Arrays;

public class MinimumCostToCutStick {
    public static int minCost(int n, int[] cuts) {
        int m = cuts.length;
        int[] positions = new int[m + 2];
        positions[0] = 0;
        positions[m + 1] = n;
        System.arraycopy(cuts, 0, positions, 1, m);
        Arrays.sort(positions);

        int[][] dp = new int[m + 2][m + 2];

        for (int length = 1; length <= m; length++) {
            for (int i = 1; i + length - 1 <= m; i++) {
                int j = i + length - 1;
                dp[i][j] = Integer.MAX_VALUE;

                for (int k = i; k <= j; k++) {
                    int cost = positions[j + 1] - positions[i - 1]
                            + dp[i][k - 1] + dp[k + 1][j];
                    dp[i][j] = Math.min(dp[i][j], cost);
                }
            }
        }

        return dp[1][m];
    }

    public static void main(String[] args) {
        int[] cuts = {1, 3, 4, 5};
        System.out.println("Minimum Cost: " + minCost(7, cuts));
    }
}