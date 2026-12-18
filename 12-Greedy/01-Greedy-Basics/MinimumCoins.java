import java.util.Arrays;
import java.util.Collections;

public class MinimumCoins {

    public static int minimumCoins(int[] coins, int amount) {

        Integer[] denominations = new Integer[coins.length];

        for (int i = 0; i < coins.length; i++) {
            denominations[i] = coins[i];
        }

        Arrays.sort(denominations, Collections.reverseOrder());

        int count = 0;

        for (int coin : denominations) {

            if (amount >= coin) {

                count += amount / coin;
                amount %= coin;
            }
        }

        return amount == 0 ? count : -1;
    }

    public static void main(String[] args) {

        int[] coins = {1, 2, 5, 10, 20, 50, 100, 500, 2000};

        int amount = 93;

        System.out.println(
                "Minimum coins required: "
                        + minimumCoins(coins, amount));
    }
}