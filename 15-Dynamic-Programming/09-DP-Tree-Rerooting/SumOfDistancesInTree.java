import java.util.*;

public class SumOfDistancesInTree {

    static List<List<Integer>> tree;
    static int[] count;
    static int[] answer;
    static int n;

    static void dfs1(int node, int parent) {
        count[node] = 1;

        for (int child : tree.get(node)) {
            if (child == parent) {
                continue;
            }

            dfs1(child, node);

            count[node] += count[child];
            answer[node] += answer[child] + count[child];
        }
    }

    static void dfs2(int node, int parent) {
        for (int child : tree.get(node)) {
            if (child == parent) {
                continue;
            }

            answer[child] = answer[node] - count[child]
                    + (n - count[child]);

            dfs2(child, node);
        }
    }

    public static int[] sumOfDistancesInTree(int nodes, int[][] edges) {
        n = nodes;

        tree = new ArrayList<>();
        count = new int[n];
        answer = new int[n];

        for (int i = 0; i < n; i++) {
            tree.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            tree.get(u).add(v);
            tree.get(v).add(u);
        }

        dfs1(0, -1);
        dfs2(0, -1);

        return answer;
    }

    public static void main(String[] args) {
        int n = 6;

        int[][] edges = {
            {0, 1},
            {0, 2},
            {2, 3},
            {2, 4},
            {2, 5}
        };

        int[] result = sumOfDistancesInTree(n, edges);

        System.out.println("Sum of distances from each node:");

        System.out.println(Arrays.toString(result));
    }
}