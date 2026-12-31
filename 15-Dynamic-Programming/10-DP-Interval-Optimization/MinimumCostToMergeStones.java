import java.util.Arrays;

public class MinimumCostToMergeStones {

    static int[] prefix;
    static int[][] dp;
    static int k;

    public static int mergeStones(int[] stones, int K) {

        int n = stones.length;
        k = K;

        if ((n - 1) % (k - 1) != 0) {
            return -1;
        }

        prefix = new int[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + stones[i];
        }

        dp = new int[n][n];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(0, n - 1);
    }

    private static int solve(int i, int j) {

        if (i == j) {
            return 0;
        }

        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        int minCost = Integer.MAX_VALUE;

        for (int mid = i; mid < j; mid += k - 1) {

            int left = solve(i, mid);
            int right = solve(mid + 1, j);

            minCost = Math.min(minCost, left + right);
        }

        if ((j - i) % (k - 1) == 0) {
            minCost += prefix[j + 1] - prefix[i];
        }

        return dp[i][j] = minCost;
    }

    public static void main(String[] args) {

        int[] stones = {3, 2, 4, 1};
        int K = 2;

        System.out.println(
                "Minimum Merge Cost: " + mergeStones(stones, K)
        );
    }
}