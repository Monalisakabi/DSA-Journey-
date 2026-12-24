public class BestTimeToBuyAndSellStockWithTransactionFee {
    public static int maxProfit(int[] prices, int fee) {
        if (prices.length == 0) {
            return 0;
        }

        int cash = 0;
        int hold = -prices[0];

        for (int i = 1; i < prices.length; i++) {
            int nextCash = Math.max(cash, hold + prices[i] - fee);
            int nextHold = Math.max(hold, cash - prices[i]);

            cash = nextCash;
            hold = nextHold;
        }

        return cash;
    }

    public static void main(String[] args) {
        int[] prices = {1, 3, 2, 8, 4, 9};
        int fee = 2;
        System.out.println("Maximum Profit: " + maxProfit(prices, fee));
    }
}