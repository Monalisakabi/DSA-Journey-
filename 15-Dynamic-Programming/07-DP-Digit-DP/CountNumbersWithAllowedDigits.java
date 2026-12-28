public class CountNumbersWithAllowedDigits {

    private static boolean[] allowed = new boolean[10];
    private static int[][][] memo;
    private static boolean[][][] visited;

    public static int countNumbers(int n, int[] digits) {

        for (int digit : digits) {
            allowed[digit] = true;
        }

        String number = String.valueOf(n);

        memo = new int[number.length()][2][2];
        visited = new boolean[number.length()][2][2];

        return solve(number, 0, true, false);
    }

    private static int solve(String number, int position,
                             boolean tight, boolean started) {

        if (position == number.length()) {
            return started ? 1 : 0;
        }

        int tightIndex = tight ? 1 : 0;
        int startedIndex = started ? 1 : 0;

        if (visited[position][tightIndex][startedIndex]) {
            return memo[position][tightIndex][startedIndex];
        }

        int limit = tight
                ? number.charAt(position) - '0'
                : 9;

        int count = 0;

        for (int digit = 0; digit <= limit; digit++) {

            boolean nextTight = tight && digit == limit;

            if (!started && digit == 0) {
                count += solve(number, position + 1,
                        nextTight, false);
            } else if (allowed[digit]) {
                count += solve(number, position + 1,
                        nextTight, true);
            }
        }

        visited[position][tightIndex][startedIndex] = true;
        memo[position][tightIndex][startedIndex] = count;

        return count;
    }

    public static void main(String[] args) {

        int n = 20;
        int[] digits = {1, 3, 5, 7};

        System.out.println("Number: " + n);
        System.out.println("Count: " +
                countNumbers(n, digits));
    }
}