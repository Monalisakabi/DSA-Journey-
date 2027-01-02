import java.util.*;

public class CriticalAndPseudoCriticalEdgesInMST {

    static class Edge {
        int u, v, weight, index;

        Edge(int u, int v, int weight, int index) {
            this.u = u;
            this.v = v;
            this.weight = weight;
            this.index = index;
        }
    }

    static class DSU {

        int[] parent;
        int[] rank;

        DSU(int n) {
            parent = new int[n];
            rank = new int[n];

            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }

            return parent[x];
        }

        boolean union(int x, int y) {

            int rootX = find(x);
            int rootY = find(y);

            if (rootX == rootY) {
                return false;
            }

            if (rank[rootX] < rank[rootY]) {
                parent[rootX] = rootY;
            } else if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
            } else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }

            return true;
        }
    }

    static int kruskal(int n, Edge[] edges,
                       int skipIndex, int forceIndex) {

        DSU dsu = new DSU(n);

        int totalCost = 0;
        int edgesUsed = 0;

        // Force the selected edge first
        if (forceIndex != -1) {

            Edge edge = edges[forceIndex];

            if (dsu.union(edge.u, edge.v)) {
                totalCost += edge.weight;
                edgesUsed++;
            } else {
                return Integer.MAX_VALUE;
            }
        }

        // Process remaining edges
        for (int i = 0; i < edges.length; i++) {

            if (i == skipIndex || i == forceIndex) {
                continue;
            }

            Edge edge = edges[i];

            if (dsu.union(edge.u, edge.v)) {

                totalCost += edge.weight;
                edgesUsed++;

                if (edgesUsed == n - 1) {
                    break;
                }
            }
        }

        return edgesUsed == n - 1
                ? totalCost : Integer.MAX_VALUE;
    }

    static List<List<Integer>> findCriticalAndPseudoCriticalEdges(
            int n, int[][] inputEdges) {

        int m = inputEdges.length;

        Edge[] edges = new Edge[m];

        for (int i = 0; i < m; i++) {

            edges[i] = new Edge(
                inputEdges[i][0],
                inputEdges[i][1],
                inputEdges[i][2],
                i
            );
        }

        Arrays.sort(edges,
            (a, b) -> Integer.compare(a.weight, b.weight));

        // Find original MST cost
        int mstCost = kruskal(n, edges, -1, -1);

        List<Integer> critical = new ArrayList<>();
        List<Integer> pseudoCritical = new ArrayList<>();

        for (int i = 0; i < m; i++) {

            // Check whether skipping this edge increases MST cost
            int withoutEdge = kruskal(n, edges, i, -1);

            if (withoutEdge > mstCost) {

                critical.add(edges[i].index);

            } else {

                // Check whether forcing this edge preserves MST cost
                int withEdge = kruskal(n, edges, -1, i);

                if (withEdge == mstCost) {
                    pseudoCritical.add(edges[i].index);
                }
            }
        }

        List<List<Integer>> result = new ArrayList<>();

        result.add(critical);
        result.add(pseudoCritical);

        return result;
    }

    public static void main(String[] args) {

        int n = 5;

        int[][] edges = {
            {0, 1, 1},
            {1, 2, 1},
            {2, 3, 2},
            {0, 3, 2},
            {0, 4, 3},
            {3, 4, 3},
            {1, 4, 6}
        };

        List<List<Integer>> result =
                findCriticalAndPseudoCriticalEdges(n, edges);

        System.out.println("Critical Edges: " + result.get(0));

        System.out.println(
            "Pseudo-Critical Edges: " + result.get(1)
        );
    }
}