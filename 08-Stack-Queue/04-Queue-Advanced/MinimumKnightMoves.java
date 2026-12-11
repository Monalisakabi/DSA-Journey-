import java.util.*;

public class MinimumKnightMoves {

    static int[][] moves = {
        {2, 1}, {2, -1},
        {-2, 1}, {-2, -1},
        {1, 2}, {1, -2},
        {-1, 2}, {-1, -2}
    };

    public static int minMoves(int targetX, int targetY) {

        int[][] distance = new int[9][9];

        for (int[] row : distance) {
            Arrays.fill(row, -1);
        }

        Queue<int[]> queue = new LinkedList<>();

        queue.add(new int[]{0, 0});
        distance[0][0] = 0;

        while (!queue.isEmpty()) {

            int[] current = queue.poll();

            int x = current[0];
            int y = current[1];

            if (x == targetX && y == targetY) {
                return distance[x][y];
            }

            for (int[] move : moves) {

                int newX = x + move[0];
                int newY = y + move[1];

                if (newX >= 0 && newX <= 8 &&
                    newY >= 0 && newY <= 8 &&
                    distance[newX][newY] == -1) {

                    distance[newX][newY] = distance[x][y] + 1;

                    queue.add(new int[]{newX, newY});
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int targetX = 5;
        int targetY = 5;

        System.out.println(
            "Minimum knight moves: " + minMoves(targetX, targetY)
        );
    }
}
