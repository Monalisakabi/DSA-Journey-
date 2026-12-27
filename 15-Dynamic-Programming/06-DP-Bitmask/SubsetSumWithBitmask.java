public class SubsetSumWithBitmask {
    public static boolean hasSubsetSum(int[] nums, int target) {
        int n = nums.length;
        if (n > 20) {
            throw new IllegalArgumentException("Use at most 20 elements");
        }

        for (int mask = 1; mask < (1 << n); mask++) {
            long sum = 0;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    sum += nums[i];
                }
            }

            if (sum == target) return true;
        }

        return false;
    }

    public static void main(String[] args) {
        int[] nums = {3, 34, 4, 12, 5, 2};
        System.out.println(hasSubsetSum(nums, 9));
        System.out.println(hasSubsetSum(nums, 30));
    }
}