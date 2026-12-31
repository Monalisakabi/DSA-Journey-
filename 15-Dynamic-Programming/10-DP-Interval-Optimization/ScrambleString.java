import java.util.Arrays;

public class ScrambleString {

    static int[][][] dp;
    static String s1, s2;

    public static boolean isScramble(String str1, String str2) {

        if (str1.length() != str2.length()) {
            return false;
        }

        s1 = str1;
        s2 = str2;

        int n = s1.length();

        dp = new int[n][n][n + 1];

        for (int[][] matrix : dp) {
            for (int[] row : matrix) {
                Arrays.fill(row, -1);
            }
        }

        return solve(0, 0, n);
    }

    private static boolean solve(int i, int j, int len) {

        if (s1.substring(i, i + len)
                .equals(s2.substring(j, j + len))) {
            return true;
        }

        if (dp[i][j][len] != -1) {
            return dp[i][j][len] == 1;
        }

        int[] frequency = new int[26];

        for (int k = 0; k < len; k++) {
            frequency[s1.charAt(i + k) - 'a']++;
            frequency[s2.charAt(j + k) - 'a']--;
        }

        for (int count : frequency) {
            if (count != 0) {
                dp[i][j][len] = 0;
                return false;
            }
        }

        for (int k = 1; k < len; k++) {

            // Without swapping
            if (solve(i, j, k)
                    && solve(i + k, j + k, len - k)) {

                dp[i][j][len] = 1;
                return true;
            }

            // With swapping
            if (solve(i, j + len - k, k)
                    && solve(i + k, j, len - k)) {

                dp[i][j][len] = 1;
                return true;
            }
        }

        dp[i][j][len] = 0;
        return false;
    }

    public static void main(String[] args) {

        String s1 = "great";
        String s2 = "rgeat";

        System.out.println(
                "Is Scramble String: " + isScramble(s1, s2)
        );
    }
}