public class DetectCycleUsingDSU {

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

    public static boolean hasCycle(int vertices, int[][] edges) {

        DSU dsu = new DSU(vertices);

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            if (!dsu.union(u, v)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        int vertices = 4;

        int[][] edges = {
            {0, 1},
            {1, 2},
            {2, 3},
            {3, 0}
        };

        if (hasCycle(vertices, edges)) {
            System.out.println("Cycle detected in the graph.");
        } else {
            System.out.println("No cycle found in the graph.");
        }
    }
}