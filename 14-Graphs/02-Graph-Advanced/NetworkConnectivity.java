public class NetworkConnectivity {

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

    public static int makeConnected(int n, int[][] connections) {

        if (connections.length < n - 1) {
            return -1;
        }

        DSU dsu = new DSU(n);

        int components = n;

        for (int[] connection : connections) {

            int u = connection[0];
            int v = connection[1];

            if (dsu.union(u, v)) {
                components--;
            }
        }

        return components - 1;
    }

    public static void main(String[] args) {

        int n = 6;

        int[][] connections = {
            {0, 1},
            {0, 2},
            {0, 3},
            {1, 2}
        };

        int result = makeConnected(n, connections);

        if (result == -1) {
            System.out.println("Network cannot be connected.");
        } else {
            System.out.println("Minimum operations required: " + result);
        }
    }
}