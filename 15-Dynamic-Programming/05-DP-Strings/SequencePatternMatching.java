public class SequencePatternMatching {
    public static boolean isSubsequence(String pattern, String text) {
        int m = pattern.length();
        int n = text.length();
        boolean[][] dp = new boolean[m + 1][n + 1];

        for (int j = 0; j <= n; j++) {
            dp[0][j] = true;
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                dp[i][j] = dp[i][j - 1];

                if (pattern.charAt(i - 1) == text.charAt(j - 1)) {
                    dp[i][j] = dp[i][j] || dp[i - 1][j - 1];
                }
            }
        }

        return dp[m][n];
    }

    public static void main(String[] args) {
        System.out.println(isSubsequence("abc", "ahbgdc"));
        System.out.println(isSubsequence("acb", "ahbgdc"));
    }
}