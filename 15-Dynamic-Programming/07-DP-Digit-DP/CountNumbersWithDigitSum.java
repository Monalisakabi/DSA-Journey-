public class CountNumbersWithDigitSum {

    public static int countNumbersWithDigitSum(int n, int targetSum) {

        String number = String.valueOf(n);
        int[][] memo = new int[number.length()][targetSum + 1];

        for (int i = 0; i < memo.length; i++) {
            java.util.Arrays.fill(memo[i], -1);
        }

        return solve(number, 0, targetSum, true, memo);
    }

    private static int solve(String number, int position,
                             int remainingSum, boolean tight,
                             int[][] memo) {

        if (remainingSum < 0) {
            return 0;
        }

        if (position == number.length()) {
            return remainingSum == 0 ? 1 : 0;
        }

        if (!tight && memo[position][remainingSum] != -1) {
            return memo[position][remainingSum];
        }

        int limit = tight
                ? number.charAt(position) - '0'
                : 9;

        int count = 0;

        for (int digit = 0; digit <= limit; digit++) {

            count += solve(
                    number,
                    position + 1,
                    remainingSum - digit,
                    tight && digit == limit,
                    memo
            );
        }

        if (!tight) {
            memo[position][remainingSum] = count;
        }

        return count;
    }

    public static void main(String[] args) {

        int n = 25;
        int targetSum = 5;

        System.out.println("Number: " + n);
        System.out.println("Target digit sum: " + targetSum);
        System.out.println(
                "Count: " +
                countNumbersWithDigitSum(n, targetSum)
        );
    }
}