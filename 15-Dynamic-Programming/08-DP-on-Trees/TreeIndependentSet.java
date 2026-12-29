import java.util.*;

public class TreeIndependentSet {

    static List<List<Integer>> tree;
    static int[] values;

    // dp[0] = maximum sum when node is excluded
    // dp[1] = maximum sum when node is included

    private static int[] dfs(int node, int parent) {

        int exclude = 0;
        int include = values[node];

        for (int child : tree.get(node)) {

            if (child == parent) {
                continue;
            }

            int[] childDP = dfs(child, node);

            exclude += Math.max(childDP[0], childDP[1]);
            include += childDP[0];
        }

        return new int[]{exclude, include};
    }

    public static int maximumIndependentSet(
            int n, int[] weights, int[][] edges) {

        values = weights;
        tree = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            tree.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            tree.get(u).add(v);
            tree.get(v).add(u);
        }

        int[] result = dfs(0, -1);

        return Math.max(result[0], result[1]);
    }

    public static void main(String[] args) {

        int n = 5;

        int[] weights = {10, 1, 2, 10, 3};

        int[][] edges = {
            {0, 1},
            {0, 2},
            {1, 3},
            {1, 4}
        };

        System.out.println("Maximum Independent Set Sum: "
                + maximumIndependentSet(n, weights, edges));
    }
}