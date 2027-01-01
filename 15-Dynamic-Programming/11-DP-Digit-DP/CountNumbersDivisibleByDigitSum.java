import java.util.Arrays;

public class CountNumbersDivisibleByDigitSum {

    private static String number;
    private static int target;
    private static long[][][] memo;

    public static long countNumbers(int n) {

        number = String.valueOf(n);

        int maxSum = number.length() * 9;
        long answer = 0;

        for (target = 1; target <= maxSum; target++) {

            memo = new long[number.length()]
                    [target + 1][target];

            for (long[][] a : memo) {
                for (long[] b : a) {
                    Arrays.fill(b, -1);
                }
            }

            answer += solve(0, 0, 0, true);
        }

        return answer;
    }

    private static long solve(int pos, int sum,
                              int remainder, boolean tight) {

        if (sum > target) {
            return 0;
        }

        if (pos == number.length()) {
            return sum == target && remainder == 0 ? 1 : 0;
        }

        if (!tight && memo[pos][sum][remainder] != -1) {
            return memo[pos][sum][remainder];
        }

        int limit = tight
                ? number.charAt(pos) - '0'
                : 9;

        long result = 0;

        for (int digit = 0; digit <= limit; digit++) {

            boolean nextTight = tight && digit == limit;

            int nextSum = sum + digit;

            int nextRemainder =
                    (remainder * 10 + digit) % target;

            result += solve(
                    pos + 1,
                    nextSum,
                    nextRemainder,
                    nextTight
            );
        }

        if (!tight) {
            memo[pos][sum][remainder] = result;
        }

        return result;
    }

    public static void main(String[] args) {

        int n = 20;

        System.out.println(countNumbers(n));
    }
}