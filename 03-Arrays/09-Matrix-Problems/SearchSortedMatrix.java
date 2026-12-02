public class SearchSortedMatrix {

    public static int[] searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        int row = 0;
        int col = cols - 1;

        while (row < rows && col >= 0) {

            if (matrix[row][col] == target) {
                return new int[]{row, col};
            } 
            else if (matrix[row][col] > target) {
                col--;
            } 
            else {
                row++;
            }
        }

        return new int[]{-1, -1};
    }

    public static void main(String[] args) {

        int[][] matrix = {
            {1, 4, 7, 11},
            {2, 5, 8, 12},
            {3, 6, 9, 16},
            {10, 13, 14, 17}
        };

        int target = 14;

        int[] result = searchMatrix(matrix, target);

        if (result[0] != -1) {
            System.out.println(
                "Element found at: [" + result[0] + ", " + result[1] + "]"
            );
        } else {
            System.out.println("Element not found");
        }
    }
}