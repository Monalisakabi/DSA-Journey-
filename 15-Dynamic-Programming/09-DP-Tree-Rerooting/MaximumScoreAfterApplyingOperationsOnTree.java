import java.util.*;

public class MaximumScoreAfterApplyingOperationsOnTree {

    static List<List<Integer>> tree;
    static long[] values;

    static long dfs(int node, int parent) {

        long childSum = 0;
        boolean isLeaf = true;

        for (int child : tree.get(node)) {
            if (child == parent) {
                continue;
            }

            isLeaf = false;
            childSum += dfs(child, node);
        }

        if (isLeaf) {
            return values[node];
        }

        return Math.min(values[node], childSum);
    }

    public static long maximumScoreAfterOperations(
            int[][] edges, int[] valuesArray) {

        int n = valuesArray.length;

        tree = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            tree.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            tree.get(edge[0]).add(edge[1]);
            tree.get(edge[1]).add(edge[0]);
        }

        values = new long[n];

        long totalSum = 0;

        for (int i = 0; i < n; i++) {
            values[i] = valuesArray[i];
            totalSum += valuesArray[i];
        }

        long minimumHealthySum = dfs(0, -1);

        return totalSum - minimumHealthySum;
    }

    public static void main(String[] args) {

        int[][] edges = {
            {0, 1},
            {0, 2},
            {0, 3},
            {2, 4},
            {2, 5}
        };

        int[] values = {
            5, 2, 5, 2, 1, 1
        };

        System.out.println(
            "Maximum Score: " +
            maximumScoreAfterOperations(edges, values)
        );
    }
}