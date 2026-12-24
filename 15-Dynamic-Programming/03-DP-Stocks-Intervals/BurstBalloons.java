public class BurstBalloons {
    public static int maxCoins(int[] nums) {
        int n = nums.length;
        int[] values = new int[n + 2];
        values[0] = 1;
        values[n + 1] = 1;
        System.arraycopy(nums, 0, values, 1, n);

        int[][] dp = new int[n + 2][n + 2];

        for (int length = 1; length <= n; length++) {
            for (int left = 1; left + length - 1 <= n; left++) {
                int right = left + length - 1;

                for (int last = left; last <= right; last++) {
                    int coins = dp[left][last - 1]
                            + values[left - 1] * values[last] * values[right + 1]
                            + dp[last + 1][right];
                    dp[left][right] = Math.max(dp[left][right], coins);
                }
            }
        }

        return dp[1][n];
    }

    public static void main(String[] args) {
        int[] nums = {3, 1, 5, 8};
        System.out.println("Maximum Coins: " + maxCoins(nums));
    }
}