public class NonNegativeIntegersWithoutConsecutiveOnes {

    public static int findIntegers(int n) {

        int[] dp = new int[32];

        dp[0] = 1;
        dp[1] = 2;

        // Precompute valid binary combinations
        for (int i = 2; i < 32; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        int count = 0;
        int previousBit = 0;

        for (int i = 30; i >= 0; i--) {

            if ((n & (1 << i)) != 0) {

                count += dp[i];

                if (previousBit == 1) {
                    return count;
                }

                previousBit = 1;
            } 
            else {
                previousBit = 0;
            }
        }

        return count + 1;
    }

    public static void main(String[] args) {

        int n = 5;

        System.out.println(findIntegers(n));
    }
}