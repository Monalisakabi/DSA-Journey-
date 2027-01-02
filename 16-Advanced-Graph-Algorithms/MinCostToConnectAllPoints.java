import java.util.*;

public class MinCostToConnectAllPoints {

    static int minCostConnectPoints(int[][] points) {

        int n = points.length;

        boolean[] visited = new boolean[n];

        int[] minDistance = new int[n];

        Arrays.fill(minDistance, Integer.MAX_VALUE);

        minDistance[0] = 0;

        int totalCost = 0;

        // Prim's Algorithm
        for (int i = 0; i < n; i++) {

            int current = -1;

            // Find the unvisited point with minimum distance
            for (int j = 0; j < n; j++) {

                if (!visited[j] &&
                    (current == -1 ||
                     minDistance[j] < minDistance[current])) {

                    current = j;
                }
            }

            visited[current] = true;

            totalCost += minDistance[current];

            // Update distances of remaining points
            for (int j = 0; j < n; j++) {

                if (!visited[j]) {

                    int distance =
                            Math.abs(points[current][0] - points[j][0])
                            + Math.abs(points[current][1] - points[j][1]);

                    minDistance[j] = Math.min(
                            minDistance[j], distance
                    );
                }
            }
        }

        return totalCost;
    }

    public static void main(String[] args) {

        int[][] points = {
            {0, 0},
            {2, 2},
            {3, 10},
            {5, 2},
            {7, 0}
        };

        int result = minCostConnectPoints(points);

        System.out.println("Minimum Cost: " + result);
    }
}