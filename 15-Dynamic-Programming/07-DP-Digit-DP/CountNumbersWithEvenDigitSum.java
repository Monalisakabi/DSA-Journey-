import java.util.Arrays;

public class CountNumbersWithEvenDigitSum {

    private static long[][][][] memo;

    public static long countNumbers(int n) {

        String number = String.valueOf(n);

        memo = new long[number.length()][2][2][2];

        for (long[][][] a : memo) {
            for (long[][] b : a) {
                for (long[] c : b) {
                    Arrays.fill(c, -1);
                }
            }
        }

        return solve(number, 0, 0, 1, 1);
    }

    private static long solve(String number, int position,
                              int parity, int tight, int started) {

        if (position == number.length()) {
            return parity == 0 ? 1 : 0;
        }

        if (memo[position][parity][tight][started] != -1) {
            return memo[position][parity][tight][started];
        }

        int limit = tight == 1
                ? number.charAt(position) - '0'
                : 9;

        long count = 0;

        for (int digit = 0; digit <= limit; digit++) {

            int nextTight = (tight == 1 && digit == limit) ? 1 : 0;
            int nextStarted = (started == 1 || digit != 0) ? 1 : 0;

            int nextParity = (parity + digit) % 2;

            count += solve(number, position + 1,
                    nextParity, nextTight, nextStarted);
        }

        return memo[position][parity][tight][started] = count;
    }

    public static void main(String[] args) {

        int n = 20;

        System.out.println("Input: " + n);
        System.out.println("Numbers with even digit sum: "
                + countNumbers(n));
    }
}