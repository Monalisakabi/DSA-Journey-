import java.util.*;

public class BellmanFordAlgorithm {

    static class Edge {
        int source, destination, weight;

        Edge(int source, int destination, int weight) {
            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }
    }

    static void bellmanFord(int vertices,
                            ArrayList<Edge> edges,
                            int source) {

        int[] distance = new int[vertices];

        Arrays.fill(distance, Integer.MAX_VALUE);

        distance[source] = 0;

        // Relax all edges V-1 times
        for (int i = 1; i < vertices; i++) {

            boolean updated = false;

            for (Edge edge : edges) {

                if (distance[edge.source] != Integer.MAX_VALUE &&
                    distance[edge.source] + edge.weight <
                    distance[edge.destination]) {

                    distance[edge.destination] =
                            distance[edge.source] + edge.weight;

                    updated = true;
                }
            }

            if (!updated) {
                break;
            }
        }

        // Check for negative weight cycle
        for (Edge edge : edges) {

            if (distance[edge.source] != Integer.MAX_VALUE &&
                distance[edge.source] + edge.weight <
                distance[edge.destination]) {

                System.out.println(
                    "Graph contains a negative weight cycle."
                );

                return;
            }
        }

        System.out.println("Shortest distances from source " + source + ":");

        for (int i = 0; i < vertices; i++) {

            if (distance[i] == Integer.MAX_VALUE) {
                System.out.println(i + " : Unreachable");
            } else {
                System.out.println(i + " : " + distance[i]);
            }
        }
    }

    public static void main(String[] args) {

        int vertices = 5;

        ArrayList<Edge> edges = new ArrayList<>();

        edges.add(new Edge(0, 1, -1));
        edges.add(new Edge(0, 2, 4));
        edges.add(new Edge(1, 2, 3));
        edges.add(new Edge(1, 3, 2));
        edges.add(new Edge(1, 4, 2));
        edges.add(new Edge(3, 2, 5));
        edges.add(new Edge(3, 1, 1));
        edges.add(new Edge(4, 3, -3));

        bellmanFord(vertices, edges, 0);
    }
}