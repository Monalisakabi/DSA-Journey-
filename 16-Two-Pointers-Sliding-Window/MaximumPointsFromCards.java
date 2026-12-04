public class MaximumPointsFromCards {

    public static int maxScore(int[] cardPoints, int k) {

        int total = 0;

        for (int i = 0; i < k; i++) {
            total += cardPoints[i];
        }

        int maxSum = total;

        int right = cardPoints.length - 1;

        for (int i = k - 1; i >= 0; i--) {

            total -= cardPoints[i];
            total += cardPoints[right];

            right--;

            maxSum = Math.max(maxSum, total);
        }

        return maxSum;
    }

    public static void main(String[] args) {

        int[] cardPoints = {1, 2, 3, 4, 5, 6, 1};

        int k = 3;

        System.out.println("Maximum Score: "
                + maxScore(cardPoints, k));
    }
}