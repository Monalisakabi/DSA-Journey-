public class BestTimeToBuyAndSellStockWithCooldown {
    public static int maxProfit(int[] prices) {
        int hold = Integer.MIN_VALUE;
        int sold = 0;
        int rest = 0;

        for (int price : prices) {
            int nextHold = Math.max(hold, rest - price);
            int nextSold = hold == Integer.MIN_VALUE ? 0 : hold + price;
            int nextRest = Math.max(rest, sold);

            hold = nextHold;
            sold = nextSold;
            rest = nextRest;
        }

        return Math.max(sold, rest);
    }

    public static void main(String[] args) {
        int[] prices = {1, 2, 3, 0, 2};
        System.out.println("Maximum Profit: " + maxProfit(prices));
    }
}