import java.util.*;

public class CountSteppingNumbersInRange {

    private static final int MOD = 1_000_000_007;
    private static String bound;
    private static long[][][] memo;

    public static int countSteppingNumbers(String low, String high) {

        long highCount = count(high);
        long lowCount = count(decrement(low));

        return (int) ((highCount - lowCount + MOD) % MOD);
    }

    private static long count(String number) {

        if (number.equals("0")) {
            return 1;
        }

        bound = number;

        memo = new long[bound.length()][11][2];

        for (long[][] row : memo) {
            for (long[] column : row) {
                Arrays.fill(column, -1);
            }
        }

        return solve(0, 10, true, false);
    }

    private static long solve(int pos, int prev,
                              boolean tight, boolean started) {

        if (pos == bound.length()) {
            return 1;
        }

        int startedIndex = started ? 1 : 0;

        if (!tight && memo[pos][prev][startedIndex] != -1) {
            return memo[pos][prev][startedIndex];
        }

        int limit = tight ? bound.charAt(pos) - '0' : 9;

        long result = 0;

        for (int digit = 0; digit <= limit; digit++) {

            boolean nextTight =
                    tight && digit == limit;

            if (!started && digit == 0) {

                result += solve(
                        pos + 1, 10,
                        nextTight, false
                );

            } else {

                if (!started ||
                    Math.abs(digit - prev) == 1) {

                    result += solve(
                            pos + 1,
                            digit,
                            nextTight,
                            true
                    );
                }
            }

            result %= MOD;
        }

        if (!tight) {
            memo[pos][prev][startedIndex] = result;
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

        String low = "1";
        String high = "11";

        System.out.println(
                countSteppingNumbers(low, high)
        );
    }
}