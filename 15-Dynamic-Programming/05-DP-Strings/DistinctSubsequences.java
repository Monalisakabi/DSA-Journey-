import java.math.BigInteger;
import java.util.Arrays;

public class DistinctSubsequences {
    public static BigInteger countWays(String source, String target) {
        int n = target.length();
        BigInteger[] dp = new BigInteger[n + 1];
        Arrays.fill(dp, BigInteger.ZERO);
        dp[0] = BigInteger.ONE;

        for (int i = 0; i < source.length(); i++) {
            for (int j = n; j >= 1; j--) {
                if (source.charAt(i) == target.charAt(j - 1)) {
                    dp[j] = dp[j].add(dp[j - 1]);
                }
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {
        System.out.println(countWays("rabbbit", "rabbit"));
    }
}