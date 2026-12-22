public class MaximumSumOfNonAdjacentElements {

    public static int maximumSum(int[] arr) {

        int n = arr.length;

        if (n == 0) {
            return 0;
        }

        int prev2 = 0;
        int prev1 = Math.max(0, arr[0]);

        for (int i = 1; i < n; i++) {

            int pick = arr[i] + prev2;

            int notPick = prev1;

            int current = Math.max(pick, notPick);

            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }

    public static void main(String[] args) {

        int[] arr = {2, 1, 4, 9};

        System.out.println("Maximum sum: " + maximumSum(arr));
    }
}