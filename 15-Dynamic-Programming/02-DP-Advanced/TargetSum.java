public class TargetSum {

    public static int findTargetSumWays(int[] nums, int target) {

        int totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        if (Math.abs(target) > totalSum ||
                (totalSum + target) % 2 != 0) {
            return 0;
        }

        int requiredSum = (totalSum + target) / 2;

        int[] dp = new int[requiredSum + 1];
        dp[0] = 1;

        for (int num : nums) {

            for (int sum = requiredSum; sum >= num; sum--) {
                dp[sum] += dp[sum - num];
            }
        }

        return dp[requiredSum];
    }

    public static void main(String[] args) {

        int[] nums = {1, 1, 1, 1, 1};
        int target = 3;

        System.out.println("Number of Ways: "
                + findTargetSumWays(nums, target));
    }
}