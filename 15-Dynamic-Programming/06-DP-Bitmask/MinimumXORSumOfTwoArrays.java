public class MinimumXORSumOfTwoArrays {
    public static int minimumXORSum(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int states = 1 << n;
        int[] dp = new int[states];

        java.util.Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int mask = 0; mask < states - 1; mask++) {
            int i = Integer.bitCount(mask);

            for (int j = 0; j < n; j++) {
                int bit = 1 << j;
                if ((mask & bit) != 0) continue;

                int next = mask | bit;
                int cost = dp[mask] + (nums1[i] ^ nums2[j]);
                dp[next] = Math.min(dp[next], cost);
            }
        }

        return dp[states - 1];
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 2};
        int[] nums2 = {2, 3};
        System.out.println(minimumXORSum(nums1, nums2));
    }
}