public class FrogJump {

    public static int frogJump(int[] heights) {

        int n = heights.length;

        if (n <= 1) {
            return 0;
        }

        int prev2 = 0;
        int prev1 = 0;

        for (int i = 1; i < n; i++) {

            int oneStep = prev1 + Math.abs(heights[i] - heights[i - 1]);

            int twoStep = Integer.MAX_VALUE;

            if (i > 1) {
                twoStep = prev2 + Math.abs(heights[i] - heights[i - 2]);
            }

            int current = Math.min(oneStep, twoStep);

            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }

    public static void main(String[] args) {

        int[] heights = {10, 20, 30, 10};

        System.out.println("Minimum energy required: " + frogJump(heights));
    }
}