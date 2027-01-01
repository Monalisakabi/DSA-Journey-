import java.util.Arrays;

public class CountNumbersWithDigitSum {

    private static String number;
    private static long[][] memo;

    public static long countNumbersWithDigitSum(int n, int target) {

        number = String.valueOf(n);

        memo = new long[number.length()][target + 1];

        for (long[] row : memo) {
            Arrays.fill(row, -1);
        }

        return solve(0, 0, target, true);
    }

    private static long solve(int pos, int sum,
                              int target, boolean tight) {

        if (sum > target) {
            return 0;
        }

        if (pos == number.length()) {
            return sum == target ? 1 : 0;
        }

        if (!tight && memo[pos][sum] != -1) {
            return memo[pos][sum];
        }

        int limit = tight
                ? number.charAt(pos) - '0'
                : 9;

        long result = 0;

        for (int digit = 0; digit <= limit; digit++) {

            boolean nextTight =
                    tight && digit == limit;

            result += solve(
                    pos + 1,
                    sum + digit,
                    target,
                    nextTight
            );
        }

        if (!tight) {
            memo[pos][sum] = result;
        }

        return result;
    }

    public static void main(String[] args) {

        int n = 100;
        int target = 2;

        System.out.println(
                countNumbersWithDigitSum(n, target)
        );
    }
}