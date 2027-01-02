import java.util.*;

public class NetworkDelayTime {

    static int networkDelayTime(int[][] times, int n, int k) {

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        // Build adjacency list
        for (int[] edge : times) {
            int u = edge[0];
            int v = edge[1];
            int weight = edge[2];

            adj.get(u).add(new int[]{v, weight});
        }

        int[] distance = new int[n + 1];

        Arrays.fill(distance, Integer.MAX_VALUE);

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[1], b[1])
        );

        distance[k] = 0;
        pq.offer(new int[]{k, 0});

        // Dijkstra's algorithm
        while (!pq.isEmpty()) {

            int[] current = pq.poll();

            int node = current[0];
            int dist = current[1];

            if (dist > distance[node]) {
                continue;
            }

            for (int[] neighbor : adj.get(node)) {

                int nextNode = neighbor[0];
                int weight = neighbor[1];

                if (dist + weight < distance[nextNode]) {

                    distance[nextNode] = dist + weight;

                    pq.offer(new int[]{
                        nextNode,
                        distance[nextNode]
                    });
                }
            }
        }

        int maxTime = 0;

        for (int i = 1; i <= n; i++) {

            if (distance[i] == Integer.MAX_VALUE) {
                return -1;
            }

            maxTime = Math.max(maxTime, distance[i]);
        }

        return maxTime;
    }

    public static void main(String[] args) {

        int[][] times = {
            {2, 1, 1},
            {2, 3, 1},
            {3, 4, 1}
        };

        int n = 4;
        int k = 2;

        System.out.println(
            "Network Delay Time: " +
            networkDelayTime(times, n, k)
        );
    }
}