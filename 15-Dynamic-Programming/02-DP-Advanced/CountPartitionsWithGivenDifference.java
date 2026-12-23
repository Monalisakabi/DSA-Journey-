public class CountPartitionsWithGivenDifference {

    public static int countPartitions(int[] arr, int difference) {

        int totalSum = 0;

        for (int num : arr) {
            totalSum += num;
        }

        if (Math.abs(difference) > totalSum ||
                (totalSum + difference) % 2 != 0) {
            return 0;
        }

        int target = (totalSum + difference) / 2;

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

        int[] arr = {1, 1, 2, 3};
        int difference = 1;

        System.out.println("Count of Partitions: "
                + countPartitions(arr, difference));
    }
}