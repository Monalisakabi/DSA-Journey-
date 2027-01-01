import java.util.Arrays;

public class CountOfIntegersWithDigitSumInRange {

    private static final int MOD = 1_000_000_007;

    private static String bound;
    private static int minSum;
    private static int maxSum;
    private static long[][] memo;

    public static int count(String num1, String num2,
                            int min_sum, int max_sum) {

        minSum = min_sum;
        maxSum = max_sum;

        long high = countUpTo(num2);
        long low = countUpTo(decrement(num1));

        return (int) ((high - low + MOD) % MOD);
    }

    private static long countUpTo(String number) {

        bound = number;

        memo = new long[bound.length()][maxSum + 1];

        for (long[] row : memo) {
            Arrays.fill(row, -1);
        }

        return solve(0, 0, true);
    }

    private static long solve(int pos, int sum, boolean tight) {

        if (sum > maxSum) {
            return 0;
        }

        if (pos == bound.length()) {
            return sum >= minSum ? 1 : 0;
        }

        if (!tight && memo[pos][sum] != -1) {
            return memo[pos][sum];
        }

        int limit = tight
                ? bound.charAt(pos) - '0'
                : 9;

        long result = 0;

        for (int digit = 0; digit <= limit; digit++) {

            boolean nextTight =
                    tight && digit == limit;

            result += solve(
                    pos + 1,
                    sum + digit,
                    nextTight
            );

            result %= MOD;
        }

        if (!tight) {
            memo[pos][sum] = result;
        }

        return result;
    }

    private static String decrement(String number) {

        if (number.equals("0")) {
            return "0";
        }

        char[] digits = number.toCharArray();

        int i = digits.length - 1;

        while (i >= 0 && digits[i] == '0') {
            digits[i] = '9';
            i--;
        }

        digits[i]--;

        int start = 0;

        while (start < digits.length - 1 &&
               digits[start] == '0') {
            start++;
        }

        return new String(
                digits, start, digits.length - start
        );
    }

    public static void main(String[] args) {

        String num1 = "1";
        String num2 = "12";

        int min_sum = 1;
        int max_sum = 8;

        System.out.println(
                count(num1, num2, min_sum, max_sum)
        );
    }
}