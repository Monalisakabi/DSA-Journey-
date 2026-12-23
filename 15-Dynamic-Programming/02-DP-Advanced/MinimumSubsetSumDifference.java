public class MinimumSubsetSumDifference {

    public static int minDifference(int[] arr) {

        int totalSum = 0;

        for (int num : arr) {
            totalSum += num;
        }

        boolean[] dp = new boolean[totalSum + 1];
        dp[0] = true;

        for (int num : arr) {
            for (int sum = totalSum; sum >= num; sum--) {
                dp[sum] = dp[sum] || dp[sum - num];
            }
        }

        int minDiff = Integer.MAX_VALUE;

        for (int sum = 0; sum <= totalSum / 2; sum++) {
            if (dp[sum]) {
                minDiff = Math.min(minDiff, totalSum - 2 * sum);
            }
        }

        return minDiff;
    }

    public static void main(String[] args) {

        int[] arr = {1, 6, 11, 5};

        System.out.println("Minimum Subset Sum Difference: "
                + minDifference(arr));
    }
}