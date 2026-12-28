public class CountSteppingNumbers {

    private static long[][][] memo;
    private static boolean[][][] visited;

    public static long countSteppingNumbers(long low, long high) {

        return countUpTo(high) - countUpTo(low - 1);
    }

    private static long countUpTo(long n) {

        if (n < 0) {
            return 0;
        }

        String number = String.valueOf(n);

        memo = new long[number.length()][11][2];
        visited = new boolean[number.length()][11][2];

        return solve(number, 0, 10, false, true);
    }

    private static long solve(String number, int position,
                              int previousDigit, boolean started,
                              boolean tight) {

        if (position == number.length()) {
            return 1;
        }

        int startedIndex = started ? 1 : 0;

        if (!tight &&
                visited[position][previousDigit][startedIndex]) {
            return memo[position][previousDigit][startedIndex];
        }

        int limit = tight
                ? number.charAt(position) - '0'
                : 9;

        long count = 0;

        for (int digit = 0; digit <= limit; digit++) {

            boolean nextTight = tight && digit == limit;

            if (!started && digit == 0) {

                count += solve(number, position + 1,
                        10, false, nextTight);

            } else if (!started ||
                    Math.abs(digit - previousDigit) == 1) {

                count += solve(number, position + 1,
                        digit, true, nextTight);
            }
        }

        if (!tight) {
            visited[position][previousDigit][startedIndex] = true;
            memo[position][previousDigit][startedIndex] = count;
        }

        return count;
    }

    public static void main(String[] args) {

        long low = 0;
        long high = 21;

        System.out.println("Low: " + low);
        System.out.println("High: " + high);

        System.out.println("Stepping numbers: " +
                countSteppingNumbers(low, high));
    }
}