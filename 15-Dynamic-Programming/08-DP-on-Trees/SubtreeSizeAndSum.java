import java.util.*;

public class SubtreeSizeAndSum {

    static List<List<Integer>> tree;
    static int[] values;
    static int[] subtreeSize;
    static int[] subtreeSum;

    private static void dfs(int node, int parent) {

        subtreeSize[node] = 1;
        subtreeSum[node] = values[node];

        for (int child : tree.get(node)) {

            if (child == parent) {
                continue;
            }

            dfs(child, node);

            subtreeSize[node] += subtreeSize[child];
            subtreeSum[node] += subtreeSum[child];
        }
    }

    public static void calculateSubtrees(
            int n, int[] weights, int[][] edges) {

        values = weights;
        tree = new ArrayList<>();

        subtreeSize = new int[n];
        subtreeSum = new int[n];

        for (int i = 0; i < n; i++) {
            tree.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            tree.get(u).add(v);
            tree.get(v).add(u);
        }

        dfs(0, -1);

        System.out.println("Node\tSubtree Size\tSubtree Sum");

        for (int i = 0; i < n; i++) {
            System.out.println(
                i + "\t" + subtreeSize[i] + "\t\t" + subtreeSum[i]
            );
        }
    }

    public static void main(String[] args) {

        int n = 5;

        int[] weights = {1, 2, 3, 4, 5};

        int[][] edges = {
            {0, 1},
            {0, 2},
            {1, 3},
            {1, 4}
        };

        calculateSubtrees(n, weights, edges);
    }
}