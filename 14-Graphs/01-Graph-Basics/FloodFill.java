public class FloodFill {

    static void dfs(int[][] image, int row, int col,
                    int originalColor, int newColor) {

        int rows = image.length;
        int cols = image[0].length;

        // Check boundaries and original colour
        if (row < 0 || col < 0 ||
            row >= rows || col >= cols ||
            image[row][col] != originalColor) {

            return;
        }

        // Change colour
        image[row][col] = newColor;

        // Visit four neighbouring cells
        dfs(image, row - 1, col, originalColor, newColor);
        dfs(image, row + 1, col, originalColor, newColor);
        dfs(image, row, col - 1, originalColor, newColor);
        dfs(image, row, col + 1, originalColor, newColor);
    }

    static int[][] floodFill(int[][] image, int sr, int sc,
                             int newColor) {

        int originalColor = image[sr][sc];

        // Avoid unnecessary recursion
        if (originalColor == newColor) {
            return image;
        }

        dfs(image, sr, sc, originalColor, newColor);

        return image;
    }

    public static void main(String[] args) {

        int[][] image = {
            {1, 1, 1},
            {1, 1, 0},
            {1, 0, 1}
        };

        int sr = 1;
        int sc = 1;
        int newColor = 2;

        floodFill(image, sr, sc, newColor);

        System.out.println("Flood Filled Image:");

        for (int[] row : image) {
            for (int pixel : row) {
                System.out.print(pixel + " ");
            }
            System.out.println();
        }
    }
}