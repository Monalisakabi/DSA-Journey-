public class DistinctSubsequences {
    public static long countWays(String s, String t) {
        int m = t.length();
        long[] dp = new long[m + 1];
        dp[0] = 1;

        for (int i = 0; i < s.length(); i++) {
            for (int j = m; j >= 1; j--) {
                if (s.charAt(i) == t.charAt(j - 1)) {
                    dp[j] += dp[j - 1];
                }
            }
        }

        return dp[m];
    }

    public static void main(String[] args) {
        System.out.println("Distinct Subsequences: "
                + countWays("rabbbit", "rabbit"));
    }
}