import java.util.*;

public class NumberOfBeautifulIntegersInRange {

    private static String number;
    private static int divisor;
    private static Map<String, Long> memo;

    public static int numberOfBeautifulIntegers(int low, int high, int k) {

        return (int) (countBeautiful(high, k)
                - countBeautiful(low - 1, k));
    }

    private static long countBeautiful(int n, int k) {

        if (n <= 0) {
            return 0;
        }

        number = String.valueOf(n);
        divisor = k;
        memo = new HashMap<>();

        return solve(0, 0, 0, true, false);
    }

    private static long solve(int pos, int diff, int remainder,
                              boolean tight, boolean started) {

        if (pos == number.length()) {
            return started && diff == 0 && remainder == 0 ? 1 : 0;
        }

        String key = pos + "," + diff + "," + remainder + "," + started;

        if (!tight && memo.containsKey(key)) {
            return memo.get(key);
        }

        int limit = tight ? number.charAt(pos) - '0' : 9;
        long result = 0;

        for (int digit = 0; digit <= limit; digit++) {

            boolean nextTight = tight && digit == limit;
            boolean nextStarted = started || digit != 0;

            int nextDiff = diff;
            int nextRemainder = remainder;

            if (nextStarted) {

                if (digit % 2 == 0) {
                    nextDiff++;
                } else {
                    nextDiff--;
                }

                nextRemainder =
                        (remainder * 10 + digit) % divisor;
            }

            result += solve(
                    pos + 1,
                    nextDiff,
                    nextRemainder,
                    nextTight,
                    nextStarted
            );
        }

        if (!tight) {
            memo.put(key, result);
        }

        return result;
    }

    public static void main(String[] args) {

        int low = 10;
        int high = 20;
        int k = 3;

        System.out.println(
                numberOfBeautifulIntegers(low, high, k)
        );
    }
}