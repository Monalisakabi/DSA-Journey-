import java.util.ArrayDeque;
import java.util.Queue;

public class ShortestPathVisitingAllNodes {
    public static int shortestPathLength(int[][] graph) {
        int n = graph.length;
        if (n <= 1) return 0;

        int fullMask = (1 << n) - 1;
        boolean[][] visited = new boolean[n][1 << n];
        Queue<int[]> queue = new ArrayDeque<>();

        for (int node = 0; node < n; node++) {
            int mask = 1 << node;
            queue.offer(new int[]{node, mask});
            visited[node][mask] = true;
        }

        int distance = 0;
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                int[] state = queue.poll();
                int node = state[0];
                int mask = state[1];

                if (mask == fullMask) return distance;

                for (int neighbor : graph[node]) {
                    int nextMask = mask | (1 << neighbor);
                    if (!visited[neighbor][nextMask]) {
                        visited[neighbor][nextMask] = true;
                        queue.offer(new int[]{neighbor, nextMask});
                    }
                }
            }
            distance++;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[][] graph = {
            {1, 2, 3},
            {0},
            {0},
            {0}
        };
        System.out.println(shortestPathLength(graph));
    }
}