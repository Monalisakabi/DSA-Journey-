import java.math.BigInteger;

public class CountPalindromicSubsequences {
    public static BigInteger count(String s) {
        int n = s.length();
        if (n == 0) return BigInteger.ZERO;

        BigInteger[][] dp = new BigInteger[n][n];

        for (int i = n - 1; i >= 0; i--) {
            dp[i][i] = BigInteger.ONE;

            for (int j = i + 1; j < n; j++) {
                BigInteger inner = (j == i + 1)
                    ? BigInteger.ZERO : dp[i + 1][j - 1];

                BigInteger total = dp[i + 1][j].add(dp[i][j - 1]);

                if (s.charAt(i) == s.charAt(j)) {
                    dp[i][j] = total.add(BigInteger.ONE);
                } else {
                    dp[i][j] = total.subtract(inner);
                }
            }
        }

        return dp[0][n - 1];
    }

    public static void main(String[] args) {
        System.out.println(count("aaa"));
    }
}