import java.util.Arrays;

public class StrangePrinter {

    static int[][] dp;

    public static int strangePrinter(String s) {

        int n = s.length();

        if (n == 0) {
            return 0;
        }

        dp = new int[n][n];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(s, 0, n - 1);
    }

    private static int solve(String s, int i, int j) {

        if (i > j) {
            return 0;
        }

        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        int ans = 1 + solve(s, i + 1, j);

        for (int k = i + 1; k <= j; k++) {

            if (s.charAt(i) == s.charAt(k)) {

                int turns = solve(s, i + 1, k - 1)
                        + solve(s, k, j);

                ans = Math.min(ans, turns);
            }
        }

        return dp[i][j] = ans;
    }

    public static void main(String[] args) {

        String s = "aba";

        System.out.println(
                "Minimum Printing Turns: " + strangePrinter(s)
        );
    }
}