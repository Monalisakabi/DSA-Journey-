public class RowWithMaximumOnes {

    public static int[] findRowWithMaximumOnes(int[][] matrix) {
        int maxOnes = 0;
        int maxRow = -1;
        int cols = matrix[0].length;

        for (int i = 0; i < matrix.length; i++) {
            int low = 0;
            int high = cols - 1;
            int firstOne = cols;

            while (low <= high) {
                int mid = low + (high - low) / 2;

                if (matrix[i][mid] == 1) {
                    firstOne = mid;
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }

            int count = cols - firstOne;

            if (count > maxOnes) {
                maxOnes = count;
                maxRow = i;
            }
        }

        return new int[]{maxRow, maxOnes};
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {0, 0, 0, 1},
            {0, 1, 1, 1},
            {0, 0, 1, 1},
            {0, 0, 0, 0}
        };

        int[] result = findRowWithMaximumOnes(matrix);

        System.out.println("Row with maximum ones: " + result[0]);
        System.out.println("Number of ones: " + result[1]);
    }
}