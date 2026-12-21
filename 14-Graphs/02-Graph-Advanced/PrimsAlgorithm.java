import java.util.*;

public class PrimsAlgorithm {

    static class Edge {
        int destination;
        int weight;

        Edge(int destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    static class Pair {
        int node;
        int weight;

        Pair(int node, int weight) {
            this.node = node;
            this.weight = weight;
        }
    }

    public static void prims(int vertices, List<List<Edge>> graph) {

        boolean[] visited = new boolean[vertices];

        PriorityQueue<Pair> pq =
                new PriorityQueue<>(Comparator.comparingInt(a -> a.weight));

        pq.offer(new Pair(0, 0));

        int totalWeight = 0;

        System.out.println("Edges in Minimum Spanning Tree:");

        while (!pq.isEmpty()) {

            Pair current = pq.poll();

            int node = current.node;

            if (visited[node]) {
                continue;
            }

            visited[node] = true;
            totalWeight += current.weight;

            if (node != 0) {
                System.out.println("Vertex: " + node +
                        ", Weight: " + current.weight);
            }

            for (Edge edge : graph.get(node)) {

                if (!visited[edge.destination]) {
                    pq.offer(new Pair(edge.destination, edge.weight));
                }
            }
        }

        for (boolean status : visited) {
            if (!status) {
                System.out.println("Graph is disconnected. MST does not exist.");
                return;
            }
        }

        System.out.println("Total MST Weight: " + totalWeight);
    }

    public static void main(String[] args) {

        int vertices = 5;

        List<List<Edge>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }

        // Undirected weighted graph
        graph.get(0).add(new Edge(1, 2));
        graph.get(1).add(new Edge(0, 2));

        graph.get(0).add(new Edge(3, 6));
        graph.get(3).add(new Edge(0, 6));

        graph.get(1).add(new Edge(2, 3));
        graph.get(2).add(new Edge(1, 3));

        graph.get(1).add(new Edge(3, 8));
        graph.get(3).add(new Edge(1, 8));

        graph.get(1).add(new Edge(4, 5));
        graph.get(4).add(new Edge(1, 5));

        graph.get(2).add(new Edge(4, 7));
        graph.get(4).add(new Edge(2, 7));

        graph.get(3).add(new Edge(4, 9));
        graph.get(4).add(new Edge(3, 9));

        prims(vertices, graph);
    }
}