import java.util.Arrays;

public class TravelingSalesman {
    public static int minTourCost(int[][] cost) {
        int n = cost.length;
        if (n < 2) return 0;
        if (n > 16) {
            throw new IllegalArgumentException("Use at most 16 cities");
        }

        int full = (1 << n) - 1;
        int[][] dp = new int[1 << n][n];

        for (int[] row : dp) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        dp[1][0] = 0;

        for (int mask = 1; mask <= full; mask++) {
            for (int last = 0; last < n; last++) {
                if (dp[mask][last] == Integer.MAX_VALUE) continue;

                for (int next = 1; next < n; next++) {
                    if ((mask & (1 << next)) != 0) continue;

                    int nextMask = mask | (1 << next);
                    dp[nextMask][next] = Math.min(
                        dp[nextMask][next],
                        dp[mask][last] + cost[last][next]
                    );
                }
            }
        }

        int best = Integer.MAX_VALUE;
        for (int last = 1; last < n; last++) {
            best = Math.min(best, dp[full][last] + cost[last][0]);
        }
        return best;
    }

    public static void main(String[] args) {
        int[][] cost = {
            {0, 10, 15, 20},
            {10, 0, 35, 25},
            {15, 35, 0, 30},
            {20, 25, 30, 0}
        };
        System.out.println(minTourCost(cost));
    }
}