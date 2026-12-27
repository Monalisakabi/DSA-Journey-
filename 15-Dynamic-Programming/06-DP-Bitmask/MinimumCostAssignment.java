import java.util.Arrays;

public class MinimumCostAssignment {
    public static long minCost(int[][] cost) {
        int n = cost.length;
        if (n > 20) {
            throw new IllegalArgumentException("Use at most 20 workers");
        }

        int full = (1 << n) - 1;
        long[] dp = new long[full + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;

        for (int mask = 0; mask < full; mask++) {
            if (dp[mask] == Long.MAX_VALUE) continue;

            int worker = Integer.bitCount(mask);

            for (int job = 0; job < n; job++) {
                if ((mask & (1 << job)) != 0) continue;

                int next = mask | (1 << job);
                dp[next] = Math.min(dp[next],
                    dp[mask] + cost[worker][job]);
            }
        }

        return dp[full];
    }

    public static void main(String[] args) {
        int[][] cost = {
            {9, 2, 7},
            {6, 4, 3},
            {5, 8, 1}
        };
        System.out.println(minCost(cost));
    }
}