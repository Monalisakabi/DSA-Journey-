public class Knapsack01 {

    public static int knapsack(int[] weights, int[] values, int capacity) {

        int[] dp = new int[capacity + 1];

        for (int i = 0; i < weights.length; i++) {

            for (int w = capacity; w >= weights[i]; w--) {

                dp[w] = Math.max(
                        dp[w],
                        values[i] + dp[w - weights[i]]
                );
            }
        }

        return dp[capacity];
    }

    public static void main(String[] args) {

        int[] weights = {1, 2, 4, 5};
        int[] values = {5, 4, 8, 6};
        int capacity = 5;

        System.out.println("Maximum Knapsack Value: "
                + knapsack(weights, values, capacity));
    }
}