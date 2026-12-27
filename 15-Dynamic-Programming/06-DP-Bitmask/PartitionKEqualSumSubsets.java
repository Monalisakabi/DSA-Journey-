import java.util.Arrays;

public class PartitionKEqualSumSubsets {
    public static boolean canPartition(int[] nums, int k) {
        int n = nums.length;
        if (k <= 0 || k > n) return false;
        if (n > 20) {
            throw new IllegalArgumentException("Use at most 20 elements");
        }

        long total = 0;
        for (int num : nums) {
            if (num <= 0) {
                throw new IllegalArgumentException("Use positive integers");
            }
            total += num;
        }

        if (total % k != 0) return false;
        long target = total / k;

        int states = 1 << n;
        long[] dp = new long[states];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < states; mask++) {
            if (dp[mask] == -1) continue;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) continue;

                long sum = dp[mask] + nums[i];
                if (sum > target) continue;

                int next = mask | (1 << i);
                dp[next] = sum % target;
            }
        }

        return dp[states - 1] == 0;
    }

    public static void main(String[] args) {
        System.out.println(canPartition(new int[]{4, 3, 2, 3, 5, 2, 1}, 4));
        System.out.println(canPartition(new int[]{1, 2, 3, 4}, 3));
    }
}