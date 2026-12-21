
import java.util.*;

public class DijkstraShortestPath {

    public static int[] dijkstra(int vertices, List<List<int[]>> graph, int source) {

        int[] distance = new int[vertices];
        Arrays.fill(distance, Integer.MAX_VALUE);

        PriorityQueue<int[]> pq =
                new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

        distance[source] = 0;
        pq.offer(new int[]{source, 0});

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

        return distance;
    }

    public static void main(String[] args) {

        int vertices = 5;

        List<List<int[]>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }

        // Undirected weighted graph
        graph.get(0).add(new int[]{1, 2});
        graph.get(0).add(new int[]{2, 4});

        graph.get(1).add(new int[]{0, 2});
        graph.get(1).add(new int[]{2, 1});
        graph.get(1).add(new int[]{3, 7});

        graph.get(2).add(new int[]{0, 4});
        graph.get(2).add(new int[]{1, 1});
        graph.get(2).add(new int[]{4, 3});

        graph.get(3).add(new int[]{1, 7});
        graph.get(3).add(new int[]{4, 2});

        graph.get(4).add(new int[]{2, 3});
        graph.get(4).add(new int[]{3, 2});

        int source = 0;

        int[] result = dijkstra(vertices, graph, source);

        System.out.println("Shortest distances from source " + source + ":");

        for (int i = 0; i < vertices; i++) {
            System.out.println("To vertex " + i + " = " + result[i]);
        }
    }
}
