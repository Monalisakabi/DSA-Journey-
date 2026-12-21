import java.util.*;

public class NetworkDelayTime {

    public static int networkDelayTime(int[][] times, int n, int k) {

        List<List<int[]>> graph = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        // Build directed weighted graph
        for (int[] time : times) {
            int u = time[0];
            int v = time[1];
            int weight = time[2];

            graph.get(u).add(new int[]{v, weight});
        }

        int[] distance = new int[n + 1];
        Arrays.fill(distance, Integer.MAX_VALUE);

        PriorityQueue<int[]> pq =
                new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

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

            for (int[] neighbour : graph.get(node)) {

                int nextNode = neighbour[0];
                int weight = neighbour[1];

                int newDistance = dist + weight;

                if (newDistance < distance[nextNode]) {

                    distance[nextNode] = newDistance;

                    pq.offer(new int[]{nextNode, newDistance});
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

        int n = 4;
        int k = 2;

        int[][] times = {
            {2, 1, 1},
            {2, 3, 1},
            {3, 4, 1}
        };

        int result = networkDelayTime(times, n, k);

        System.out.println("Network Delay Time: " + result);
    }
}