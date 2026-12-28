import java.util.Arrays;

public class CountNumbersInRange {

    public static long countNumbers(int low, int high,
                                    int minSum, int maxSum) {

        if (low > high || minSum > maxSum) {
            return 0;
        }

        return countUpTo(high, minSum, maxSum)
                - countUpTo(low - 1, minSum, maxSum);
    }

    private static long countUpTo(int n, int minSum, int maxSum) {

        if (n < 0) {
            return 0;
        }

        String number = String.valueOf(n);

        long[][] memo = new long[number.length() + 1]
                [maxSum + 1];

        for (long[] row : memo) {
            Arrays.fill(row, -1);
        }

        return solve(number, 0, 0, minSum, maxSum, true, memo);
    }

    private static long solve(String number, int position,
                              int sum, int minSum, int maxSum,
                              boolean tight, long[][] memo) {

        if (sum > maxSum) {
            return 0;
        }

        if (position == number.length()) {
            return sum >= minSum && sum <= maxSum ? 1 : 0;
        }

        if (!tight && memo[position][sum] != -1) {
            return memo[position][sum];
        }

        int limit = tight
                ? number.charAt(position) - '0'
                : 9;

        long count = 0;

        for (int digit = 0; digit <= limit; digit++) {

            boolean nextTight = tight && digit == limit;

            count += solve(
                    number,
                    position + 1,
                    sum + digit,
                    minSum,
                    maxSum,
                    nextTight,
                    memo
            );
        }

        if (!tight) {
            memo[position][sum] = count;
        }

        return count;
    }

    public static void main(String[] args) {

        int low = 1;
        int high = 100;
        int minSum = 2;
        int maxSum = 5;

        System.out.println("Range: " + low + " to " + high);
        System.out.println("Minimum digit sum: " + minSum);
        System.out.println("Maximum digit sum: " + maxSum);

        System.out.println("Count: " +
                countNumbers(low, high, minSum, maxSum));
    }
}