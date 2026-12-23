public class CoinChangeII {

    public static int change(int amount, int[] coins) {

        int[] dp = new int[amount + 1];

        dp[0] = 1;

        for (int coin : coins) {

            for (int sum = coin; sum <= amount; sum++) {

                dp[sum] += dp[sum - coin];
            }
        }

        return dp[amount];
    }

    public static void main(String[] args) {

        int[] coins = {1, 2, 5};
        int amount = 5;

        System.out.println("Total Combinations: "
                + change(amount, coins));
    }
}