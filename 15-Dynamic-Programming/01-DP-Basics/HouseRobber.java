public class HouseRobber {

    public static int rob(int[] money) {

        int n = money.length;

        if (n == 0) {
            return 0;
        }

        int prev2 = 0;
        int prev1 = Math.max(0, money[0]);

        for (int i = 1; i < n; i++) {

            int robCurrent = money[i] + prev2;

            int skipCurrent = prev1;

            int current = Math.max(robCurrent, skipCurrent);

            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }

    public static void main(String[] args) {

        int[] money = {2, 7, 9, 3, 1};

        System.out.println("Maximum money robbed: " + rob(money));
    }
}