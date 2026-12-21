import java.util.*;

public class DisjointSetUnion {

    static class DSU {

        int[] parent;
        int[] rank;

        DSU(int size) {

            parent = new int[size];
            rank = new int[size];

            for (int i = 0; i < size; i++) {
                parent[i] = i;
                rank[i] = 0;
            }
        }

        // Find with Path Compression
        int find(int node) {

            if (parent[node] != node) {
                parent[node] = find(parent[node]);
            }

            return parent[node];
        }

        // Union by Rank
        void union(int u, int v) {

            int rootU = find(u);
            int rootV = find(v);

            if (rootU == rootV) {
                System.out.println("Both elements belong to the same set.");
                return;
            }

            if (rank[rootU] < rank[rootV]) {

                parent[rootU] = rootV;

            } else if (rank[rootU] > rank[rootV]) {

                parent[rootV] = rootU;

            } else {

                parent[rootV] = rootU;
                rank[rootU]++;
            }

            System.out.println("Union completed: " + u + " and " + v);
        }

        boolean connected(int u, int v) {
            return find(u) == find(v);
        }
    }

    public static void main(String[] args) {

        DSU dsu = new DSU(7);

        dsu.union(1, 2);
        dsu.union(2, 3);
        dsu.union(4, 5);
        dsu.union(5, 6);

        System.out.println("Are 1 and 3 connected? " +
                dsu.connected(1, 3));

        System.out.println("Are 1 and 5 connected? " +
                dsu.connected(1, 5));

        dsu.union(3, 4);

        System.out.println("Are 1 and 6 connected? " +
                dsu.connected(1, 6));
    }
}