import java.util.*;

public class KruskalsAlgorithm {

    static class Edge {
        int source;
        int destination;
        int weight;

        Edge(int source, int destination, int weight) {
            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }
    }

    static class DSU {
        int[] parent;
        int[] rank;

        DSU(int vertices) {
            parent = new int[vertices];
            rank = new int[vertices];

            for (int i = 0; i < vertices; i++) {
                parent[i] = i;
            }
        }

        int find(int node) {
            if (parent[node] != node) {
                parent[node] = find(parent[node]);
            }

            return parent[node];
        }

        boolean union(int u, int v) {
            int rootU = find(u);
            int rootV = find(v);

            if (rootU == rootV) {
                return false;
            }

            if (rank[rootU] < rank[rootV]) {
                parent[rootU] = rootV;
            } else if (rank[rootU] > rank[rootV]) {
                parent[rootV] = rootU;
            } else {
                parent[rootV] = rootU;
                rank[rootU]++;
            }

            return true;
        }
    }

    public static void kruskal(int vertices, List<Edge> edges) {

        edges.sort(Comparator.comparingInt(e -> e.weight));

        DSU dsu = new DSU(vertices);

        int totalWeight = 0;
        int edgeCount = 0;

        System.out.println("Edges in Minimum Spanning Tree:");

        for (Edge edge : edges) {

            if (dsu.union(edge.source, edge.destination)) {

                System.out.println(
                        edge.source + " - " + edge.destination +
                        " : " + edge.weight
                );

                totalWeight += edge.weight;
                edgeCount++;

                if (edgeCount == vertices - 1) {
                    break;
                }
            }
        }

        if (edgeCount != vertices - 1) {
            System.out.println("Graph is disconnected. MST does not exist.");
            return;
        }

        System.out.println("Total MST Weight: " + totalWeight);
    }

    public static void main(String[] args) {

        int vertices = 5;

        List<Edge> edges = new ArrayList<>();

        edges.add(new Edge(0, 1, 2));
        edges.add(new Edge(0, 3, 6));
        edges.add(new Edge(1, 2, 3));
        edges.add(new Edge(1, 3, 8));
        edges.add(new Edge(1, 4, 5));
        edges.add(new Edge(2, 4, 7));
        edges.add(new Edge(3, 4, 9));

        kruskal(vertices, edges);
    }
}