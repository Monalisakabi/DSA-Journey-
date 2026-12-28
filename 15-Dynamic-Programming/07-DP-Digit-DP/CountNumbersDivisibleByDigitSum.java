import java.util.Arrays;

public class CountNumbersDivisibleByDigitSum {

    private static long[][][] memo;
    private static String number;
    private static int targetSum;

    public static long countNumbers(int n) {

        number = String.valueOf(n);

        int maxSum = number.length() * 9;
        long answer = 0;

        for (targetSum = 1; targetSum <= maxSum; targetSum++) {

            memo = new long[number.length()]
                    [targetSum + 1][targetSum];

            for (long[][] a : memo) {
                for (long[] b : a) {
                    Arrays.fill(b, -1);
                }
            }

            answer += solve(0, 0, 0, true);
        }

        return answer;
    }

    private static long solve(int position, int sum,
                              int remainder, boolean tight) {

        if (sum > targetSum) {
            return 0;
        }

        if (position == number.length()) {
            return sum == targetSum && remainder == 0 ? 1 : 0;
        }

        if (!tight && memo[position][sum][remainder] != -1) {
            return memo[position][sum][remainder];
        }

        int limit = tight
                ? number.charAt(position) - '0'
                : 9;

        long count = 0;

        for (int digit = 0; digit <= limit; digit++) {

            boolean nextTight = tight && digit == limit;

            count += solve(
                    position + 1,
                    sum + digit,
                    (remainder * 10 + digit) % targetSum,
                    nextTight
            );
        }

        if (!tight) {
            memo[position][sum][remainder] = count;
        }

        return count;
    }

    public static void main(String[] args) {

        int n = 20;

        System.out.println("Input: " + n);
        System.out.println(
                "Count: " + countNumbers(n)
        );
    }
}