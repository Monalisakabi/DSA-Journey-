public class ShortestCommonSupersequence {
    public static String shortestSupersequence(String a, String b) {
        int m = a.length();
        int n = b.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        StringBuilder result = new StringBuilder();
        int i = m, j = n;

        while (i > 0 && j > 0) {
            if (a.charAt(i - 1) == b.charAt(j - 1)) {
                result.append(a.charAt(--i));
                j--;
            } else if (dp[i - 1][j] >= dp[i][j - 1]) {
                result.append(a.charAt(--i));
            } else {
                result.append(b.charAt(--j));
            }
        }

        while (i > 0) result.append(a.charAt(--i));
        while (j > 0) result.append(b.charAt(--j));

        return result.reverse().toString();
    }

    public static void main(String[] args) {
        System.out.println(shortestSupersequence("abac", "cab"));
    }
}