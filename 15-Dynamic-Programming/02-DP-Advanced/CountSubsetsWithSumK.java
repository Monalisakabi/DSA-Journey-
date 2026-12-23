public class CountSubsetsWithSumK {

    public static int countSubsets(int[] arr, int target) {

        int[] dp = new int[target + 1];

        dp[0] = 1;

        for (int num : arr) {
            for (int sum = target; sum >= num; sum--) {
                dp[sum] += dp[sum - num];
            }
        }

        return dp[target];
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 3};
        int target = 6;

        System.out.println("Count of Subsets: "
                + countSubsets(arr, target));
    }
}