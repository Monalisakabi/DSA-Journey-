import java.util.Arrays;

public class MaximizeANDSum {
    public static int maximumANDSum(int[] nums, int numSlots) {
        int[] power = new int[numSlots + 1];
        power[0] = 1;
        for (int i = 1; i <= numSlots; i++) {
            power[i] = power[i - 1] * 3;
        }

        // Each base-3 digit records whether a slot holds 0, 1, or 2 numbers.
        int[] dp = new int[power[numSlots]];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < dp.length; mask++) {
            if (dp[mask] < 0) continue;

            int index = 0;
            int state = mask;
            while (state > 0) {
                index += state % 3;
                state /= 3;
            }
            if (index == nums.length) continue;

            for (int slot = 1; slot <= numSlots; slot++) {
                int occupied = (mask / power[slot - 1]) % 3;
                if (occupied == 2) continue;

                int next = mask + power[slot - 1];
                int score = dp[mask] + (nums[index] & slot);
                dp[next] = Math.max(dp[next], score);
            }
        }

        int best = 0;
        for (int score : dp) {
            best = Math.max(best, score);
        }
        return best;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 6};
        System.out.println(maximumANDSum(nums, 3));
    }
}