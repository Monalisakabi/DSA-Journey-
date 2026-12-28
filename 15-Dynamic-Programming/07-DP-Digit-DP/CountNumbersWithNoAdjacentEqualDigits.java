import java.util.Arrays;

public class CountNumbersWithNoAdjacentEqualDigits {

    private static String number;
    private static long[][][][] memo;

    public static long countNumbers(int n) {

        number = String.valueOf(n);

        int length = number.length();

        memo = new long[length][11][2][2];

        for (long[][][] a : memo) {
            for (long[][] b : a) {
                for (long[] c : b) {
                    Arrays.fill(c, -1);
                }
            }
        }

        return solve(0, 10, 0, 1);
    }

    private static long solve(int position, int previousDigit,
                              int started, int tight) {

        if (position == number.length()) {
            return 1;
        }

        if (memo[position][previousDigit][started][tight] != -1) {
            return memo[position][previousDigit][started][tight];
        }

        int limit = tight == 1
                ? number.charAt(position) - '0'
                : 9;

        long count = 0;

        for (int digit = 0; digit <= limit; digit++) {

            int nextTight =
                    (tight == 1 && digit == limit) ? 1 : 0;

            if (started == 0 && digit == 0) {

                count += solve(position + 1,
                        10, 0, nextTight);

            } else if (started == 0 || digit != previousDigit) {

                count += solve(position + 1,
                        digit, 1, nextTight);
            }
        }

        return memo[position][previousDigit][started][tight] = count;
    }

    public static void main(String[] args) {

        int n = 20;

        System.out.println("Input: " + n);
        System.out.println(
                "Count: " + countNumbers(n)
        );
    }
}