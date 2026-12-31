import java.util.Arrays;

public class RemoveBoxes {

    static int[][][] dp;

    public static int removeBoxes(int[] boxes) {

        int n = boxes.length;

        dp = new int[n][n][n + 1];

        for (int[][] matrix : dp) {
            for (int[] row : matrix) {
                Arrays.fill(row, -1);
            }
        }

        return solve(boxes, 0, n - 1, 0);
    }

    private static int solve(int[] boxes, int left, int right, int count) {

        if (left > right) {
            return 0;
        }

        if (dp[left][right][count] != -1) {
            return dp[left][right][count];
        }

        while (right > left && boxes[right] == boxes[right - 1]) {
            right--;
            count++;
        }

        int group = count + 1;

        int result = solve(boxes, left, right - 1, 0)
                + group * group;

        for (int i = left; i < right; i++) {

            if (boxes[i] == boxes[right]) {

                int score = solve(boxes, left, i, count + 1)
                        + solve(boxes, i + 1, right - 1, 0);

                result = Math.max(result, score);
            }
        }

        return dp[left][right][count] = result;
    }

    public static void main(String[] args) {

        int[] boxes = {1, 3, 2, 2, 2, 3, 4, 3, 1};

        System.out.println(
                "Maximum Score: " + removeBoxes(boxes)
        );
    }
}