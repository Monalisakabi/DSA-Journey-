public class MedianOfRowWiseSortedMatrix {

    public static int findMedian(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        int min = matrix[0][0];
        int max = matrix[0][cols - 1];

        for (int i = 0; i < rows; i++) {
            min = Math.min(min, matrix[i][0]);
            max = Math.max(max, matrix[i][cols - 1]);
        }

        int low = min;
        int high = max;
        int required = (rows * cols) / 2;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            int count = countLessEqual(matrix, mid);

            if (count <= required) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return low;
    }

    private static int countLessEqual(int[][] matrix, int value) {
        int count = 0;

        for (int[] row : matrix) {
            int low = 0;
            int high = row.length - 1;

            while (low <= high) {
                int mid = low + (high - low) / 2;

                if (row[mid] <= value) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }

            count += low;
        }

        return count;
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {1, 3, 5},
            {2, 6, 9},
            {3, 6, 9}
        };

        System.out.println("Median: " + findMedian(matrix));
    }
}