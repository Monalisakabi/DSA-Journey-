public class FindPeakElement2D {

    public static int[] findPeak(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        int low = 0;
        int high = cols - 1;

        while (low <= high) {
            int midCol = low + (high - low) / 2;

            // Find maximum element in the middle column
            int maxRow = 0;

            for (int i = 1; i < rows; i++) {
                if (matrix[i][midCol] > matrix[maxRow][midCol]) {
                    maxRow = i;
                }
            }

            int left = midCol - 1 >= 0 ? matrix[maxRow][midCol - 1] : -1;
            int right = midCol + 1 < cols ? matrix[maxRow][midCol + 1] : -1;

            if (matrix[maxRow][midCol] > left &&
                matrix[maxRow][midCol] > right) {
                return new int[]{maxRow, midCol};
            } else if (left > matrix[maxRow][midCol]) {
                high = midCol - 1;
            } else {
                low = midCol + 1;
            }
        }

        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {10, 20, 15},
            {21, 30, 14},
            {7, 16, 32}
        };

        int[] peak = findPeak(matrix);

        System.out.println("Peak element: " + matrix[peak[0]][peak[1]]);
        System.out.println("Position: [" + peak[0] + "][" + peak[1] + "]");
    }
}