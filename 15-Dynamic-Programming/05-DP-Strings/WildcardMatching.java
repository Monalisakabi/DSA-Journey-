public class WildcardMatching {
    public static boolean isMatch(String s, String pattern) {
        int m = s.length();
        int n = pattern.length();
        boolean[][] dp = new boolean[m + 1][n + 1];

        dp[0][0] = true;

        for (int j = 1; j <= n; j++) {
            if (pattern.charAt(j - 1) == '*') {
                dp[0][j] = dp[0][j - 1];
            }
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                char p = pattern.charAt(j - 1);

                if (p == '*') {
                    dp[i][j] = dp[i][j - 1] || dp[i - 1][j];
                } else if (p == '?' || p == s.charAt(i - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                }
            }
        }

        return dp[m][n];
    }

    public static void main(String[] args) {
        System.out.println(isMatch("adceb", "*a*b"));
    }
}