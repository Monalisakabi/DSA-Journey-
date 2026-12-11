import java.util.LinkedList;
import java.util.Queue;

public class NumberOfIslands {

    public static int countIslands(char[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;

        boolean[][] visited = new boolean[rows][cols];

        int islands = 0;

        int[][] directions = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1}
        };

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (grid[i][j] == '1' && !visited[i][j]) {

                    islands++;

                    Queue<int[]> queue = new LinkedList<>();
                    queue.add(new int[]{i, j});
                    visited[i][j] = true;

                    while (!queue.isEmpty()) {

                        int[] current = queue.poll();

                        for (int[] direction : directions) {

                            int newRow = current[0] + direction[0];
                            int newCol = current[1] + direction[1];

                            if (newRow >= 0 && newRow < rows &&
                                newCol >= 0 && newCol < cols &&
                                grid[newRow][newCol] == '1' &&
                                !visited[newRow][newCol]) {

                                visited[newRow][newCol] = true;
                                queue.add(new int[]{newRow, newCol});
                            }
                        }
                    }
                }
            }
        }

        return islands;
    }

    public static void main(String[] args) {

        char[][] grid = {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        };

        System.out.println("Number of islands: " + countIslands(grid));
    }
}
